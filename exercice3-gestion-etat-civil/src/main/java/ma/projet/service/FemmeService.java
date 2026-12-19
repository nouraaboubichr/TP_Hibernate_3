package ma.projet.service;

import ma.projet.beans.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class FemmeService extends GenericDao<Femme> {
    public FemmeService() { super(Femme.class); }
    public Femme findPlusAgee() {
        return read(s -> s.createQuery("from Femme f order by f.dateNaissance asc, f.id", Femme.class)
                .setMaxResults(1).uniqueResult());
    }
    // Le modèle contient un total par mariage, pas les dates de naissance des enfants.
    // On additionne donc le nombre d'enfants des mariages recouvrant la période.
    public long nombreEnfantsEntreDates(int femmeId, LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) throw new IllegalArgumentException("Dates invalides");
        return read(s -> {
            Number result = (Number) s.getNamedQuery("Mariage.nombreEnfants")
                    .setParameter("id", femmeId).setParameter("debut", debut).setParameter("fin", fin).uniqueResult();
            return result.longValue();
        });
    }
    public List<Femme> findMarieesAuMoinsDeuxFois() {
        return read(s -> s.createNamedQuery("Mariage.femmesMarieesDeuxFois", Femme.class).list());
    }
    public void afficherFemmesMarieesAuMoinsDeuxFois() {
        findMarieesAuMoinsDeuxFois().forEach(f -> System.out.println(f.getNom() + " " + f.getPrenom()));
    }
}
