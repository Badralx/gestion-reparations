package com.reparation.common.dto;

/** Un prêt entre deux réparateurs de la même boutique. */
public class PretDTO {

    public Long id;
    public Long preteurId;
    public Long emprunteurId;
    public double montant;
    public double montantRembourse;
}
