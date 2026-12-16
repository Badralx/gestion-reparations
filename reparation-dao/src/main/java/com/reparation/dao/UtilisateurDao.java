package com.reparation.dao;

import com.reparation.model.Utilisateur;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class UtilisateurDao extends GenericDao<Utilisateur, Long> {

    public UtilisateurDao(EntityManager em) {
        super(em, Utilisateur.class);
    }

    /** Séquence 06 : recherche par identifiant pour la connexion. */
    public Optional<Utilisateur> findByIdentifiant(String identifiant) {
        return em.createQuery("SELECT u FROM Utilisateur u WHERE u.identifiant = :id", Utilisateur.class)
                .setParameter("id", identifiant)
                .getResultStream().findFirst();
    }
}
