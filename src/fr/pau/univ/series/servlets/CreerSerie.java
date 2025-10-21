package fr.pau.univ.series.servlets;

import java.io.IOException;

import fr.pau.univ.series.dao.impl.bdd.DaoFactory;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Serie;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/creerSerie")
public class CreerSerie extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public CreerSerie() {
        super();
    }

    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {

        final String nom = request.getParameter("nomNvlleSerie");
        System.out.println(">> Création série avec nom = " + nom);


        if (nom != null && !nom.isBlank()) {
            try {
                // Crée l'objet métier
                Serie serie = new Serie(nom);

                // Persiste en base via le DAO
                DaoFactory.getInstance().getSerieDao().createSerie(serie,true);

            } catch (DaoException e) {
                request.setAttribute("erreur", "Erreur DAO : " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Redirection vers la liste des séries
        String redir = request.getContextPath().concat("/liste");
        response.sendRedirect(redir);
    }
}
