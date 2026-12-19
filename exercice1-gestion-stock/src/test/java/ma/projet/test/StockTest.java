package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import java.time.LocalDate;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class StockTest {
    @AfterAll
    static void fermerHibernate() { ma.projet.util.HibernateUtil.shutdown(); }

    @Test
    void testCrudEtRequetes() {
        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cos = new CommandeService();
        LigneCommandeService ls = new LigneCommandeService();
        Categorie cat = new Categorie("T", "Test"); assertTrue(cs.create(cat));
        Produit p = new Produit("P1", 120, cat); assertTrue(ps.create(p));
        Commande c = new Commande(LocalDate.of(2026, 1, 10)); assertTrue(cos.create(c));
        LigneCommandeProduit l = new LigneCommandeProduit(7, p, c); assertTrue(ls.create(l));
        assertEquals("P1", ps.getById(p.getId()).getReference());
        p.setPrix(150); assertTrue(ps.update(p));
        assertEquals(150f, ps.getById(p.getId()).getPrix(), 0.001f);
        assertEquals(1, ps.findByCategorie(cat.getId()).size());
        assertEquals(1, ps.findCommandesEntreDates(c.getDate(), c.getDate()).size());
        assertEquals(7, ps.findProduitsParCommande(c.getId()).get(0).getQuantite());
        assertTrue(ps.findPrixSuperieur100().stream().anyMatch(x -> x.getId() == p.getId()));
        assertTrue(ps.getAll().stream().anyMatch(x -> x.getId() == p.getId()));
        assertTrue(ls.delete(l)); assertTrue(cos.delete(c)); assertTrue(ps.delete(p)); assertTrue(cs.delete(cat));
        assertNull(ps.getById(p.getId()));
    }
}
