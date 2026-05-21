package modelo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.Collections;
import java.util.List;

public class ImplPublicacionDAO implements IPublicacionDAO {

    @Override
    public Publicacion insert(Publicacion p) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
            return p;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public Publicacion update(Publicacion p) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            Publicacion merged = em.merge(p);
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
            Publicacion p = em.find(Publicacion.class, id);
            if (p != null) em.remove(p);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public Publicacion findById(Long id) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            return em.find(Publicacion.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Publicacion> findAll() {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            TypedQuery<Publicacion> q = em.createQuery("SELECT p FROM Publicacion p", Publicacion.class);
            return q.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Publicacion> findByAnio(int anio) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            TypedQuery<Publicacion> q = em.createQuery(
                    "SELECT p FROM Publicacion p WHERE p.anioPublicacion.anio = :anio", Publicacion.class);
            q.setParameter("anio", anio);
            return q.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
    }
}