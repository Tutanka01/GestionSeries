package fr.pau.univ.series.servlets;

import java.io.IOException;
import java.util.List;

import fr.pau.univ.series.dao.impl.bdd.DaoFactory;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Saison;
import fr.pau.univ.series.model.Serie;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/liste")
public class ListeSeries extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	public void doGet(final HttpServletRequest request, final HttpServletResponse response)
			throws ServletException, IOException {
		try {
			 // 🔹 Récupération de toutes les séries depuis la base
            List<Serie> series = DaoFactory.getInstance().getSerieDao().readAllSeries();
            request.setAttribute("series", series);
			
			  // 🔹 Calcul des totaux
            int totalSaisons = 0;
            int totalEpisodes = 0;

            for (Serie s : series) {
                if (s.getSaisons() != null) {
                    totalSaisons += s.getSaisons().size();
                    for (Saison sa : s.getSaisons()) {
                        if (sa.getEpisodes() != null) {
                            totalEpisodes += sa.getEpisodes().size();
                        }
                    }
                }
            }

            // 🔹 Ajout des totaux dans la requête pour le JSP
            request.setAttribute("totalSaisons", totalSaisons);
            request.setAttribute("totalEpisodes", totalEpisodes);
            
		}catch (DaoException e) {
			request.setAttribute("erreur", e.getMessage());
			e.printStackTrace();
		}
		
		this.getServletContext().getRequestDispatcher("/ListeSeries.jsp").forward(request, response);
	}
}
