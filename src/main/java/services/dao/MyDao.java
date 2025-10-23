package services.dao;

import config.JPAConexion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import services.interfaces.ICRUD;

import java.util.List;

public class MyDao implements ICRUD {
    @Override
    public <T> List<T> getALL(String nameQuery, Class<T> clazz) {
        EntityManager em = JPAConexion.getEntityManager();
        try{
            TypedQuery<T> query = em.createNamedQuery(nameQuery, clazz);
            return query.getResultList();

        }catch(Exception e){
            e.printStackTrace();

        }finally{
            em.close();
        }
        return null;
    }

    @Override
    public <T> void insert(T entity) {
        EntityManager em = JPAConexion.getEntityManager();
        try{
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        }catch(Exception e){
            em.getTransaction().rollback();
            e.printStackTrace();
        }finally{
            em.close();
        }
    }

    @Override
    public <T> void update(T entity) {
        EntityManager em = JPAConexion.getEntityManager();
        try{
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();

        }catch(Exception e){
            em.getTransaction().rollback();
            e.printStackTrace();
        }finally{
            em.close();
        }
    }

    @Override
    public <T> void delete(T entity) {
        EntityManager em = JPAConexion.getEntityManager();
        try{
            em.getTransaction().begin();
            em.remove(em.merge(entity));
            em.getTransaction().commit();
        }catch(Exception e){
            em.getTransaction().rollback();
            e.printStackTrace();
        }finally{
            em.close();
        }
    }

    @Override
    public <T> T findById(Integer id, Class<T> clazz) {
        EntityManager em = JPAConexion.getEntityManager();
        try{
            T Entity = em.find(clazz, id);
            return Entity;
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            em.close();
        }
        return null;
    }
}
