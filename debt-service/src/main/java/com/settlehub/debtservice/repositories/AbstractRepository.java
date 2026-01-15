package com.settlehub.debtservice.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;

public class AbstractRepository<T , ID> {

    @PersistenceContext
    protected EntityManager entityManager;

    private final Class<T> entityClass;

    protected AbstractRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Transactional
    public T save(T entity){
         entityManager.persist(entity);
         return entity;
    }

    @Transactional
    public T update(T entity){
        return entityManager.merge(entity);
    }

    @Transactional
    public void delete(T entity){
        entityManager.remove(entity);
    }

    @Transactional
    public void bulkSave(List<T> entities){
       for(int i = 0 ; i < entities.size() ; i++){
           entityManager.persist(entities.get(i));
           if(i % 20 == 0){
               entityManager.flush();
               entityManager.clear();
           }
       }
    }

    public List<T> findAll(){
        String query = "SELECT * FROM" + entityClass.getSimpleName();
        return entityManager.createQuery(query, entityClass).getResultList();
    }
}
