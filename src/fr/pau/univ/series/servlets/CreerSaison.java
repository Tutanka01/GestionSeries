package fr.pau.univ.series.servlets;

import java.io.IOException;

import fr.pau.univ.series.dao.impl.bdd.DaoFactory;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.exception.SeriesException;
import fr.pau.univ.series.model.Saison;
import fr.pau.univ.series.model.Serie;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/creerSaison")
public class CreerSaison extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public CreerSaison() {
        super();
    }

    @Override
    protected void doPost(final HttpServletRequest request, final HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Récupération des paramètres envoyés par le formulaire
            int serieId = Integer.parseInt(request.getParameter("serieId"));

            // ⚡ Ici je mets un nom et un numéro par défaut
            // Tu peux adapter : ex. "Saison " + (nbSaisons + 1)
            String nomSaison = request.getParameter("titreSaison");
            if (nomSaison == null || nomSaison.isBlank()) {
            	 System.out.println("Titre null");
                request.setAttribute("erreur", "Le titre de la saison est obligatoire");
                response.sendRedirect(request.getContextPath().concat("/liste"));
                return;
            }
            //String nomSaison = "Nouvelle saison";
            int numero = DaoFactory.getInstance().getSaisonDao().getNextNumeroSaison(serieId);

            // On lit la série associée
            Serie serie = DaoFactory.getInstance().getSerieDao().readSerie(serieId);

            if (serie != null) {
                // On crée l’objet saison              
            	Saison saison = new Saison(nomSaison, numero);
                // On l’associe à la série
                serie.addSaison(saison);

                // Persistance via DAO
                DaoFactory.getInstance().getSaisonDao().createSaison(saison,true);

            } else {
                request.setAttribute("erreur", "Impossible de trouver la série avec id=" + serieId);
            }

        } catch (DaoException e) {
            request.setAttribute("erreur", e.getMessage());
            e.printStackTrace();
        } catch (SeriesException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // Redirection vers la liste des séries
        String redir = request.getContextPath().concat("/liste");
        response.sendRedirect(redir);
    }
}
