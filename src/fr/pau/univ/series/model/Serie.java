package fr.pau.univ.series.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jakarta.persistence.*;

import fr.pau.univ.series.exception.SeriesException;

@Entity
@Table(name = "serie")
@NamedQueries({
    // Lire toutes les séries
    @NamedQuery(
        name = "Serie.findAll",
        query = "SELECT s FROM Serie s"
    ),

    // Lire une série par son id
    @NamedQuery(
        name = "Serie.findById",
        query = "SELECT s FROM Serie s WHERE s.id = :serieId"
    ),

    // Lire une série par son nom
    @NamedQuery(
        name = "Serie.findByNom",
        query = "SELECT s FROM Serie s WHERE s.nom = :nomSerie"
    ),

    // Lire la série à partir d'une saison
    @NamedQuery(
        name = "Serie.findBySaison",
        query = "SELECT s FROM Serie s JOIN s.saisons sa WHERE sa.id = :saisonId"
    )
})
public class Serie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="nom",nullable = false, unique = true)
    private String nom;

    @Column(name = "tout_vu")
    private boolean toutVu = false;

    @OneToMany(mappedBy = "serie", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private  List<Saison> saisons = new ArrayList<>();

    protected Serie() {
        // Constructeur JPA obligatoire
    }

    public Serie(final String nom) {
        this.nom = nom;
    }

    public int getId() {
        return this.id;
    }

    public void setId(final int id) {
        this.id = id;
    }

    public final String getNom() {
        return this.nom;
    }

    public final Collection<Saison> getSaisons() {
        return this.saisons;
    }

    public Saison addSaison(final Saison s) throws SeriesException {
        this.saisons.add(s);
        s.setSerie(this); // côté inverse de la relation
        return s;
    }

    public void removeSaison(final Saison s) throws SeriesException {
        if (!this.saisons.contains(s)) {
            throw new SeriesException("Aucune saison trouvée avec l'identifiant ".concat(Integer.toString(s.getId())));
        }
        this.saisons.remove(s);
        s.setSerie(null);
    }

    public final void setToutVu(final boolean toutVu) {
        this.toutVu = toutVu;
    }

    public boolean isToutVu() {
        this.toutVu = true;
        if (!this.saisons.isEmpty()) {
            for (final Saison s : this.saisons) {
                if (!s.isToutVu()) {
                    this.toutVu = false;
                    return this.toutVu;
                }
            }
        }
        return this.toutVu;
    }

    public Saison getSaisonById(final int id) throws SeriesException {
        for (final Saison saison : this.saisons) {
            if (saison.getId() == id) {
                return saison;
            }
        }
        throw new SeriesException("Aucune saison trouvée avec l'identifiant ".concat(Integer.toString(id)));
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
        if (!(obj instanceof Serie)) {
            return false;
        }
        return ((Serie) obj).getId() == getId();
    }
}
