package fr.pau.univ.series.dao.impl.bdd;

import java.util.List;

import fr.pau.univ.series.dao.interfaces.IEpisodeDao;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Episode;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

/**
 * Implémentation DAO pour les épisodes.
 * Chaque opération utilise un EntityManager propre (sécurisé thread).
 */
public class EpisodeDaoBdd implements IEpisodeDao {

    private final DaoBddHelper bdd;

    public EpisodeDaoBdd() throws DaoException {
        this.bdd = DaoBddHelper.getInstance();
    }

    @Override
    public Episode createEpisode(final Episode s, final boolean useTransaction) throws DaoException {
        try {
            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.PERSIST);
            return s;
        } catch (final PersistenceException e) {
            throw new DaoException("Impossible de créer l’épisode.", e);
        }
    }

    @Override
    public Episode readEpisode(final int episodeId) throws DaoException {
        EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Episode> query = em.createNamedQuery("Episode.findById", Episode.class);
            query.setParameter("episodeId", episodeId);
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de l’épisode.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    @Override
    public List<Episode> readAllEpisodes() throws DaoException {
        EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Episode> query = em.createNamedQuery("Episode.findAll", Episode.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de tous les épisodes.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    @Override
    public void updateEpisode(final Episode s, final boolean useTransaction) throws DaoException {
        try {
            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.MERGE);
        } catch (final PersistenceException e) {
            throw new DaoException("Impossible de modifier l’épisode.", e);
        }
    }

    @Override
    public void deleteEpisode(final Episode s, final boolean useTransaction) throws DaoException {
        try {
            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.REMOVE);
        } catch (final PersistenceException e) {
            throw new DaoException("Impossible de supprimer l’épisode.", e);
        }
    }

    @Override
    public Episode getEpisodeByIds(final int serieId, final int saisonId, final int episodeId) throws DaoException {
        EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Episode> query = em.createNamedQuery("Episode.findByIds", Episode.class);
            query.setParameter("serieId", serieId);
            query.setParameter("saisonId", saisonId);
            query.setParameter("episodeId", episodeId);
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de l’épisode par IDs.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    @Override
    public Episode getEpisodeBySaison(final int saisonId) throws DaoException {
        EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Episode> query = em.createNamedQuery("Episode.findBySaison", Episode.class);
            query.setParameter("saisonId", saisonId);
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de l’épisode par saison.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    @Override
    public Episode getEpisodeBySerie(final int serieId) throws DaoException {
        EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Episode> query = em.createNamedQuery("Episode.findBySerie", Episode.class);
            query.setParameter("serieId", serieId);
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de l’épisode par série.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    @Override
    public int getNextNumeroEpisode(final int saisonId) throws DaoException {
        EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Long> query = em.createQuery(
                "SELECT COALESCE(MAX(s.numero), 0) FROM Episode s WHERE s.saison.id = :saisonId",
                Long.class
            );
            query.setParameter("saisonId", saisonId);
            final Long max = query.getSingleResult();
            return max.intValue() + 1;
        } catch (Exception e) {
            throw new DaoException("Erreur lors du calcul du numéro de l’épisode.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }
}
