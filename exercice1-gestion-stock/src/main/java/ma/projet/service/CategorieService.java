package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class CategorieService extends GenericDao<Categorie> {
    public CategorieService() { super(Categorie.class); }
    
}
