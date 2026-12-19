package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class LigneCommandeProduitService extends GenericDao<LigneCommandeProduit> {
    public LigneCommandeProduitService() { super(LigneCommandeProduit.class); }
    public List<LigneCommandeProduit> findByCommande(int commandeId) {
        return read(s -> s.createQuery("from LigneCommandeProduit l where l.commande.id = :id order by l.id", LigneCommandeProduit.class)
                .setParameter("id", commandeId).list());
    }
}
