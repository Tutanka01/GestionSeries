package fr.pau.univ.series.services;

import fr.pau.univ.series.dao.impl.bdd.SaisonDaoBdd;
import fr.pau.univ.series.exception.DaoException;
import fr.pau.univ.series.model.Saison;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/saisons") // -> l’URL de base sera /api/saisons
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SaisonsService {

    private final SaisonDaoBdd saisonDao;

    public SaisonsService() throws DaoException {
        this.saisonDao = new SaisonDaoBdd();
    }

    // ➤ 1️⃣ Lire toutes les saisons
    @GET
    public Response getAllSaisons() {
        try {
            List<Saison> saisons = saisonDao.readAllSaisons();
            return Response.ok(saisons).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 2️⃣ Lire une saison par ID
    @GET
    @Path("/{id}")
    public Response getSaisonById(@PathParam("id") int id) {
        try {
            Saison s = saisonDao.readSaison(id);
            if (s == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Saison non trouvée pour id=" + id).build();
            }
            return Response.ok(s).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 3️⃣ Créer une saison
    @POST
    public Response createSaison(Saison saison) {
        try {
            Saison created = saisonDao.createSaison(saison, true);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 4️⃣ Mettre à jour une saison
    @PUT
    @Path("/{id}")
    public Response updateSaison(@PathParam("id") int id, Saison saison) {
        try {
            Saison existing = saisonDao.readSaison(id);
            if (existing == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            saison.setId(id); // Assure-toi que le bon ID est mis
            saisonDao.updateSaison(saison, true);
            return Response.ok(saison).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 5️⃣ Supprimer une saison
    @DELETE
    @Path("/{id}")
    public Response deleteSaison(@PathParam("id") int id) {
        try {
            Saison s = saisonDao.readSaison(id);
            if (s == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            saisonDao.deleteSaison(s, true);
            return Response.noContent().build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    // ➤ 6️⃣ Récupérer les saisons d’une série
    @GET
    @Path("/serie/{idSerie}")
    public Response getSaisonsBySerie(@PathParam("idSerie") int idSerie) {
        try {
            Saison s = saisonDao.readSaisonBySerie(idSerie);
            return Response.ok(s).build();
        } catch (DaoException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }
}
