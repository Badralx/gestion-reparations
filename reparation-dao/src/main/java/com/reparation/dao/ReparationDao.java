package com.reparation.dao;

import com.reparation.model.Reparation;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class ReparationDao extends GenericDao<Reparation, Long> {

    public ReparationDao(EntityManager em) {
        super(em, Reparation.class);
    }

    /** Séquence 08 : le client consulte avec son code de suivi. */
    public Optional<Reparation> findByCodeSuivi(String codeSuivi) {
        return em.createQuery("SELECT r FROM Reparation r LEFT JOIN FETCH r.appareils WHERE r.codeSuivi = :c",
                        Reparation.class)
                .setParameter("c", codeSuivi)
                .getResultStream().findFirst();
    }

    /** « Suivre ses réparations » : uniquement celles du réparateur. */
    public List<Reparation> findByReparateur(Long reparateurId) {
        return em.createQuery("SELECT r FROM Reparation r WHERE r.reparateur.id = :r", Reparation.class)
                .setParameter("r", reparateurId)
                .getResultList();
    }

    /** « Consulter les réparations de la boutique » (propriétaire). */
    public List<Reparation> findByBoutique(String numeroPatente) {
        return em.createQuery("SELECT r FROM Reparation r WHERE r.reparateur.boutique.numeroPatente = :b",
                        Reparation.class)
                .setParameter("b", numeroPatente)
                .getResultList();
    }
}
