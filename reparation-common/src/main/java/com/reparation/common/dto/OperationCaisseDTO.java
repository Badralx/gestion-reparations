package com.reparation.common.dto;

import com.reparation.common.enums.NatureOperation;
import com.reparation.common.enums.SensOperation;

/** Une ligne de caisse (activité 04). */
public class OperationCaisseDTO {

    public Long id;
    public SensOperation sens;
    public NatureOperation nature;
    public double montant;
    public String justification;
}
