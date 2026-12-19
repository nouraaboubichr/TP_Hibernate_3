package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class EmployeService extends GenericDao<Employe> {
    public EmployeService() { super(Employe.class); }
    public List<Tache> findTachesRealisees(int employeId) {
        return read(s -> s.createQuery("select distinct e.tache from EmployeTache e where e.employe.id = :id and e.dateDebutReelle is not null and e.dateFinReelle is not null", Tache.class)
                .setParameter("id", employeId).list());
    }
    public List<Projet> findProjetsGeres(int employeId) {
        return read(s -> s.createQuery("from Projet p where p.chefProjet.id = :id order by p.id", Projet.class)
                .setParameter("id", employeId).list());
    }
    public void afficherTachesRealisees(int employeId) {
        findTachesRealisees(employeId).forEach(t -> System.out.printf("%d - %s%n", t.getId(), t.getNom()));
    }
    public void afficherProjetsGeres(int employeId) {
        findProjetsGeres(employeId).forEach(p -> System.out.printf("%d - %s%n", p.getId(), p.getNom()));
    }
}
