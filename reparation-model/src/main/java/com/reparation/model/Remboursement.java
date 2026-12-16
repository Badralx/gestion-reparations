package com.reparation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Prêt 1 --rembourse-- 0..* Remboursement.
 * Sortie chez l'emprunteur, entrée chez le prêteur.
 * À CONFIRMER : remboursement en une ou plusieurs fois.
 */
@Entity
@Table(name = "remboursement")
public class Remboursement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private double montant;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pret_id", nullable = false)
    private Pret pret;

    public Remboursement() {
    }

    public Remboursement(double montant, Pret pret) {
        this.montant = montant;
        this.pret = pret;
    }

    public Long getId() { return id; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public Pret getPret() { return pret; }
    public void setPret(Pret pret) { this.pret = pret; }
}
