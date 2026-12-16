package com.reparation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reparateur")
public class Reparateur extends Utilisateur {

    /** Part du propriétaire, définie par celui-ci à la création du compte. */
    @Column(nullable = false)
    private double pourcentage;

    /** true tant que le réparateur n'a pas défini son propre mot de passe. */
    @Column(nullable = false)
    private boolean premiereConnexion = true;

    /** Boutique 1 --emploie-- 1..* Réparateur */
    @ManyToOne(optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    public Reparateur() {
    }

    public Reparateur(String identifiant, String motDePasse, double pourcentage, Boutique boutique) {
        super(identifiant, motDePasse);
        this.pourcentage = pourcentage;
        this.boutique = boutique;
    }

    public double getPourcentage() { return pourcentage; }
    public void setPourcentage(double pourcentage) { this.pourcentage = pourcentage; }

    public boolean isPremiereConnexion() { return premiereConnexion; }
    public void setPremiereConnexion(boolean premiereConnexion) { this.premiereConnexion = premiereConnexion; }

    public Boutique getBoutique() { return boutique; }
    public void setBoutique(Boutique boutique) { this.boutique = boutique; }
}
