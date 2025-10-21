package fr.pau.univ.series.dao.impl.bdd;

import java.util.List;

import fr.pau.univ.series.dao.interfaces.ISerieDao;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Serie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;

public class SerieDaoBdd implements ISerieDao {
	
	private final DaoBddHelper bdd;
	
	public SerieDaoBdd() throws DaoException {
		this.bdd = DaoBddHelper.getInstance();
	}

	@Override
	public Serie createSerie(final Serie s, final boolean useTransaction) throws DaoException {
        try {
            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.PERSIST);
            return s;
        } catch (final PersistenceException e) {
            throw new DaoException("Impossible de créer la série.", e);
        }
	}

	@Override
	public Serie readSerie(final int serieId) throws DaoException {
		EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Serie> query = em.createNamedQuery("Serie.findById", Serie.class);
            query.setParameter("serieId", serieId);
            return query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de la série.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
	}

	@Override
	public List<Serie> readAllSeries() throws DaoException {
		EntityManager em = null;
        try {
            em = this.bdd.createEntityManager();
            final TypedQuery<Serie> query = em.createNamedQuery("Serie.findAll", Serie.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de tous les séries.", e);
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
}

	@Override
	public Serie readSerieBySaison(final int saisonId)  throws DaoException{
		  EntityManager em = null;
	        try {
	            em = this.bdd.createEntityManager();
	            final TypedQuery<Serie> query = em.createNamedQuery("Serie.findBySaison", Serie.class);
	            query.setParameter("saisonId", saisonId);
	            return query.getResultStream().findFirst().orElse(null);
	        } catch (Exception e) {
	            throw new DaoException("Erreur lors de la récupération de la série par saison.", e);
	        } finally {
	            if (em != null && em.isOpen()) em.close();
	        }
	}

	@Override
	public void updateSerie(final Serie s, final boolean useTransaction) throws DaoException {
		   try {
	            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.MERGE);
	        } catch (final PersistenceException e) {
	            throw new DaoException("Impossible de modifier la série.", e);
	        }

	}

	@Override
	public void deleteSerie(final Serie s, final boolean useTransaction) throws DaoException{
		   try {
	            this.bdd.makePersistencyAction(s, useTransaction, PersistencyAction.REMOVE);
	        } catch (final PersistenceException e) {
	            throw new DaoException("Impossible de supprimer la série.", e);
	        }

	}

	@Override
	public Serie readSerieByNom(String nomSerie) throws DaoException {
		  EntityManager em = null;
	        try {
	            em = this.bdd.createEntityManager();
	            final TypedQuery<Serie> query = em.createNamedQuery("Serie.findByNom", Serie.class);
	            query.setParameter("nomSerie", nomSerie);
	            return query.getResultStream().findFirst().orElse(null);
	        } catch (Exception e) {
	            throw new DaoException("Erreur lors de la récupération de la série", e);
	        } finally {
	            if (em != null && em.isOpen()) em.close();
	        }
	}

}
