package org.dao;

import jakarta.persistence.EntityManager;
import org.config.JPAUtil;
import org.model.Contato;

import java.util.List;


public class ContatoDAO {

    public List<Contato> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Contato> lista = null;
        try {
            lista = em.createQuery("FROM Contato", Contato.class).getResultList();
        } finally {
            em.close();
        }
        return lista;
    }

    public void save(Contato contato) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(contato);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    public void update(Contato contato) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(contato);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    public void delete(Contato contato) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Contato c = em.find(Contato.class, contato.getId());
            em.remove(c);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }
}