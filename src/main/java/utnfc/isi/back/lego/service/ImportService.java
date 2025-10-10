package utnfc.isi.back.lego.service;

import utnfc.isi.back.lego.csv.CsvLegoSetRow;
import utnfc.isi.back.lego.domain.*;
import utnfc.isi.back.lego.infra.LocalEntityManagerProvider;

import jakarta.persistence.EntityManager;
import lombok.*;

import java.util.*;

/**
 * Importa filas de CSV en dos fases:
 * 1) Parseo y acumulación en memoria (Maps)
 * 2) Persistencia en una única transacción: primero maestras, luego sets
 */
public class ImportService {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @ToString
    @Builder
    public static class ImportResult {
        private int filasLeidas;
        private int filasValidas;
        private int countriesInsertados;
        private int themesInsertados;
        private int ageGroupsInsertados;
        private int legoSetsInsertados;
    }

    // --- API principal ---
    public ImportResult importar(List<CsvLegoSetRow> rows) {
        Objects.requireNonNull(rows, "rows");

        // 1) Pre-cargar países existentes de la BD
        Map<String, Country> existingCountries = loadExistingCountries();
        Map<String, Theme> themes = new LinkedHashMap<>();
        Map<String, AgeGroup> ageGroups = new LinkedHashMap<>();
        List<PendingLegoSet> setsPendientes = new ArrayList<>();

        int validas = 0;
        for (var r : rows) {
            // Validar campos requeridos
            String countryCode = sanitizeString(r.getCountry());
            String themeName = sanitizeString(r.getTheme());
            String ageGroupCode = sanitizeString(r.getAgeGroup());
            String setName = sanitizeString(r.getSetName());

            // Reglas: deben existir los campos principales
            if (isBlank(countryCode) || isBlank(themeName) ||
                    isBlank(ageGroupCode) || isBlank(setName)) {
                continue;
            }

            // Validar prodId
            Integer prodId = r.getProdId();
            if (prodId == null || prodId <= 0) {
                continue;
            }

            validas++;

            // Para países, usar los existentes o crear nuevos si no existen
            if (!existingCountries.containsKey(countryCode)) {
                String countryFullName = getCountryNameFromCode(countryCode);
                existingCountries.put(countryCode, Country.builder()
                        .name(countryFullName)
                        .code(countryCode)
                        .build());
            }

            themes.computeIfAbsent(themeName,
                    n -> Theme.builder().name(n).build());

            ageGroups.computeIfAbsent(ageGroupCode,
                    c -> AgeGroup.builder().code(c).build());

            setsPendientes.add(PendingLegoSet.builder()
                    .prodId(prodId)
                    .setName(setName)
                    .prodDesc(nvl(r.getProdDesc(), ""))
                    .reviewDifficulty(r.getReviewDifficulty())
                    .pieceCount(r.getPieceCount())
                    .starRating(r.getStarRating())
                    .listPrice(r.getListPrice())
                    .countryCode(countryCode)
                    .themeName(themeName)
                    .ageGroupCode(ageGroupCode)
                    .build());
        }

        // 2) Persistencia en una sola transacción
        int insCountries, insThemes, insAgeGroups, insLegoSets;
        EntityManager em = LocalEntityManagerProvider.getEntityManager();
        try {
            em.getTransaction().begin();

            // Solo persistir países nuevos
            insCountries = persistNewCountries(em, existingCountries);
            insThemes = persistMapValues(em, themes);
            insAgeGroups = persistMapValues(em, ageGroups);

            // Crear y persistir sets referenciando las maestras ya persistidas
            insLegoSets = 0;
            for (var ps : setsPendientes) {
                var legoSet = LegoSet.builder()
                        .prodId(ps.getProdId())
                        .setName(ps.getSetName())
                        .prodDesc(ps.getProdDesc())
                        .reviewDifficulty(ps.getReviewDifficulty())
                        .pieceCount(ps.getPieceCount())
                        .starRating(ps.getStarRating())
                        .listPrice(ps.getListPrice())
                        .country(existingCountries.get(ps.getCountryCode()))
                        .theme(themes.get(ps.getThemeName()))
                        .ageGroup(ageGroups.get(ps.getAgeGroupCode()))
                        .build();

                em.persist(legoSet);
                insLegoSets++;
            }

            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
        }

        return ImportResult.builder()
                .filasLeidas(rows.size())
                .filasValidas(validas)
                .countriesInsertados(insCountries)
                .themesInsertados(insThemes)
                .ageGroupsInsertados(insAgeGroups)
                .legoSetsInsertados(insLegoSets)
                .build();
    }

    // -------- Helpers internos --------
    private static <T> int persistMapValues(EntityManager em, Map<String, T> map) {
        int count = 0;
        for (var e : map.entrySet()) {
            em.persist(e.getValue());
            count++;
        }
        em.flush();
        return count;
    }

    // Método para cargar países existentes de la BD
    private Map<String, Country> loadExistingCountries() {
        Map<String, Country> countries = new LinkedHashMap<>();
        EntityManager em = LocalEntityManagerProvider.getEntityManager();
        try {
            var query = em.createQuery("SELECT c FROM Country c", Country.class);
            var existingCountries = query.getResultList();
            for (Country country : existingCountries) {
                countries.put(country.getCode(), country);
            }
        } finally {
            em.close();
        }
        return countries;
    }

    // Método para persistir solo países nuevos
    private static int persistNewCountries(EntityManager em, Map<String, Country> countries) {
        int count = 0;
        for (var entry : countries.entrySet()) {
            Country country = entry.getValue();
            // Solo persistir si no tiene ID (es nuevo)
            if (country.getIdCountry() == null) {
                em.persist(country);
                count++;
            }
        }
        em.flush();
        return count;
    }

    /**
     * Mapeo de códigos de país a nombres completos para el nuevo CSV
     */
    private static final Map<String, String> CODE_TO_COUNTRY_MAP = new HashMap<>() {
        {
            put("US", "United States");
            put("DN", "Denmark");
            put("IT", "Italy");
            put("SG", "Singapore");
            put("CN", "China");
            put("GB", "United Kingdom");
            put("DE", "Germany");
            put("FR", "France");
            put("JP", "Japan");
            put("AU", "Australia");
            put("CA", "Canada");
            put("ES", "Spain");
            put("NL", "Netherlands");
            put("SE", "Sweden");
            put("NO", "Norway");
            put("FI", "Finland");
            put("BE", "Belgium");
            put("CH", "Switzerland");
            put("AT", "Austria");
            put("IE", "Ireland");
        }
    };

    private static String getCountryNameFromCode(String code) {
        return CODE_TO_COUNTRY_MAP.getOrDefault(code, code + " Country");
    }

    private static String sanitizeString(String raw) {
        if (raw == null) {
            return null;
        }
        var t = raw.trim();
        return t.isEmpty() ? null : t;
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private static String nvl(String s, String d) {
        return isBlank(s) ? d : s;
    }

    // -------- Modelo temporal para sets pendientes (en memoria) --------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    private static class PendingLegoSet {
        private Integer prodId;
        private String setName;
        private String prodDesc;
        private String reviewDifficulty;
        private Integer pieceCount;
        private Double starRating;
        private Double listPrice;
        private String countryCode;
        private String themeName;
        private String ageGroupCode;
    }
}