package utnfc.isi.back.lego;

import utnfc.isi.back.lego.csv.CsvLoader;
import utnfc.isi.back.lego.repo.*;
import utnfc.isi.back.lego.service.ImportService;
import utnfc.isi.back.lego.infra.LocalEntityManagerProvider;

public class DemoMain {

    public static void main(String[] args) {
        try {
            System.out.println("=== LEGO Sets Demo ===");

            // 1. Importar datos si la base está vacía
            var repoLegoSet = new JpaLegoSetRepository();
            long existingSets = repoLegoSet.count();

            if (existingSets == 0) {
                System.out.println("Base de datos vacía, importando datos...");
                var rows = CsvLoader.readFromClasspath("/data/lego_sets.csv");
                var result = new ImportService().importar(rows);
                System.out.println("Importados: " + result.getLegoSetsInsertados() + " sets");
            } else {
                System.out.println("Base de datos ya contiene " + existingSets + " sets");
            }

            // 2. Crear repositorios
            var repoCountry = new JpaCountryRepository();
            var repoTheme = new JpaThemeRepository();
            var repoAgeGroup = new JpaAgeGroupRepository();

            // 3. Consultas estadísticas
            System.out.println("\n=== ESTADÍSTICAS GENERALES ===");
            System.out.println("Total de Sets LEGO: " + repoLegoSet.count());
            System.out.println("Total de Temas: " + repoTheme.count());
            System.out.println("Total de Grupos de Edad: " + repoAgeGroup.count());
            System.out.println("Total de Países: " + repoCountry.count());

            // Top 5 sets más caros
            System.out.println("\n=== TOP 5 SETS MÁS CAROS ===");
            var topExpensive = repoLegoSet.findTop5MostExpensive();
            for (var set : topExpensive) {
                System.out.printf("• %s - $%.2f (%d piezas) - Rating: %.1f%n",
                        set.getSetName(), set.getListPrice(), set.getPieceCount(), set.getStarRating());
            }

            // Sets por tema
            System.out.println("\n=== SETS POR TEMA ===");
            var allThemes = repoTheme.findAll();
            for (var theme : allThemes) {
                var setsInTheme = repoLegoSet.findByTheme(theme);
                if (!setsInTheme.isEmpty()) {
                    System.out.printf("• %s: %d sets%n", theme.getName(), setsInTheme.size());
                }
            }

            // Precio promedio por edad
            System.out.println("\n=== PRECIO PROMEDIO POR EDAD ===");
            var allAgeGroups = repoAgeGroup.findAll();
            for (var ageGroup : allAgeGroups) {
                var avgPrice = repoLegoSet.getAveragePriceByAgeGroup(ageGroup);
                if (avgPrice != null) {
                    System.out.printf("• %s: $%.2f%n", ageGroup.getCode(), avgPrice);
                }
            }

            // Rating promedio por tema
            System.out.println("\n=== RATING PROMEDIO POR TEMA ===");
            for (var theme : allThemes) {
                var avgRating = repoLegoSet.getAverageRatingByTheme(theme);
                if (avgRating != null) {
                    System.out.printf("• %s: %.1f estrellas%n", theme.getName(), avgRating);
                }
            }

            // Mejores sets entre $20-$100
            System.out.println("\n=== MEJORES SETS ($20-$100) ===");
            var midRangeSets = repoLegoSet.findByPriceRangeOrderByRating(20.0, 100.0);
            for (var set : midRangeSets) {
                System.out.printf("• %s - $%.2f - Rating: %.1f (%d piezas)%n",
                        set.getSetName(), set.getListPrice(), set.getStarRating(), set.getPieceCount());
            }

            System.out.println("\n=== Análisis completado exitosamente ===");

        } catch (Exception e) {
            System.err.println("[ERROR] Error en demo: " + e.getMessage());
            e.printStackTrace();
        } finally {
            LocalEntityManagerProvider.close();
        }
    }
}