package utnfc.isi.back.lego;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import utnfc.isi.back.lego.infra.LocalEntityManagerProvider;

public class SchemaSmokeTest {

    public static void main(String[] args) {
        try {
            // Create EntityManager desde LocalEntityManagerProvider
            EntityManager em = LocalEntityManagerProvider.getEntityManager();

            try {
                // Perform a smoke test: count records in the COUNTRIES table
                TypedQuery<Long> query = em.createQuery("SELECT COUNT(c) FROM Country c", Long.class);
                Long count = query.getSingleResult();

                // Output the result
                System.out.println("Number of countries in the database: " + count);
                if (count > 0) {
                    System.out.println("[OK] DB init + JPA mappings verified (" + count + " countries).");
                } else {
                    System.out.println("[FAIL] No countries found in the database.");
                }
            } finally {
                em.close();
            }
        } catch (Exception e) {
            System.err.println("[ERROR] Smoke test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            LocalEntityManagerProvider.close();
        }
    }
}