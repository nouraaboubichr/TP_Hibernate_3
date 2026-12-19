package ma.projet.service;

import ma.projet.beans.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class MariageService extends GenericDao<Mariage> {
    public MariageService() { super(Mariage.class); }
    
}
