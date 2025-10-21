package fr.pau.univ.series.dao.interfaces;

import java.util.List;

import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Serie;

public interface ISerieDao {
	public Serie createSerie(final Serie s, final boolean useTransaction) throws DaoException;
	public Serie readSerie(final int serieId) throws DaoException;
	public Serie readSerieByNom(final String nomSerie) throws DaoException;
	public List<Serie> readAllSeries() throws DaoException;
	public Serie readSerieBySaison(final int saisonId) throws DaoException;
	public void updateSerie(final Serie s, final boolean useTransaction) throws DaoException;
	public void deleteSerie(final Serie s, final boolean useTransaction) throws DaoException;

}
