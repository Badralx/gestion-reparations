package com.reparation.dao;

import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

/**
 * CRUD commun à toutes les entités. Chaque DAO reçoit l'EntityManager de la
 * transaction en cours (voir JpaUtil.inTransaction), ce qui permet à un service
 * d'utiliser plusieurs DAO dans la même transaction.
 */
public abstract class GenericDao<T, ID> {

    protected final EntityManager em;
    private final Class<T> type;

    protected GenericDao(EntityManager em, Class<T> type) {
        this.em = em;
        this.type = type;
    }

    public T save(T entity) {
        em.persist(entity);
        return entity;
    }

    public T update(T entity) {
        return em.merge(entity);
    }

    public Optional<T> findById(ID id) {
        return Optional.ofNullable(em.find(type, id));
    }

    public List<T> findAll() {
        return em.createQuery("SELECT e FROM " + type.getSimpleName() + " e", type).getResultList();
    }

    public void delete(T entity) {
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }
}
