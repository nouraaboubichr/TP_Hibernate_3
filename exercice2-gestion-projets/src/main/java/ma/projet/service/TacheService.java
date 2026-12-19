package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class TacheService extends GenericDao<Tache> {
    public TacheService() { super(Tache.class); }
    public List<Tache> findPrixSuperieur1000() {
        return read(s -> s.createNamedQuery("Tache.prixSuperieur1000", Tache.class).list());
    }
    public List<Tache> findRealiseesEntreDates(LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) throw new IllegalArgumentException("Dates invalides");
        return read(s -> s.createQuery("select distinct e.tache from EmployeTache e where e.dateDebutReelle >= :debut and e.dateFinReelle <= :fin", Tache.class)
                .setParameter("debut", debut).setParameter("fin", fin).list());
    }
    public void afficherPrixSuperieur1000() {
        findPrixSuperieur1000().forEach(t -> System.out.printf("%s | %.2f DH%n", t.getNom(), t.getPrix()));
    }
    public void afficherRealiseesEntreDates(LocalDate debut, LocalDate fin) {
        findRealiseesEntreDates(debut, fin).forEach(t -> System.out.println(t.getNom()));
    }
}
