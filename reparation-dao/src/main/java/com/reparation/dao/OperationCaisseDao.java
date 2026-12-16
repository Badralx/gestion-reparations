package com.reparation.dao;

import com.reparation.common.enums.NatureOperation;
import com.reparation.model.OperationCaisse;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class OperationCaisseDao extends GenericDao<OperationCaisse, Long> {

    public OperationCaisseDao(EntityManager em) {
        super(em, OperationCaisse.class);
    }

    public List<OperationCaisse> findByCaisse(Long caisseId) {
        return em.createQuery("SELECT o FROM OperationCaisse o WHERE o.caisse.id = :c ORDER BY o.id",
                        OperationCaisse.class)
                .setParameter("c", caisseId)
                .getResultList();
    }

    /** Base de calcul de la part du propriétaire : paiements réellement reçus pour les réparations. */
    public double totalPaiementsReparations(Long caisseId) {
        Double total = em.createQuery("SELECT SUM(o.montant) FROM OperationCaisse o "
                        + "WHERE o.caisse.id = :c AND o.nature IN (:avance, :reste)", Double.class)
                .setParameter("c", caisseId)
                .setParameter("avance", NatureOperation.avance)
                .setParameter("reste", NatureOperation.resteAPayer)
                .getSingleResult();
        return total == null ? 0 : total;
    }
}
