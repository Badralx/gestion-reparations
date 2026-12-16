package com.reparation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/** Identifiée par son numéro de patente (obligatoire et unique). */
@Entity
@Table(name = "boutique")
public class Boutique {

    @Id
    private String numeroPatente;

    /** Propriétaire 1 --possède-- 1 Boutique. À CONFIRMER : plusieurs boutiques par propriétaire ? */
    @OneToOne(optional = false)
    @JoinColumn(name = "proprietaire_id", nullable = false, unique = true)
    private Proprietaire proprietaire;

    // TODO À CONFIRMER : autres informations de la boutique (nom, adresse...)

    public Boutique() {
    }

    public Boutique(String numeroPatente, Proprietaire proprietaire) {
        this.numeroPatente = numeroPatente;
        this.proprietaire = proprietaire;
    }

    public String getNumeroPatente() { return numeroPatente; }
    public void setNumeroPatente(String numeroPatente) { this.numeroPatente = numeroPatente; }

    public Proprietaire getProprietaire() { return proprietaire; }
    public void setProprietaire(Proprietaire proprietaire) { this.proprietaire = proprietaire; }
}
