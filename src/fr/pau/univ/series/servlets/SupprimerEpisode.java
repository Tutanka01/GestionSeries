package fr.pau.univ.series.servlets;

import java.io.IOException;

import fr.pau.univ.series.dao.impl.bdd.DaoFactory;
import fr.pau.univ.series.dao.interfaces.IEpisodeDao;
import fr.pau.univ.series.dao.interfaces.ISaisonDao;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.exception.SeriesException;
import fr.pau.univ.series.model.Episode;
import fr.pau.univ.series.model.Saison;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/supprimerEpisode")
public class SupprimerEpisode extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            //int serieId = Integer.parseInt(request.getParameter("serie"));
            int saisonId = Integer.parseInt(request.getParameter("saison"));
            int episodeId = Integer.parseInt(request.getParameter("episode"));
            DaoFactory.getInstance().getSaisonDao().removeEpisodeFromSaison(saisonId, episodeId);


        } catch (DaoException e) {
            e.printStackTrace();
            request.setAttribute("erreur", e.getMessage());
        }

        // Redirection vers la liste des séries
        response.sendRedirect(request.getContextPath().concat("/liste"));
    }
}
