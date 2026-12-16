package com.reparation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Réparateur 1 --possède-- 1 Caisse (chaque réparateur a une caisse indépendante).
 * PAS de composition : la suppression en cascade reste À CONFIRMER.
 */
@Entity
@Table(name = "caisse")
public class Caisse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "reparateur_id", nullable = false, unique = true)
    private Reparateur reparateur;

    public Caisse() {
    }

    public Caisse(Reparateur reparateur) {
        this.reparateur = reparateur;
    }

    public Long getId() { return id; }

    public Reparateur getReparateur() { return reparateur; }
    public void setReparateur(Reparateur reparateur) { this.reparateur = reparateur; }
}
