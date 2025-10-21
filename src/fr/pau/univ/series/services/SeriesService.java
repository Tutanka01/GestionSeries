package fr.pau.univ.series.services;

import fr.pau.univ.series.dao.impl.bdd.SerieDaoBdd;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Serie;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.List;

/**
 * Service REST pour la gestion des séries
 * Accessible via l’URL : /api/series
 */
@Path("/series")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SeriesService {

    private final SerieDaoBdd serieDao;

    public SeriesService() {
        try {
            this.serieDao = new SerieDaoBdd();
        } catch (DaoException e) {
            throw new RuntimeException("Erreur lors de l’initialisation du DAO SerieDaoBdd", e);
        }
    }

    /**
     * GET /api/series
     * → Liste toutes les séries
     */
    @GET
    public Response getAllSeries() {
        try {
            List<Serie> series = serieDao.readAllSeries();
            return Response.ok(series).build();
        } catch (DaoException e) {
            return Response.serverError()
                    .entity("Erreur lors de la récupération des séries : " + e.getMessage())
                    .build();
        }
    }

    /**
     * GET /api/series/{id}
     * → Récupère une série par son identifiant
     */
    @GET
    @Path("/{id}")
    public Response getSerieById(@PathParam("id") int id) {
        try {
            Serie serie = serieDao.readSerie(id);
            if (serie == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Aucune série trouvée avec l'id : " + id)
                        .build();
            }
            return Response.ok(serie).build();
        } catch (DaoException e) {
            return Response.serverError()
                    .entity("Erreur lors de la récupération de la série : " + e.getMessage())
                    .build();
        }
    }

    /**
     * GET /api/series/byName/{nom}
     * → Récupère une série par son nom
     */
    @GET
    @Path("/byName/{nom}")
    public Response getSerieByNom(@PathParam("nom") String nom) {
        try {
            Serie serie = serieDao.readSerieByNom(nom);
            if (serie == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Aucune série trouvée avec le nom : " + nom)
                        .build();
            }
            return Response.ok(serie).build();
        } catch (DaoException e) {
            return Response.serverError()
                    .entity("Erreur lors de la récupération de la série : " + e.getMessage())
                    .build();
        }
    }

    /**
     * POST /api/series
     * → Crée une nouvelle série
     */
    @POST
    public Response createSerie(Serie serie) {
        try {
            Serie created = serieDao.createSerie(serie, true);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (DaoException e) {
            return Response.serverError()
                    .entity("Erreur lors de la création de la série : " + e.getMessage())
                    .build();
        }
    }

    /**
     * PUT /api/series/{id}
     * → Met à jour une série existante
     */
    @PUT
    @Path("/{id}")
    public Response updateSerie(@PathParam("id") int id, Serie updatedSerie) {
        try {
            Serie existing = serieDao.readSerie(id);
            if (existing == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Série non trouvée avec l'id : " + id)
                        .build();
            }

            existing.setToutVu(updatedSerie.isToutVu());
            // existing.setNom(updatedSerie.getNom()); // si tu veux aussi permettre la modif du nom
            serieDao.updateSerie(existing, true);

            return Response.ok(existing).build();
        } catch (DaoException e) {
            return Response.serverError()
                    .entity("Erreur lors de la mise à jour de la série : " + e.getMessage())
                    .build();
        }
    }

    /**
     * DELETE /api/series/{id}
     * → Supprime une série par son identifiant
     */
    @DELETE
    @Path("/{id}")
    public Response deleteSerie(@PathParam("id") int id) {
        try {
            Serie serie = serieDao.readSerie(id);
            if (serie == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Aucune série trouvée avec l'id : " + id)
                        .build();
            }

            serieDao.deleteSerie(serie, true);
            return Response.noContent().build();

        } catch (DaoException e) {
            return Response.serverError()
                    .entity("Erreur lors de la suppression de la série : " + e.getMessage())
                    .build();
        }
    }
}
