package fr.pau.univ.series.services;

import fr.pau.univ.series.dao.impl.bdd.EpisodeDaoBdd;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Episode;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/episodes") // Accessible via /api/episodes
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EpisodesService {

    private final EpisodeDaoBdd episodeDao;

    public EpisodesService() throws DaoException {
        this.episodeDao = new EpisodeDaoBdd();
    }

    // ➤ 1️⃣ Lire tous les épisodes
    @GET
    public Response getAllEpisodes() {
        try {
            List<Episode> episodes = episodeDao.readAllEpisodes();
            return Response.ok(episodes).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 2️⃣ Lire un épisode par ID
    @GET
    @Path("/{id}")
    public Response getEpisodeById(@PathParam("id") int id) {
        try {
            Episode e = episodeDao.readEpisode(id);
            if (e == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Épisode non trouvé pour id=" + id).build();
            }
            return Response.ok(e).build();
        } catch (DaoException ex) {
            return Response.serverError().entity(ex.getMessage()).build();
        }
    }

    // ➤ 3️⃣ Créer un épisode
    @POST
    public Response createEpisode(Episode episode) {
        try {
            Episode created = episodeDao.createEpisode(episode, true);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 4️⃣ Mettre à jour un épisode
    @PUT
    @Path("/{id}")
    public Response updateEpisode(@PathParam("id") int id, Episode episode) {
        try {
            Episode existing = episodeDao.readEpisode(id);
            if (existing == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            episode.setId(id); // on force l’ID
            episodeDao.updateEpisode(episode, true);
            return Response.ok(episode).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 5️⃣ Supprimer un épisode
    @DELETE
    @Path("/{id}")
    public Response deleteEpisode(@PathParam("id") int id) {
        try {
            Episode e = episodeDao.readEpisode(id);
            if (e == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            episodeDao.deleteEpisode(e, true);
            return Response.noContent().build();
        } catch (DaoException ex) {
            return Response.serverError().entity(ex.getMessage()).build();
        }
    }

    // ➤ 6️⃣ Obtenir un épisode par saison
    @GET
    @Path("/saison/{idSaison}")
    public Response getEpisodeBySaison(@PathParam("idSaison") int idSaison) {
        try {
            Episode e = episodeDao.getEpisodeBySaison(idSaison);
            return Response.ok(e).build();
        } catch (DaoException ex) {
            return Response.serverError().entity(ex.getMessage()).build();
        }
    }

    // ➤ 7️⃣ Obtenir un épisode par série
    @GET
    @Path("/serie/{idSerie}")
    public Response getEpisodeBySerie(@PathParam("idSerie") int idSerie) {
        try {
            Episode e = episodeDao.getEpisodeBySerie(idSerie);
            return Response.ok(e).build();
        } catch (DaoException ex) {
            return Response.serverError().entity(ex.getMessage()).build();
        }
    }

    // ➤ 8️⃣ Récupérer le prochain numéro d’épisode d’une saison
    @GET
    @Path("/nextNumero/{idSaison}")
    public Response getNextNumeroEpisode(@PathParam("idSaison") int idSaison) {
        try {
            int next = episodeDao.getNextNumeroEpisode(idSaison);
            return Response.ok(next).build();
        } catch (DaoException ex) {
            return Response.serverError().entity(ex.getMessage()).build();
        }
    }

    // ➤ 9️⃣ Récupérer un épisode par série, saison et id
    @GET
    @Path("/triple/{idSerie}/{idSaison}/{idEpisode}")
    public Response getEpisodeByIds(
            @PathParam("idSerie") int idSerie,
            @PathParam("idSaison") int idSaison,
            @PathParam("idEpisode") int idEpisode) {
        try {
            Episode e = episodeDao.getEpisodeByIds(idSerie, idSaison, idEpisode);
            return Response.ok(e).build();
        } catch (DaoException ex) {
            return Response.serverError().entity(ex.getMessage()).build();
        }
    }
}
