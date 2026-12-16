package com.reparation.common.dto;

import com.reparation.common.enums.SensOperation;

/** Autre opération de caisse justifiée (À CONFIRMER). */
public class OperationJustifieeRequest {

    public SensOperation sens;
    public double montant;
    public String justification;
}
