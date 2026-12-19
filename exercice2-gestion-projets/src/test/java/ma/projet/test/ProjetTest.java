package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import java.time.LocalDate;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ProjetTest {
    @AfterAll
    static void fermerHibernate() { ma.projet.util.HibernateUtil.shutdown(); }

    @Test
    void testCrudEtRequetes() {
        EmployeService es = new EmployeService(); ProjetService ps = new ProjetService();
        TacheService ts = new TacheService(); EmployeTacheService ets = new EmployeTacheService();
        LocalDate a = LocalDate.of(2026, 1, 1), b = a.plusDays(5);
        Employe e = new Employe("Nom", "Prénom", "0600000000"); assertTrue(es.create(e));
        Projet p = new Projet("Test", a, b, e); assertTrue(ps.create(p));
        Tache t = new Tache("Analyse", a, b, 1500, p); assertTrue(ts.create(t));
        EmployeTache et = new EmployeTache(a,b,e,t); assertTrue(ets.create(et));
        assertEquals("Analyse", ts.getById(t.getId()).getNom());
        t.setNom("Analyse 2"); assertTrue(ts.update(t));
        assertEquals("Analyse 2", ts.getById(t.getId()).getNom());
        assertEquals(1, es.findTachesRealisees(e.getId()).size());
        assertEquals(1, es.findProjetsGeres(e.getId()).size());
        assertEquals(1, ps.findTachesPlanifiees(p.getId()).size());
        assertEquals(1, ps.findTachesRealisees(p.getId()).size());
        assertEquals(1, ts.findPrixSuperieur1000().size());
        assertEquals(1, ts.findRealiseesEntreDates(a,b).size());
        assertEquals(1500.0, ps.calculerCoutGlobal(p.getId()), 0.01);
        assertEquals(5L, ps.calculerDureeReelleTotale(p.getId()));
        assertTrue(ets.delete(et)); assertTrue(ts.delete(t)); assertTrue(ps.delete(p)); assertTrue(es.delete(e));
        assertNull(ts.getById(t.getId()));
    }
}
