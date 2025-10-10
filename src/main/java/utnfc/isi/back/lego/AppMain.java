package utnfc.isi.back.lego;

import utnfc.isi.back.lego.csv.CsvLoader;
import utnfc.isi.back.lego.csv.CsvLegoSetRow;
import utnfc.isi.back.lego.infra.LocalEntityManagerProvider;
import utnfc.isi.back.lego.service.ImportService;

import java.util.List;

public class AppMain {
    public static void main(String[] args) {
        try {
            System.out.println("=== LEGO Sets Import ===");

            // 1. Cargar datos desde CSV
            List<CsvLegoSetRow> rows = CsvLoader.readFromClasspath("/data/lego_sets_data.csv");
            System.out.println("Filas leídas del CSV: " + rows.size());

            // 2. Importar a la base de datos
            ImportService importService = new ImportService();
            ImportService.ImportResult result = importService.importar(rows);

            // 3. Mostrar resultados
            System.out.println("=== Resultados de Importación ===");
            System.out.println("Filas leídas: " + result.getFilasLeidas());
            System.out.println("Filas válidas: " + result.getFilasValidas());
            System.out.println("Países insertados: " + result.getCountriesInsertados());
            System.out.println("Temas insertados: " + result.getThemesInsertados());
            System.out.println("Grupos de edad insertados: " + result.getAgeGroupsInsertados());
            System.out.println("Sets de LEGO insertados: " + result.getLegoSetsInsertados());

            System.out.println("\n[OK] Importación completada exitosamente");

        } catch (Exception e) {
            System.err.println("[FAIL] Error durante la importación: " + e.getMessage());
            e.printStackTrace();
        } finally {
            LocalEntityManagerProvider.close();
        }
    }
}