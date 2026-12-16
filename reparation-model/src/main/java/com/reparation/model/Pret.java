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
 * Prêt entre deux réparateurs. Génère une sortie chez le prêteur et une entrée
 * chez l'emprunteur. Contraintes (vérifiées dans le service) :
 * {prêteur != emprunteur} {même boutique}. À CONFIRMER : acceptation par l'emprunteur.
 */
@Entity
@Table(name = "pret")
public class Pret {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private double montant;

    /** Réparateur 1 (prêteur) -- 0..* prêtsAccordés */
    @ManyToOne(optional = false)
    @JoinColumn(name = "preteur_id", nullable = false)
    private Reparateur preteur;

    /** Réparateur 1 (emprunteur) -- 0..* prêtsReçus */
    @ManyToOne(optional = false)
    @JoinColumn(name = "emprunteur_id", nullable = false)
    private Reparateur emprunteur;

    public Pret() {
    }

    public Pret(double montant, Reparateur preteur, Reparateur emprunteur) {
        this.montant = montant;
        this.preteur = preteur;
        this.emprunteur = emprunteur;
    }

    public Long getId() { return id; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public Reparateur getPreteur() { return preteur; }
    public void setPreteur(Reparateur preteur) { this.preteur = preteur; }

    public Reparateur getEmprunteur() { return emprunteur; }
    public void setEmprunteur(Reparateur emprunteur) { this.emprunteur = emprunteur; }
}
