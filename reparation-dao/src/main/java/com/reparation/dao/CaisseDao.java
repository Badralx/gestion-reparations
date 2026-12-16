package com.reparation.dao;

import com.reparation.model.Caisse;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class CaisseDao extends GenericDao<Caisse, Long> {

    public CaisseDao(EntityManager em) {
        super(em, Caisse.class);
    }

    public Optional<Caisse> findByReparateur(Long reparateurId) {
        return em.createQuery("SELECT c FROM Caisse c WHERE c.reparateur.id = :r", Caisse.class)
                .setParameter("r", reparateurId)
                .getResultStream().findFirst();
    }
}
