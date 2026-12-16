package com.reparation.common.dto;

import java.util.ArrayList;
import java.util.List;

/** Séquence 07 : tout ce que le réparateur saisit pour créer une réparation. */
public class CreerReparationRequest {

    public String nomClient;
    public String telephoneClient;
    public List<AppareilDTO> appareils = new ArrayList<>();
    public double avance;
    public double resteAPayer;
}
