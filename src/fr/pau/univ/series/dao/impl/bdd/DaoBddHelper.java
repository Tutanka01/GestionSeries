package fr.pau.univ.series.dao.impl.bdd;

import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.listeners.SeriesContextListener;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;

/**
 * Helper central pour la gestion de la persistance et des transactions.
 * Crée un EntityManager indépendant pour chaque opération.
 */
public class DaoBddHelper {

    private static DaoBddHelper instance;

    private DaoBddHelper() {}

    public static DaoBddHelper getInstance() throws DaoException {
        if (instance == null) {
            instance = new DaoBddHelper();
        }
        return instance;
    }

    /**
     * Crée un nouveau EntityManager à partir de la factory globale.
     */
    public EntityManager createEntityManager() {
        return SeriesContextListener.getEntityManagerFactory().createEntityManager();
    }

    /**
     * Exécute une action de persistance (PERSIST, MERGE, REMOVE)
     * dans une transaction locale et ferme l'EntityManager ensuite.
     */
    public void makePersistencyAction(Object obj, boolean useTrans, PersistencyAction action)
            throws PersistenceException {

        EntityManager em = null;
        EntityTransaction trans = null;

        try {
            em = createEntityManager();

            if (useTrans) {
                trans = em.getTransaction();
                trans.begin();
            }

            switch (action) {
                case PERSIST:
                    em.persist(obj);
                    break;
                case MERGE:
                    em.merge(obj);
                    break;
                case REMOVE:
                    Object managed = em.contains(obj) ? obj : em.merge(obj);
                    em.remove(managed);
                    break;
            }

            if (useTrans && trans.isActive()) {
                trans.commit();
            }

        } catch (final PersistenceException e) {
            if (useTrans && trans != null && trans.isActive()) {
                trans.rollback();
            }
            throw e;
        } finally {
            if (em != null && em.isOpen()) {
                em.close(); // ✅ ferme le EM à chaque fois
            }
        }
    }
}
