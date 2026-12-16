package com.reparation.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Point d'entrée Hibernate. Lit la connexion JDBC depuis les variables
 * d'environnement fournies par Docker (DB_URL, DB_USER, DB_PASSWORD).
 */
public final class JpaUtil {

    private static final String UNIT = "gestionReparationsPU";
    private static EntityManagerFactory emf;

    private JpaUtil() {
    }

    public static synchronized EntityManagerFactory emf() {
        if (emf == null) {
            Map<String, String> props = new HashMap<>();
            props.put("jakarta.persistence.jdbc.url", env("DB_URL",
                    "jdbc:mysql://localhost:3307/gestion_reparations?useSSL=false&allowPublicKeyRetrieval=true"));
            props.put("jakarta.persistence.jdbc.user", env("DB_USER", "app"));
            props.put("jakarta.persistence.jdbc.password", env("DB_PASSWORD", "app123"));
            emf = Persistence.createEntityManagerFactory(UNIT, props);
        }
        return emf;
    }

    /** Exécute du code dans une transaction et renvoie un résultat (commit ou rollback automatique). */
    public static <T> T inTransaction(Function<EntityManager, T> work) {
        EntityManager em = emf().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T result = work.apply(em);
            tx.commit();
            return result;
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /** Variante sans résultat. */
    public static void inTransactionVoid(Consumer<EntityManager> work) {
        inTransaction(em -> {
            work.accept(em);
            return null;
        });
    }

    public static synchronized void close() {
        if (emf != null) {
            emf.close();
            emf = null;
        }
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }
}
