package com.reparation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/** Propriétaire 1 --possède-- 1 Boutique (le lien est porté par Boutique). */
@Entity
@Table(name = "proprietaire")
public class Proprietaire extends Utilisateur {

    public Proprietaire() {
    }

    public Proprietaire(String identifiant, String motDePasse) {
        super(identifiant, motDePasse);
    }
}
