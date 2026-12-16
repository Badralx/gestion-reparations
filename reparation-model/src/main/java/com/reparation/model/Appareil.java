package com.reparation.model;

import com.reparation.common.enums.Etat;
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

/** Un appareil n'existe que dans le cadre d'une réparation (composition). */
@Entity
@Table(name = "appareil")
public class Appareil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** À CONFIRMER : texte libre ou liste fixe. */
    @Column(nullable = false)
    private String typeAppareil;

    /** À CONFIRMER : rattachée à l'appareil ou à la réparation. */
    private String causeReparation;

    private double cout;

    /** À CONFIRMER : état initial (enCours par défaut) et transitions autorisées. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Etat etat = Etat.enCours;

    @ManyToOne(optional = false)
    @JoinColumn(name = "reparation_id", nullable = false)
    private Reparation reparation;

    public Appareil() {
    }

    public Appareil(String typeAppareil, String causeReparation, double cout) {
        this.typeAppareil = typeAppareil;
        this.causeReparation = causeReparation;
        this.cout = cout;
    }

    public Long getId() { return id; }

    public String getTypeAppareil() { return typeAppareil; }
    public void setTypeAppareil(String typeAppareil) { this.typeAppareil = typeAppareil; }

    public String getCauseReparation() { return causeReparation; }
    public void setCauseReparation(String causeReparation) { this.causeReparation = causeReparation; }

    public double getCout() { return cout; }
    public void setCout(double cout) { this.cout = cout; }

    public Etat getEtat() { return etat; }
    public void setEtat(Etat etat) { this.etat = etat; }

    public Reparation getReparation() { return reparation; }
    void setReparation(Reparation reparation) { this.reparation = reparation; }
}
