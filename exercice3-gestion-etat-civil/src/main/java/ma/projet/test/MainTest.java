package ma.projet.test;

import ma.projet.beans.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;
import java.time.LocalDate;
import java.util.List;

public class MainTest {
    public static void main(String[] args) {
        try {
            HommeService hs = new HommeService();
            FemmeService fs = new FemmeService();
            MariageService ms = new MariageService();
            String[][] noms = {{"SALIMA","RAMI"},{"AMAL","ALI"},{"WAFA","ALAOUI"},{"KARIMA","ALAMI"},
                {"NADIA","BENALI"},{"SARA","EL AMRANI"},{"IMANE","ZAHRA"},{"MERYEM","FASSI"},{"HIND","TAZI"},{"ASMAA","IDRISSI"}};
            Femme[] femmes = new Femme[10];
            for (int i=0; i<10; i++) {
                femmes[i] = new Femme(noms[i][0], noms[i][1], "060000001"+i, "Maroc", LocalDate.of(1965+i,1,1));
                save(fs.create(femmes[i]));
            }
            Homme[] hommes = new Homme[5];
            String[] prenoms = {"SAID","OMAR","AHMED","YASSINE","ALI"};
            for (int i=0; i<5; i++) {
                hommes[i] = new Homme("SAFI", prenoms[i], "060000002"+i, "Maroc", LocalDate.of(1960+i,1,1));
                save(hs.create(hommes[i]));
            }
            Homme h = hommes[0];
            save(ms.create(new Mariage(LocalDate.of(1990,9,3), null, 4, h, femmes[0])));
            save(ms.create(new Mariage(LocalDate.of(1995,9,3), null, 2, h, femmes[1])));
            save(ms.create(new Mariage(LocalDate.of(2000,11,4), null, 3, h, femmes[2])));
            save(ms.create(new Mariage(LocalDate.of(1989,9,3), LocalDate.of(1990,9,3), 0, h, femmes[3])));
            save(ms.create(new Mariage(LocalDate.of(1991,1,1), null, 1, hommes[1], femmes[3])));
            LocalDate debut = LocalDate.of(1989,1,1), fin = LocalDate.of(2020,12,31);
            System.out.println("Liste des femmes :");
            fs.getAll().forEach(f -> System.out.println(f.getNom() + " " + f.getPrenom()));
            Femme agee = fs.findPlusAgee();
            System.out.println("\nFemme la plus âgée : " + agee.getNom() + " " + agee.getPrenom());
            System.out.println("\nÉpouses d'un homme entre deux dates :");
            hs.afficherEpousesEntreDates(h.getId(), debut, fin);
            System.out.println("\nNombre d'enfants : " + fs.nombreEnfantsEntreDates(femmes[0].getId(), debut, fin));
            System.out.println("\nFemmes mariées au moins deux fois :");
            fs.afficherFemmesMarieesAuMoinsDeuxFois();
            System.out.println("\nHommes mariés à quatre femmes sur la période : " + hs.countHommesMariesQuatreFemmes(debut,fin));
            System.out.println("\nDétail des mariages :");
            hs.afficherMariages(h.getId());
        } finally {
            HibernateUtil.shutdown();
        }
    }
    private static void save(boolean success) {
        if (!success) throw new IllegalStateException("Insertion impossible");
    }

}
