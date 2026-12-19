package ma.projet.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.io.InputStream;
import java.util.Properties;
import ma.projet.classes.*;

public final class HibernateUtil {
    private static final SessionFactory FACTORY = build();
    private HibernateUtil() {}

    private static SessionFactory build() {
        Properties properties = new Properties();
        try (InputStream in = HibernateUtil.class.getResourceAsStream("/application.properties")) {
            if (in == null) throw new IllegalStateException("application.properties introuvable");
            properties.load(in);
            // Les tests Maven peuvent fournir une base H2 isolée.
            for (String key : properties.stringPropertyNames()) {
                String override = System.getProperty(key);
                if (override != null) properties.setProperty(key, override);
            }
            Configuration cfg = new Configuration().setProperties(properties);
            cfg.addAnnotatedClass(Categorie.class);
            cfg.addAnnotatedClass(Produit.class);
            cfg.addAnnotatedClass(Commande.class);
            cfg.addAnnotatedClass(LigneCommandeProduit.class);
            return cfg.buildSessionFactory();
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() { return FACTORY; }
    public static void shutdown() { FACTORY.close(); }
}
