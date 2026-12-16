package com.reparation.service;

import com.reparation.common.dto.AppareilDTO;
import com.reparation.common.dto.OperationCaisseDTO;
import com.reparation.common.dto.ReparationDTO;
import com.reparation.common.dto.SuiviReparationDTO;
import com.reparation.model.Appareil;
import com.reparation.model.OperationCaisse;
import com.reparation.model.Reparation;

/**
 * Conversion entité -> DTO. On n'envoie JAMAIS une entité JPA en JSON
 * (boucles infinies, mots de passe, chargement paresseux).
 */
public final class DtoMapper {

    private DtoMapper() {
    }

    public static AppareilDTO toDto(Appareil a) {
        AppareilDTO d = new AppareilDTO();
        d.id = a.getId();
        d.typeAppareil = a.getTypeAppareil();
        d.causeReparation = a.getCauseReparation();
        d.cout = a.getCout();
        d.etat = a.getEtat();
        return d;
    }

    public static ReparationDTO toDto(Reparation r) {
        ReparationDTO d = new ReparationDTO();
        d.id = r.getId();
        d.codeSuivi = r.getCodeSuivi();
        d.nomClient = r.getNomClient();
        d.telephoneClient = r.getTelephoneClient();
        d.avance = r.getAvance();
        d.resteAPayer = r.getResteAPayer();
        d.coutTotal = r.getCoutTotal();
        d.etat = r.getEtat();
        r.getAppareils().forEach(a -> d.appareils.add(toDto(a)));
        return d;
    }

    /** Vue client : uniquement l'état (À CONFIRMER : autres informations). */
    public static SuiviReparationDTO toSuiviDto(Reparation r) {
        SuiviReparationDTO d = new SuiviReparationDTO();
        d.codeSuivi = r.getCodeSuivi();
        d.etat = r.getEtat();
        r.getAppareils().forEach(a -> d.appareils.add(toDto(a)));
        return d;
    }

    public static OperationCaisseDTO toDto(OperationCaisse o) {
        OperationCaisseDTO d = new OperationCaisseDTO();
        d.id = o.getId();
        d.sens = o.getSens();
        d.nature = o.getNature();
        d.montant = o.getMontant();
        d.justification = o.getJustification();
        return d;
    }
}
