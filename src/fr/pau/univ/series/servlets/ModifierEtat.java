package fr.pau.univ.series.servlets;

import java.io.IOException;

import fr.pau.univ.series.dao.impl.bdd.DaoFactory;
import fr.pau.univ.series.dao.interfaces.IEpisodeDao;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Episode;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/etat")
public class ModifierEtat extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {
        try {
            final int serieId = Integer.parseInt(request.getParameter("serie"));
            final int saisonId = Integer.parseInt(request.getParameter("saison"));
            final int episodeId = Integer.parseInt(request.getParameter("episode"));

            // Récupération du DAO
            IEpisodeDao episodeDao = DaoFactory.getInstance().getEpisodeDao();

            // Récupération de l'épisode
            Episode episode = episodeDao.getEpisodeByIds(serieId, saisonId, episodeId);

            if (episode == null) {
                request.setAttribute("erreur", "Épisode introuvable.");
                // Redirection vers la liste des séries
                response.sendRedirect(request.getContextPath().concat("/liste"));
                return;
            }

            // Inversion de l'état et persistance
            episode.setVu(!episode.isVu());
            episodeDao.updateEpisode(episode, true); // ici TRUE → ouvre et commit la transaction

        } catch (DaoException e) {
            e.printStackTrace();
            request.setAttribute("erreur", e.getMessage());
        }

        // Redirection vers la liste des séries
        String redir = request.getContextPath().concat("/liste");
        response.sendRedirect(redir);
    }
}
