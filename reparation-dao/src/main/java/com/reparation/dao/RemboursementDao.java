package com.reparation.dao;

import com.reparation.model.Remboursement;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class RemboursementDao extends GenericDao<Remboursement, Long> {

    public RemboursementDao(EntityManager em) {
        super(em, Remboursement.class);
    }

    public List<Remboursement> findByPret(Long pretId) {
        return em.createQuery("SELECT r FROM Remboursement r WHERE r.pret.id = :p", Remboursement.class)
                .setParameter("p", pretId)
                .getResultList();
    }

    public double totalRembourse(Long pretId) {
        Double total = em.createQuery("SELECT SUM(r.montant) FROM Remboursement r WHERE r.pret.id = :p", Double.class)
                .setParameter("p", pretId)
                .getSingleResult();
        return total == null ? 0 : total;
    }
}
