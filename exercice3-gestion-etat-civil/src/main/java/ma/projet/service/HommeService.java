package ma.projet.service;

import ma.projet.beans.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;
import javax.persistence.criteria.*;

public class HommeService extends GenericDao<Homme> {
    public HommeService() { super(Homme.class); }
    public List<Femme> findEpousesEntreDates(int hommeId, LocalDate debut, LocalDate fin) {
        verifierDates(debut, fin);
        return read(s -> s.createQuery("select distinct m.femme from Mariage m where m.homme.id = :id and m.dateDebut <= :fin and (m.dateFin is null or m.dateFin >= :debut)", Femme.class)
                .setParameter("id", hommeId).setParameter("debut", debut).setParameter("fin", fin).list());
    }
    public List<Femme> findEpouses(int hommeId) {
        return read(s -> s.createQuery("select distinct m.femme from Mariage m where m.homme.id = :id", Femme.class)
                .setParameter("id", hommeId).list());
    }
    public List<Mariage> findMariages(int hommeId) {
        return read(s -> s.createQuery("from Mariage m where m.homme.id = :id order by m.dateDebut, m.id", Mariage.class)
                .setParameter("id", hommeId).list());
    }
    // Criteria : compter les hommes ayant exactement quatre épouses distinctes
    // parmi les mariages qui recouvrent la période.
    public long countHommesMariesQuatreFemmes(LocalDate debut, LocalDate fin) {
        verifierDates(debut, fin);
        return read(s -> {
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<Integer> cq = cb.createQuery(Integer.class);
            Root<Mariage> m = cq.from(Mariage.class);
            Path<Integer> hommeId = m.get("homme").get("id");
            Path<Integer> femmeId = m.get("femme").get("id");
            cq.select(hommeId)
              .where(cb.lessThanOrEqualTo(m.<LocalDate>get("dateDebut"), fin),
                     cb.or(cb.isNull(m.get("dateFin")), cb.greaterThanOrEqualTo(m.<LocalDate>get("dateFin"), debut)))
              .groupBy(hommeId)
              .having(cb.equal(cb.countDistinct(femmeId), 4L));
            return (long) s.createQuery(cq).getResultList().size();
        });
    }
    public void afficherEpousesEntreDates(int hommeId, LocalDate debut, LocalDate fin) {
        findEpousesEntreDates(hommeId, debut, fin).forEach(f -> System.out.println(f.getNom() + " " + f.getPrenom()));
    }
    public void afficherMariages(int hommeId) {
        Homme homme = getById(hommeId);
        if (homme == null) throw new IllegalArgumentException("Homme introuvable");
        List<Mariage> mariages = findMariages(hommeId);
        System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());
        System.out.println("Mariages En Cours :");
        print(mariages, false);
        System.out.println("Mariages échoués :");
        print(mariages, true);
    }
    private void print(List<Mariage> mariages, boolean termines) {
        java.time.format.DateTimeFormatter f = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int i = 1;
        for (Mariage m : mariages) {
            if ((m.getDateFin() != null) != termines) continue;
            String nom = m.getFemme().getNom() + " " + m.getFemme().getPrenom();
            String dateFin = termines ? "    Date Fin : " + m.getDateFin().format(f) : "";
            System.out.printf("%d. Femme : %s   Date Début : %s%s   Nbr Enfants : %d%n",
                    i++, nom, m.getDateDebut().format(f), dateFin, m.getNbrEnfant());
        }
    }
    private void verifierDates(LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) throw new IllegalArgumentException("Dates invalides");
    }
}
