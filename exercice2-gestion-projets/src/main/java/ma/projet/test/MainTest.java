package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;
import java.time.LocalDate;
import java.util.List;

public class MainTest {
    public static void main(String[] args) {
        try {
            EmployeService es = new EmployeService();
            ProjetService ps = new ProjetService();
            TacheService ts = new TacheService();
            EmployeTacheService ets = new EmployeTacheService();
            Employe chef = new Employe("SAFI", "Said", "0600000001");
            Employe employe = new Employe("RAMI", "Salima", "0600000002");
            save(es.create(chef)); save(es.create(employe));
            Projet projet = new Projet("Gestion de stock", d(1, 14), d(5, 1), chef);
            save(ps.create(projet));
            Tache t1 = new Tache("Analyse", d(2, 1), d(2, 25), 1200, projet);
            Tache t2 = new Tache("Conception", d(3, 1), d(3, 20), 1500, projet);
            Tache t3 = new Tache("Développement", d(4, 1), d(4, 30), 3000, projet);
            for (Tache t : List.of(t1,t2,t3)) save(ts.create(t));
            save(ets.create(new EmployeTache(d(2,10), d(2,20), employe,t1)));
            save(ets.create(new EmployeTache(d(3,10), d(3,15), employe,t2)));
            save(ets.create(new EmployeTache(d(4,10), d(4,25), employe,t3)));
            System.out.println("\nTâches réalisées par un employé :");
            es.afficherTachesRealisees(employe.getId());
            System.out.println("\nProjets gérés par un employé :");
            es.afficherProjetsGeres(chef.getId());
            System.out.println("\nTâches planifiées :");
            ps.afficherTachesPlanifiees(projet.getId());
            System.out.println("\nTâches réalisées :");
            ps.afficherTachesRealisees(projet.getId());
            System.out.println("\nTâches dont le prix est > 1000 DH :");
            ts.afficherPrixSuperieur1000();
            System.out.println("\nTâches réalisées entre deux dates :");
            ts.afficherRealiseesEntreDates(d(2,1), d(4,30));
            System.out.printf("Coût global : %.2f DH%n", ps.calculerCoutGlobal(projet.getId()));
            System.out.printf("Durée réelle cumulée : %d jours-personnes%n", ps.calculerDureeReelleTotale(projet.getId()));
        } finally {
            HibernateUtil.shutdown();
        }
    }
    private static void save(boolean success) {
        if (!success) throw new IllegalStateException("Insertion impossible");
    }
    private static LocalDate d(int mois, int jour) { return LocalDate.of(2013, mois, jour); }
}
