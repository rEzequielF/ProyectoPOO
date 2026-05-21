package modelo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.Collections;
import java.util.List;

public class ImplAnioPublicacionDAO implements IAnioPublicacionDAO {

    @Override
    public AnioPublicacion insert(AnioPublicacion anio) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(anio);
            em.getTransaction().commit();
            return anio;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public AnioPublicacion update(AnioPublicacion anio) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            AnioPublicacion merged = em.merge(anio);
            em.getTransaction().commit();
            return merged;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Long id) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            AnioPublicacion a = em.find(AnioPublicacion.class, id);
            if (a != null) em.remove(a);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public AnioPublicacion findById(Long id) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            return em.find(AnioPublicacion.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<AnioPublicacion> findAll() {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            TypedQuery<AnioPublicacion> q = em.createNamedQuery("AnioPublicacion.findAll", AnioPublicacion.class);
            return q.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
    }
}
