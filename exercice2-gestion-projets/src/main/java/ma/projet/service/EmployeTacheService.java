package ma.projet.service;

import ma.projet.classes.*;
import ma.projet.dao.GenericDao;
import java.util.List;
import java.time.LocalDate;


public class EmployeTacheService extends GenericDao<EmployeTache> {
    public EmployeTacheService() { super(EmployeTache.class); }
    
}
