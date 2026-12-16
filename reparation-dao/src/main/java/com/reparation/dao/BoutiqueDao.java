package com.reparation.dao;

import com.reparation.model.Boutique;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class BoutiqueDao extends GenericDao<Boutique, String> {

    public BoutiqueDao(EntityManager em) {
        super(em, Boutique.class);
    }

    public Optional<Boutique> findByProprietaire(Long proprietaireId) {
        return em.createQuery("SELECT b FROM Boutique b WHERE b.proprietaire.id = :p", Boutique.class)
                .setParameter("p", proprietaireId)
                .getResultStream().findFirst();
    }
}
