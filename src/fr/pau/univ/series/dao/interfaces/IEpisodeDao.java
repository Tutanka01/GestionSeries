package fr.pau.univ.series.dao.interfaces;

import java.util.List;

import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Episode;

public interface IEpisodeDao {
	public Episode createEpisode(final Episode s, final boolean useTransaction) throws DaoException;
	public Episode readEpisode(final int episodeId) throws DaoException;
	public List<Episode> readAllEpisodes() throws DaoException;
	public Episode getEpisodeByIds(final int serieId, final int saisonId, final int episodeId) throws DaoException;
	public Episode getEpisodeBySaison(final int  saisonId) throws DaoException;
	public Episode getEpisodeBySerie(final int serieId) throws DaoException;
	public void updateEpisode(final Episode s, final boolean useTransaction) throws DaoException;
	public void deleteEpisode(final Episode s, final boolean useTransaction) throws DaoException;
	public int getNextNumeroEpisode(final int episodeId) throws DaoException;

}
