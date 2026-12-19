package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class ProjetService extends GenericDao<Projet> {
    public ProjetService() { super(Projet.class); }
    public List<Tache> findTachesPlanifiees(int projetId) {
        return read(s -> s.createQuery("from Tache t where t.projet.id = :id order by t.id", Tache.class)
                .setParameter("id", projetId).list());
    }
    public List<EmployeTache> findTachesRealisees(int projetId) {
        return read(s -> s.createQuery("from EmployeTache e where e.tache.projet.id = :id and e.dateDebutReelle is not null and e.dateFinReelle is not null order by e.tache.id", EmployeTache.class)
                .setParameter("id", projetId).list());
    }
    public void afficherTachesPlanifiees(int projetId) {
        findTachesPlanifiees(projetId).forEach(t -> System.out.printf("%d | %s | %s | %s%n", t.getId(), t.getNom(), t.getDateDebut(), t.getDateFin()));
    }
    public void afficherTachesRealisees(int projetId) {
        Projet p = getById(projetId);
        if (p == null) throw new IllegalArgumentException("Projet introuvable");
        java.time.format.DateTimeFormatter f = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.printf("Projet : %d    Nom : %s    Date début : %s%n", projetId, p.getNom(),
                p.getDateDebut().format(java.time.format.DateTimeFormatter.ofPattern("d MMMM yyyy", java.util.Locale.FRENCH)));
        System.out.printf("%-5s %-18s %-20s %s%n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");
        for (EmployeTache e : findTachesRealisees(projetId)) {
            System.out.printf("%-5d %-18s %-20s %s%n", e.getTache().getId(), e.getTache().getNom(),
                    e.getDateDebutReelle().format(f), e.getDateFinReelle().format(f));
        }
    }
    public double calculerCoutGlobal(int projetId) {
        return findTachesPlanifiees(projetId).stream().mapToDouble(Tache::getPrix).sum();
    }
    public long calculerDureeReelleTotale(int projetId) {
        return findTachesRealisees(projetId).stream().mapToLong(e ->
            java.time.temporal.ChronoUnit.DAYS.between(e.getDateDebutReelle(), e.getDateFinReelle())).sum();
    }
}
