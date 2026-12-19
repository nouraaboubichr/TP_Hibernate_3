package ma.projet.beans;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mariages", uniqueConstraints = @UniqueConstraint(columnNames = {"homme_id", "femme_id", "date_debut"}))
@NamedQueries({
    @NamedQuery(name = "Mariage.femmesMarieesDeuxFois", query = "select f from Femme f where (select count(m.id) from Mariage m where m.femme = f) >= 2 order by f.id")
})
@NamedNativeQuery(name = "Mariage.nombreEnfants", query = "SELECT COALESCE(SUM(nbr_enfant), 0) FROM mariages WHERE femme_id = :id AND date_debut <= :fin AND (date_fin IS NULL OR date_fin >= :debut)")
public class Mariage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "nbr_enfant", nullable = false)
    private int nbrEnfant;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "homme_id", nullable = false)
    private Homme homme;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "femme_id", nullable = false)
    private Femme femme;

    public Mariage() {}
    public Mariage(LocalDate dateDebut, LocalDate dateFin, int nbrEnfant, Homme homme, Femme femme) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrEnfant = nbrEnfant;
        this.homme = homme;
        this.femme = femme;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public int getNbrEnfant() { return nbrEnfant; }
    public void setNbrEnfant(int nbrEnfant) { this.nbrEnfant = nbrEnfant; }
    public Homme getHomme() { return homme; }
    public void setHomme(Homme homme) { this.homme = homme; }
    public Femme getFemme() { return femme; }
    public void setFemme(Femme femme) { this.femme = femme; }
}
