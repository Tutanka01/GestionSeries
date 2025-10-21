package fr.pau.univ.series.dao.interfaces;

import java.util.List;

import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Saison;

public interface ISaisonDao {
	public Saison createSaison(final Saison s, final boolean useTransaction) throws DaoException;
	public Saison readSaison(final int saisonId) throws DaoException;
	public List<Saison> readAllSaisons() throws DaoException;
	public Saison readSaisonByEpisode(final int idEpisode) throws DaoException;
	public Saison readSaisonBySerie(final int idSerie) throws DaoException;
	public void updateSaison(final Saison s, final boolean useTransaction) throws DaoException;
	public void deleteSaison(final Saison s, final boolean useTransaction) throws DaoException;
	public void removeEpisodeFromSaison(final int idSaison, final int idEpisode) throws DaoException;
	public int getNextNumeroSaison(final int saisonId) throws DaoException;

}
