package utnfc.isi.back.lego.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "AGE_GROUPS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgeGroup {

    @Id
    @SequenceGenerator(name = "seq_age_group", sequenceName = "SEQ_AGE_GROUP_ID", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_age_group")
    @Column(name = "ID_AGE_GROUP")
    private Integer idAgeGroup;

    @Column(name = "CODE", nullable = false, length = 20)
    private String code;

    // Campos adicionales para facilitar la lógica
    @Transient
    private Integer minAge;

    @Transient
    private Integer maxAge;

    /**
     * Método para verificar si una edad específica corresponde a este grupo de
     * edad.
     * Utiliza el código para determinar el rango (ej: "6-12", "13+", "18")
     */
    public boolean matchesAge(int age) {
        parseCodeIfNeeded();
        if (maxAge == null)
            return age >= minAge;
        if (minAge.equals(maxAge))
            return age == minAge;
        return age >= minAge && age <= maxAge;
    }

    /**
     * Parsea el código para extraer min y max age si aún no se ha hecho
     */
    private void parseCodeIfNeeded() {
        if (minAge == null && code != null) {
            parseCode();
        }
    }

    /**
     * Parsea el código del grupo de edad para extraer el rango
     * Formatos soportados: "6-12", "13+", "18", etc.
     */
    private void parseCode() {
        if (code == null || code.trim().isEmpty()) {
            return;
        }

        String trimmedCode = code.trim();

        if (trimmedCode.contains("-")) {
            // Formato "6-12"
            String[] parts = trimmedCode.split("-");
            if (parts.length == 2) {
                try {
                    minAge = Integer.parseInt(parts[0].trim());
                    maxAge = Integer.parseInt(parts[1].trim());
                } catch (NumberFormatException e) {
                    // En caso de error, asumir edad única
                    try {
                        minAge = Integer.parseInt(parts[0].trim());
                        maxAge = minAge;
                    } catch (NumberFormatException e2) {
                        minAge = 0;
                        maxAge = 99;
                    }
                }
            }
        } else if (trimmedCode.endsWith("+")) {
            // Formato "13+"
            try {
                minAge = Integer.parseInt(trimmedCode.substring(0, trimmedCode.length() - 1).trim());
                maxAge = null; // Sin límite superior
            } catch (NumberFormatException e) {
                minAge = 0;
                maxAge = null;
            }
        } else {
            // Formato "18" (edad exacta)
            try {
                minAge = Integer.parseInt(trimmedCode);
                maxAge = minAge;
            } catch (NumberFormatException e) {
                minAge = 0;
                maxAge = 99;
            }
        }
    }
}