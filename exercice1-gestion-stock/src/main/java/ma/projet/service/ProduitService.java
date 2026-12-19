package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class ProduitService extends GenericDao<Produit> {
    public ProduitService() { super(Produit.class); }
    public List<Produit> findByCategorie(int categorieId) {
        return read(s -> s.createQuery("from Produit p where p.categorie.id = :id order by p.id", Produit.class)
                .setParameter("id", categorieId).list());
    }

    public List<Produit> findCommandesEntreDates(LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) throw new IllegalArgumentException("Dates invalides");
        return read(s -> s.createQuery("select distinct l.produit from LigneCommandeProduit l where l.commande.date between :debut and :fin", Produit.class)
                .setParameter("debut", debut).setParameter("fin", fin).list());
    }

    // Les lignes permettent aussi d'afficher la quantité commandée.
    public List<LigneCommandeProduit> findProduitsParCommande(int commandeId) {
        return new LigneCommandeService().findByCommande(commandeId);
    }

    public List<Produit> findPrixSuperieur100() {
        return read(s -> s.createNamedQuery("Produit.prixSuperieur100", Produit.class).list());
    }

    public void afficherProduitsParCategorie(int categorieId) {
        afficherProduits(findByCategorie(categorieId));
    }
    public void afficherProduitsCommandesEntreDates(LocalDate debut, LocalDate fin) {
        afficherProduits(findCommandesEntreDates(debut, fin));
    }
    public void afficherProduitsPrixSuperieur100() {
        afficherProduits(findPrixSuperieur100());
    }
    private void afficherProduits(List<Produit> produits) {
        produits.forEach(p -> System.out.printf("%s | %.2f DH%n", p.getReference(), p.getPrix()));
    }
    public void afficherProduitsCommande(int commandeId) {
        Commande commande = new CommandeService().getById(commandeId);
        if (commande == null) throw new IllegalArgumentException("Commande introuvable");
        System.out.printf("Commande : %d    Date : %s%n", commandeId, commande.getDate().format(
            java.time.format.DateTimeFormatter.ofPattern("d MMMM yyyy", java.util.Locale.FRENCH)));
        System.out.println("Liste des produits :");
        System.out.printf("%-12s %-12s %s%n", "Référence", "Prix", "Quantité");
        for (LigneCommandeProduit l : findProduitsParCommande(commandeId)) {
            System.out.printf("%-12s %-12s %d%n", l.getProduit().getReference(),
                    String.format("%.2f DH", l.getProduit().getPrix()), l.getQuantite());
        }
    }
}
