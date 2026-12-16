package com.reparation.dao;

import com.reparation.model.Reparateur;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class ReparateurDao extends GenericDao<Reparateur, Long> {

    public ReparateurDao(EntityManager em) {
        super(em, Reparateur.class);
    }

    public List<Reparateur> findByBoutique(String numeroPatente) {
        return em.createQuery("SELECT r FROM Reparateur r WHERE r.boutique.numeroPatente = :b", Reparateur.class)
                .setParameter("b", numeroPatente)
                .getResultList();
    }
}
