package com.reparation.common.dto;

import com.reparation.common.enums.Etat;

import java.util.ArrayList;
import java.util.List;

/** Réparation complète (vue réparateur / propriétaire). */
public class ReparationDTO {

    public Long id;
    public String codeSuivi;
    public String nomClient;
    public String telephoneClient;
    public double avance;
    public double resteAPayer;
    public double coutTotal;
    public Etat etat;
    public List<AppareilDTO> appareils = new ArrayList<>();
}
