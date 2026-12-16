package com.reparation.model;

import com.reparation.common.enums.NatureOperation;
import com.reparation.common.enums.SensOperation;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Somme réellement reçue ou dépensée, enregistrée dans une caisse.
 * Liée à UNE origine au plus : réparation, prêt, remboursement {xor},
 * ou aucune pour une autre opération justifiée.
 */
@Entity
@Table(name = "operation_caisse")
public class OperationCaisse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private SensOperation sens;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private NatureOperation nature;

    @Column(nullable = false)
    private double montant;

    /** [0..1] À CONFIRMER : forme de la justification. */
    private String justification;

    /** Caisse 1 --enregistre-- 0..* OpérationCaisse */
    @ManyToOne(optional = false)
    @JoinColumn(name = "caisse_id", nullable = false)
    private Caisse caisse;

    /** Réparation 0..1 --paiement de-- 0..* OpérationCaisse */
    @ManyToOne
    @JoinColumn(name = "reparation_id")
    private Reparation reparation;

    /** Prêt 0..1 --génère-- 2 OpérationCaisse */
    @ManyToOne
    @JoinColumn(name = "pret_id")
    private Pret pret;

    /** Remboursement 0..1 --génère-- 2 OpérationCaisse */
    @ManyToOne
    @JoinColumn(name = "remboursement_id")
    private Remboursement remboursement;

    public OperationCaisse() {
    }

    public OperationCaisse(Caisse caisse, SensOperation sens, NatureOperation nature, double montant) {
        this.caisse = caisse;
        this.sens = sens;
        this.nature = nature;
        this.montant = montant;
    }

    /** Contrainte {xor} : au plus une origine. */
    public boolean origineValide() {
        int n = 0;
        if (reparation != null) n++;
        if (pret != null) n++;
        if (remboursement != null) n++;
        return n <= 1;
    }

    public Long getId() { return id; }

    public SensOperation getSens() { return sens; }
    public void setSens(SensOperation sens) { this.sens = sens; }

    public NatureOperation getNature() { return nature; }
    public void setNature(NatureOperation nature) { this.nature = nature; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public String getJustification() { return justification; }
    public void setJustification(String justification) { this.justification = justification; }

    public Caisse getCaisse() { return caisse; }
    public void setCaisse(Caisse caisse) { this.caisse = caisse; }

    public Reparation getReparation() { return reparation; }
    public void setReparation(Reparation reparation) { this.reparation = reparation; }

    public Pret getPret() { return pret; }
    public void setPret(Pret pret) { this.pret = pret; }

    public Remboursement getRemboursement() { return remboursement; }
    public void setRemboursement(Remboursement remboursement) { this.remboursement = remboursement; }
}
