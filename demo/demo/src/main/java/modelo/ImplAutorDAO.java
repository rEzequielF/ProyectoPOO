package modelo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.Collections;
import java.util.List;

public class ImplAutorDAO implements IAutorDAO {

    @Override
    public Autor insert(Autor autor) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(autor); // cascade persist publicacions
            em.getTransaction().commit();
            return autor;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public Autor update(Autor autor) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            Autor merged = em.merge(autor);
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
            Autor a = em.find(Autor.class, id);
            if (a != null) em.remove(a); // cuidado: también elimina publicaciones por cascade + orphanRemoval
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public Autor findById(Long id) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            return em.find(Autor.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public Autor findByIdWithPublicaciones(Long id) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            TypedQuery<Autor> q = em.createNamedQuery("Autor.findByIdWithPublicaciones", Autor.class);
            q.setParameter("id", id);
            return q.getSingleResult();
        } catch (Exception ex) {
            // no encontrado o error -> null
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Autor> findAll() {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            TypedQuery<Autor> q = em.createNamedQuery("Autor.findAll", Autor.class);
            return q.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
    }
}
