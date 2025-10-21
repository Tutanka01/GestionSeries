package fr.pau.univ.series.servlets;

import java.io.IOException;

import fr.pau.univ.series.dao.impl.bdd.DaoFactory;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.exception.SeriesException;
import fr.pau.univ.series.model.Episode;
import fr.pau.univ.series.model.Saison;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/creerEpisode")
public class CreerEpisode extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1️⃣ Récupération des paramètres
            int saisonId = Integer.parseInt(request.getParameter("saison"));
            String nomEpisode = request.getParameter("nomEpisode");

            if (nomEpisode == null || nomEpisode.isBlank()) {
                request.setAttribute("erreur", "Le nom de l’épisode est obligatoire.");
                response.sendRedirect(request.getContextPath().concat("/liste"));
                return;
            }

            // 2️⃣ Calcul du prochain numéro d’épisode
            int numero = DaoFactory.getInstance().getEpisodeDao().getNextNumeroEpisode(saisonId);

            // 3️⃣ Lecture de la saison correspondante
            Saison saison = DaoFactory.getInstance().getSaisonDao().readSaison(saisonId);
            if (saison == null) {
                request.setAttribute("erreur", "Saison introuvable !");
                response.sendRedirect(request.getContextPath().concat("/liste"));
                return;
            }

            // 4️⃣ Création et association de l’épisode
            Episode episode = new Episode(nomEpisode, numero);
            episode.setSaison(saison); // associer la saison à l’épisode

            // 5️⃣ Persistance avec transaction (le DAO gère transaction)
            DaoFactory.getInstance().getEpisodeDao().createEpisode(episode, true);

            // 6️⃣ Optionnel : mise à jour de la saison (liste d’épisodes)
            saison.addEpisode(episode);
            DaoFactory.getInstance().getSaisonDao().updateSaison(saison, true);

        } catch (DaoException | SeriesException e) {
            // Gérer proprement l’erreur
            request.setAttribute("erreur", e.getMessage());
            e.printStackTrace();
        }

        // 7️⃣ Redirection finale
        String redir = request.getContextPath().concat("/liste");
        response.sendRedirect(redir);
    }
}
