package fr.pau.univ.series.listeners;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Initialise l'EntityManagerFactory au démarrage de l'application.
 * Fournit un accès global à l'EMF pour que chaque DAO puisse créer
 * son propre EntityManager via DaoBddHelper.
 */
@WebListener
public class SeriesContextListener implements ServletContextListener {

    private static EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            emf = Persistence.createEntityManagerFactory("GestionSeries");
            System.out.println("✅ EntityManagerFactory initialisée avec succès !");
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'initialisation de l'EntityManagerFactory : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Retourne la factory d'EntityManager (partagée entre les DAO).
     */
    public static EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("🧹 EntityManagerFactory fermée proprement.");
        }
    }
}
