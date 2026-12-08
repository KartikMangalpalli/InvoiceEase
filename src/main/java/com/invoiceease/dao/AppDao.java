package com.invoiceease.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class AppDao {

    @PersistenceContext
    private EntityManager entityManager;

    public <T> T save(T entity) {
        return entityManager.merge(entity);
    }

    public <T> T find(Class<T> entityType, Object id) {
        return entityManager.find(entityType, id);
    }

    public <T> List<T> list(String jpql, Class<T> entityType, Object... parameters) {
        TypedQuery<T> query = entityManager.createQuery(jpql, entityType);

        for (int index = 0; index < parameters.length; index++) {
            query.setParameter(index + 1, parameters[index]);
        }

        return query.getResultList();
    }

    public long count(String jpql, Object... parameters) {
        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);

        for (int index = 0; index < parameters.length; index++) {
            query.setParameter(index + 1, parameters[index]);
        }

        return query.getSingleResult();
    }

    public void remove(Object entity) {
        Object managedEntity = entityManager.contains(entity)
                ? entity
                : entityManager.merge(entity);
        entityManager.remove(managedEntity);
    }
}