package com.reparation.model;

import com.reparation.common.enums.Etat;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reparation")
public class Reparation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Généré par le système. À CONFIRMER : format et unicité. */
    @Column(nullable = false, unique = true, length = 30)
    private String codeSuivi;

    /** Montants de la réparation entière (pas par appareil). */
    private double avance;
    private double resteAPayer;

    /** Client = attributs, pas une classe (À CONFIRMER). */
    @Column(nullable = false)
    private String nomClient;
    private String telephoneClient;

    /** Réparateur 1 --enregistre-- 0..* Réparation */
    @ManyToOne(optional = false)
    @JoinColumn(name = "reparateur_id", nullable = false)
    private Reparateur reparateur;

    /** Composition : Réparation 1 <>-- 1..* Appareil */
    @OneToMany(mappedBy = "reparation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Appareil> appareils = new ArrayList<>();

    public Reparation() {
    }

    public Reparation(String nomClient, String telephoneClient, Reparateur reparateur) {
        this.nomClient = nomClient;
        this.telephoneClient = telephoneClient;
        this.reparateur = reparateur;
    }

    /** Garde les deux côtés de la composition synchronisés. */
    public void ajouterAppareil(Appareil appareil) {
        appareils.add(appareil);
        appareil.setReparation(this);
    }

    /** /coutTotal : dérivé, somme des coûts des appareils. */
    public double getCoutTotal() {
        return appareils.stream().mapToDouble(Appareil::getCout).sum();
    }

    /**
     * /etat : dérivé des états des appareils (activité 14, états 13).
     * Règles confirmées : tous terminés -> termine ; tous livrés -> livre ;
     * au moins un bloqué -> bloque. Autres combinaisons : À CONFIRMER (enCours par défaut).
     */
    public Etat getEtat() {
        if (appareils.isEmpty()) {
            return Etat.enCours;
        }
        if (appareils.stream().allMatch(a -> a.getEtat() == Etat.termine)) {
            return Etat.termine;
        }
        if (appareils.stream().allMatch(a -> a.getEtat() == Etat.livre)) {
            return Etat.livre;
        }
        if (appareils.stream().anyMatch(a -> a.getEtat() == Etat.bloque)) {
            return Etat.bloque;
        }
        return Etat.enCours;
    }

    public Long getId() { return id; }

    public String getCodeSuivi() { return codeSuivi; }
    public void setCodeSuivi(String codeSuivi) { this.codeSuivi = codeSuivi; }

    public double getAvance() { return avance; }
    public void setAvance(double avance) { this.avance = avance; }

    public double getResteAPayer() { return resteAPayer; }
    public void setResteAPayer(double resteAPayer) { this.resteAPayer = resteAPayer; }

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public String getTelephoneClient() { return telephoneClient; }
    public void setTelephoneClient(String telephoneClient) { this.telephoneClient = telephoneClient; }

    public Reparateur getReparateur() { return reparateur; }
    public void setReparateur(Reparateur reparateur) { this.reparateur = reparateur; }

    public List<Appareil> getAppareils() { return appareils; }
}
