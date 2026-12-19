package ma.projet.dao;

import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class GenericDao<T> implements IDao<T> {
    private final Class<T> type;
    public GenericDao(Class<T> type) { this.type = type; }

    private boolean write(Consumer<Session> operation) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                operation.accept(session);
                tx.commit();
                return true;
            } catch (RuntimeException e) {
                if (tx.isActive()) tx.rollback();
                e.printStackTrace();
                return false;
            }
        }
    }

    protected <R> R read(Function<Session, R> operation) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                R result = operation.apply(session);
                tx.commit();
                return result;
            } catch (RuntimeException e) {
                if (tx.isActive()) tx.rollback();
                throw e;
            }
        }
    }

    @Override public boolean create(T o) { return write(s -> s.persist(o)); }
    @Override public boolean update(T o) { return write(s -> s.merge(o)); }
    @Override public boolean delete(T o) { return write(s -> s.remove(s.contains(o) ? o : s.merge(o))); }
    @Override public T getById(int id) { return read(s -> s.get(type, id)); }
    @Override public List<T> getAll() {
        return read(s -> s.createQuery("from " + type.getSimpleName() + " order by id", type).list());
    }
}
