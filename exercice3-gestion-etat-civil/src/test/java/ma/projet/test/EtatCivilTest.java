package ma.projet.test;

import ma.projet.beans.*;
import ma.projet.service.*;
import java.time.LocalDate;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class EtatCivilTest {
    @AfterAll
    static void fermerHibernate() { ma.projet.util.HibernateUtil.shutdown(); }

    @Test
    void testCrudEtRequetes() {
        HommeService hs = new HommeService(); FemmeService fs = new FemmeService(); MariageService ms = new MariageService();
        LocalDate a = LocalDate.of(1990,1,1), b = LocalDate.of(2020,12,31);
        Homme h = new Homme("TEST", "H", "", "", LocalDate.of(1960,1,1)); assertTrue(hs.create(h));
        Homme h2 = new Homme("TEST", "H2", "", "", LocalDate.of(1960,1,1)); assertTrue(hs.create(h2));
        Femme[] femmes = new Femme[4]; Mariage[] mariages = new Mariage[4];
        for (int i=0;i<4;i++) {
            femmes[i] = new Femme("TEST", "F"+i, "", "", LocalDate.of(1965+i,1,1));
            assertTrue(fs.create(femmes[i]));
            mariages[i] = new Mariage(a.plusYears(i), i == 0 ? a.plusYears(1) : null, i+1, h, femmes[i]);
            assertTrue(ms.create(mariages[i]));
        }
        Mariage m2 = new Mariage(a.plusYears(2), null, 3, h2, femmes[0]); assertTrue(ms.create(m2));
        assertEquals(4, hs.findEpousesEntreDates(h.getId(),a,b).size());
        assertEquals(4, hs.findMariages(h.getId()).size());
        assertEquals(1L, hs.countHommesMariesQuatreFemmes(a,b));
        assertEquals(4L, fs.nombreEnfantsEntreDates(femmes[0].getId(),a,b));
        assertEquals(femmes[0].getId(), fs.findPlusAgee().getId());
        assertEquals(1, fs.findMarieesAuMoinsDeuxFois().size());
        femmes[0].setAdresse("Rabat"); assertTrue(fs.update(femmes[0]));
        assertEquals("Rabat", fs.getById(femmes[0].getId()).getAdresse());
        assertTrue(ms.delete(m2));
        for (Mariage m : mariages) assertTrue(ms.delete(m));
        for (Femme f : femmes) assertTrue(fs.delete(f));
        assertTrue(hs.delete(h)); assertTrue(hs.delete(h2)); assertNull(hs.getById(h.getId()));
    }
}
