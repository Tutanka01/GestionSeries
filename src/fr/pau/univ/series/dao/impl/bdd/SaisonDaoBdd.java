package fr.pau.univ.series.dao.impl.bdd;

import java.util.List;

import fr.pau.univ.series.dao.interfaces.ISaisonDao;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Episode;
import fr.pau.univ.series.model.Saison;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

public class SaisonDaoBdd implements ISaisonDao {
	
	private final DaoBddHelper bdd;
	
	public SaisonDaoBdd() throws DaoException {
		this.bdd = DaoBddHelper.getInstance();
	}


	@Override
	public Saison createSaison(final Saison s, final boolean useTransaction) throws DaoException{
		 try {
	            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.PERSIST);
	            return s;
	        } catch (final PersistenceException e) {
	            throw new DaoException("Impossible de créer l’épisode.", e);
	        }
	}

	@Override
	public Saison readSaison(final int saisonId) throws DaoException {
		 EntityManager em = null;
	        try {
	            em = this.bdd.createEntityManager();
	            final TypedQuery<Saison> query = em.createNamedQuery("Saison.findById", Saison.class);
	            query.setParameter("saisonId", saisonId);
	            return query.getResultStream().findFirst().orElse(null);
	        } catch (Exception e) {
	            throw new DaoException("Erreur lors de la récupération de la saison.", e);
	        } finally {
	            if (em != null && em.isOpen()) em.close();
	        }
	}

	@Override
	public List<Saison> readAllSaisons() throws DaoException {
		  EntityManager em = null;
	        try {
	            em = this.bdd.createEntityManager();
	            final TypedQuery<Saison> query = em.createNamedQuery("Saison.findAll", Saison.class);
	            return query.getResultList();
	        } catch (Exception e) {
	            throw new DaoException("Erreur lors de la récupération de tous les saison.", e);
	        } finally {
	            if (em != null && em.isOpen()) em.close();
	        }
	}

	@Override
	public Saison readSaisonByEpisode(final int idEpisode) throws DaoException {
		EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Saison> query = em.createNamedQuery("Saison.findByEpisode", Saison.class);
            query.setParameter("idEpisode", idEpisode);
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de la saison par l'épisode.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
	}

	@Override
	public void updateSaison(final Saison s, final boolean useTransaction) throws DaoException{
		try {
            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.MERGE);
        } catch (final PersistenceException e) {
            throw new DaoException("Impossible de modifier la saison.", e);
        }

	}

	@Override
	public void deleteSaison(final Saison s, final boolean useTransaction) throws DaoException{

		  try {
	            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.REMOVE);
	        } catch (final PersistenceException e) {
	            throw new DaoException("Impossible de supprimer la saison.", e);
	        }

	}


	@Override
	public Saison readSaisonBySerie(int idSerie) throws DaoException {
		EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Saison> query = em.createNamedQuery("Saison.findBySerie", Saison.class);
            query.setParameter("idSerie", idSerie);
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de l’épisode par série.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
	}
	
	public int getNextNumeroSaison(final int serieId) throws DaoException {
		 EntityManager em = null;
	        try {
	            em = this.bdd.createEntityManager();
	            final TypedQuery<Long> query = em.createQuery(
	                "SELECT COALESCE(MAX(s.numero), 0) FROM Saison s WHERE s.serie.id = :serieId",
	                Long.class
	            );
	            query.setParameter("serieId", serieId);
	            final Long max = query.getSingleResult();
	            return max.intValue() + 1;
	        } catch (Exception e) {
	            throw new DaoException("Erreur lors du calcul du numéro de saison", e);
	        } finally {
	            if (em != null && em.isOpen()) em.close();
	        }
	}


	@Override
	public void removeEpisodeFromSaison(int idSaison, int idEpisode) throws DaoException {
		 EntityManager em = DaoBddHelper.getInstance().createEntityManager();
		    try {
		        em.getTransaction().begin();

		        Saison saison = em.find(Saison.class, idSaison);
		        Episode episode = em.find(Episode.class, idEpisode);

		        saison.getEpisodes().remove(episode);
		        em.remove(episode); // suppression explicite, ou automatique via orphanRemoval

		        em.getTransaction().commit();
		    } catch (Exception e) {
		        em.getTransaction().rollback();
		        throw new DaoException("Erreur lors de la suppression de l’épisode de la saison", e);
		    } finally {
		        em.close();
		    }
		
	}


}
