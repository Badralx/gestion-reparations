package com.reparation.dao;

import com.reparation.model.Pret;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class PretDao extends GenericDao<Pret, Long> {

    public PretDao(EntityManager em) {
        super(em, Pret.class);
    }

    /** « Consulter ses prêts » : prêts accordés ET reçus. */
    public List<Pret> findByReparateur(Long reparateurId) {
        return em.createQuery("SELECT p FROM Pret p WHERE p.preteur.id = :r OR p.emprunteur.id = :r", Pret.class)
                .setParameter("r", reparateurId)
                .getResultList();
    }

    /** « Consulter les prêts de tous les réparateurs » (propriétaire). */
    public List<Pret> findByBoutique(String numeroPatente) {
        return em.createQuery("SELECT p FROM Pret p WHERE p.preteur.boutique.numeroPatente = :b", Pret.class)
                .setParameter("b", numeroPatente)
                .getResultList();
    }
}
