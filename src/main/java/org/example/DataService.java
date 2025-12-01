package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class DataService {

    public Pelicula savePelicula(Pelicula pelicula) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(pelicula);
        tx.commit();
        em.close();
        return pelicula;
    }

    public Optional<Pelicula> findPeliculaById(int id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        Pelicula entity = em.find(Pelicula.class, id);
        em.close();
        return Optional.ofNullable(entity);
    }

    public List<Pelicula> findPeliculasConBajaPuntuacion() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        String jpql = "SELECT DISTINCT p FROM Pelicula p JOIN p.opiniones o WHERE o.puntuacion <= 3";
        TypedQuery<Pelicula> query = em.createQuery(jpql, Pelicula.class);
        List<Pelicula> peliculas = query.getResultList();
        em.close();
        return peliculas;
    }

    public Opinion saveOpinion(Opinion opinion) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(opinion);
        tx.commit();
        em.close();
        return opinion;
    }

    public List<Opinion> findOpinionByEmail(String email) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        String jpql = "SELECT o FROM Opinion o WHERE o.usuario = :email";
        TypedQuery<Opinion> query = em.createQuery(jpql, Opinion.class);
        query.setParameter("email", email);
        List<Opinion> opinions = query.getResultList();
        em.close();
        return opinions;
    }
}
