package com.reparation.common.dto;

import com.reparation.common.enums.Etat;

/** Un appareil d'une réparation. */
public class AppareilDTO {

    public Long id;
    public String typeAppareil;
    public String causeReparation;
    public double cout;
    public Etat etat;
}
