package fr.pau.univ.series.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;

import fr.pau.univ.series.exception.SeriesException;

@Entity
@Table(name = "saison")
@NamedQueries({
    // Lire toutes les saisons
    @NamedQuery(
        name = "Saison.findAll",
        query = "SELECT s FROM Saison s"
    ),

    // Lire une saison par id
    @NamedQuery(
        name = "Saison.findById",
        query = "SELECT s FROM Saison s WHERE s.id = :saisonId"
    ),

    // Lire toutes les saisons d’une série donnée
    @NamedQuery(
        name = "Saison.findBySerie",
        query = "SELECT s FROM Saison s WHERE s.serie.id = :idSerie"
    ),

    // Lire la saison par épisode
    @NamedQuery(
        name = "Saison.findByEpisode",
        query = "SELECT s FROM Saison s JOIN s.episodes e WHERE e.id = :idEpisode"
    ),
    @NamedQuery(
    	    name = "Saison.findNotToutVu",
    	    query = "SELECT s FROM Saison s WHERE s.toutVu = false"
    	)

})
public class Saison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="numero")
    private int numero;

    @Column(name="nom",nullable = false)
    private String nom;

    @Column(name = "tout_vu")
    private boolean toutVu = false;

    // Relation avec Serie
    @ManyToOne
    @JoinColumn(name = "serie_id", nullable = false)
    @JsonbTransient //empêcher la sérialisation récursive avec @JsonbTransient
    private Serie serie;

    // Relation avec Episodes
    @OneToMany(mappedBy = "saison", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private final List<Episode> episodes = new ArrayList<>();

    // ✅ Constructeur sans argument requis par JPA
    protected Saison() {
    }

    public Saison(final String nom, final int numero) {
        this.nom = nom;
        this.numero = numero;
    }

    public int getId() {
        return this.id;
    }

    public void setId(final int id) {
        this.id = id;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(final int numero) {
        this.numero = numero;
    }

    public String getNom() {
        return this.nom;
    }

    public Collection<Episode> getEpisodes() {
        return this.episodes;
    }

    public Episode addEpisode(final Episode e) throws SeriesException {
        this.episodes.add(e);
        e.setSaison(this); // Relation inverse
        return e;
    }

    public void removeEpisode(final Episode e) throws SeriesException {
        if (!this.episodes.contains(e)) {
            throw new SeriesException("Aucun épisode trouvé avec l'identifiant " + e.getId());
        }
        this.episodes.remove(e);
        e.setSaison(null);
    }

    public void setToutVu(final boolean toutVu) {
        this.toutVu = toutVu;
    }

    public boolean isToutVu() {
        this.toutVu = true;
        if (!this.episodes.isEmpty()) {
            for (final Episode e : this.episodes) {
                if (!e.isVu()) {
                    this.toutVu = false;
                    return this.toutVu;
                }
            }
        }
        return this.toutVu;
    }

    public Episode getEpisodeById(final int id) throws SeriesException {
        for (final Episode ep : this.episodes) {
            if (ep.getId() == id) {
                return ep;
            }
        }
        throw new SeriesException("Aucun épisode trouvé avec l'identifiant " + id);
    }

    @Override
    public String toString() {
        return getNom();
    }

    @Override
    public int hashCode() {
        return getId();
    }

    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Saison)) {
            return false;
        }
        return ((Saison) obj).getId() == getId();
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    public Serie getSerie() {
        return this.serie;
    }
}
