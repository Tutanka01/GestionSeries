package fr.pau.univ.series.model;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;

@Entity
@Table(name = "episode")
@NamedQueries({
    // Lire tous les épisodes
    @NamedQuery(
        name = "Episode.findAll",
        query = "SELECT e FROM Episode e"
    ),

    // Lire un épisode par id
    @NamedQuery(
        name = "Episode.findById",
        query = "SELECT e FROM Episode e WHERE e.id = :episodeId"
    ),

    // Lire tous les épisodes d'une saison donnée
    @NamedQuery(
        name = "Episode.findBySaison",
        query = "SELECT e FROM Episode e WHERE e.saison.id = :saisonId"
    ),

    // Lire tous les épisodes d'une série donnée
    @NamedQuery(
        name = "Episode.findBySerie",
        query = "SELECT e FROM Episode e WHERE e.saison.serie.id = :serieId"
    ),

    // Lire un épisode précis par serieId + saisonId + episodeId
    @NamedQuery(
        name = "Episode.findByIds",
        query = "SELECT e FROM Episode e " +
                "WHERE e.id = :episodeId " +
                "AND e.saison.id = :saisonId " +
                "AND e.saison.serie.id = :serieId"
    )
})
public class Episode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="titre",nullable = false)
    private String titre;

    @Column(name="numero")
    private int numero;

    @Column(name="vu")
    private boolean vu = false;

    // Relation avec Saison (plusieurs épisodes appartiennent à une saison)
    @ManyToOne
    @JoinColumn(name = "saison_id", nullable = false)
    @JsonbTransient //empêcher la sérialisation récursive avec @JsonbTransient
    private Saison saison;

    // ✅ Constructeur sans argument requis par JPA
    protected Episode() {
    }

    public Episode(final String titre, final int numero) {
        this.titre = titre;
        this.numero = numero;
    }

    public int getId() {
        return this.id;
    }

    public void setId(final int id) {
        this.id = id;
    }

    public String getTitre() {
        return this.titre;
    }

    public int getNumero() {
        return this.numero;
    }

    public boolean isVu() {
        return this.vu;
    }

    public void setVu(final boolean vu) {
        this.vu = vu;
    }

    public Saison getSaison() {
        return saison;
    }

    public void setSaison(Saison saison) {
        this.saison = saison;
    }

    @Override
    public String toString() {
        return getTitre();
    }

    @Override
    public int hashCode() {
        return getId();
    }

    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Episode)) {
            return false;
        }
        return ((Episode) obj).getId() == getId();
    }
}
