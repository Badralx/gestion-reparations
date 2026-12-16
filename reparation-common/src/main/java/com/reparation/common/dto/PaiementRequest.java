package com.reparation.common.dto;

import com.reparation.common.enums.NatureOperation;

/** Séquence 09 : enregistrerPaiement(nature, montant) pour une réparation. */
public class PaiementRequest {

    public Long reparationId;
    public NatureOperation nature;
    public double montant;
}
