package com.reparation.common.dto;

import com.reparation.common.enums.Etat;

import java.util.ArrayList;
import java.util.List;

/** Séquence 08 : ce que voit le client avec son code de suivi (sans compte). À CONFIRMER : infos affichées en plus de l'état. */
public class SuiviReparationDTO {

    public String codeSuivi;
    public Etat etat;
    public List<AppareilDTO> appareils = new ArrayList<>();
}
