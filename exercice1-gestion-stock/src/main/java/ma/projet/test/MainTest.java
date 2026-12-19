package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import ma.projet.util.HibernateUtil;
import java.time.LocalDate;
import java.util.List;

public class MainTest {
    public static void main(String[] args) {
        try {
            CategorieService cs = new CategorieService();
            ProduitService ps = new ProduitService();
            CommandeService cos = new CommandeService();
            LigneCommandeService ls = new LigneCommandeService();
            Categorie c = new Categorie("INF", "Informatique");
            save(cs.create(c));
            Produit p1 = new Produit("ES12", 120, c);
            Produit p2 = new Produit("ZR85", 100, c);
            Produit p3 = new Produit("EE85", 200, c);
            for (Produit p : List.of(p1, p2, p3)) save(ps.create(p));
            Commande commande = new Commande(LocalDate.of(2013, 3, 14));
            save(cos.create(commande));
            save(ls.create(new LigneCommandeProduit(7, p1, commande)));
            save(ls.create(new LigneCommandeProduit(14, p2, commande)));
            save(ls.create(new LigneCommandeProduit(5, p3, commande)));
            System.out.println("\nProduits par catégorie :");
            ps.afficherProduitsParCategorie(c.getId());
            System.out.println("\nProduits commandés entre deux dates :");
            ps.afficherProduitsCommandesEntreDates(LocalDate.of(2013, 3, 1), LocalDate.of(2013, 3, 31));
            System.out.println("\nDétail de commande :");
            ps.afficherProduitsCommande(commande.getId());
            System.out.println("\nProduits dont le prix > 100 DH :");
            ps.afficherProduitsPrixSuperieur100();
        } finally {
            HibernateUtil.shutdown();
        }
    }
    private static void save(boolean success) {
        if (!success) throw new IllegalStateException("Insertion impossible");
    }

}
