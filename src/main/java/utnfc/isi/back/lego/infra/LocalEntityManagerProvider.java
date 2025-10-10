package utnfc.isi.back.lego.infra;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class LocalEntityManagerProvider {
    private static final String PU = "lego-pu";
    private static final EntityManagerFactory EMF;

    static {
        // recrea el esquema explícitamente desde el ddl.sql (como en los ejemplos
        // JDBC/JPA)
        DbInitializer.init();
        EMF = Persistence.createEntityManagerFactory(PU);
    }

    private LocalEntityManagerProvider() {
    }

    public static EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }

    public static void close() {
        EMF.close();
    }
}