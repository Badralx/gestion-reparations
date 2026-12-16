package com.reparation.service;

import com.reparation.common.dto.OperationCaisseDTO;
import com.reparation.common.enums.NatureOperation;

/** Cas « Enregistrer un paiement » (activité 03, séquence 09). */
public class PaiementService {

    /**
     * enregistrerPaiement(nature, montant) pour une réparation du réparateur.
     * nature = avance ou resteAPayer uniquement. Seules les sommes réellement reçues sont enregistrées.
     * TODO : vérifier propriété de la réparation, créer OperationCaisse(entree, nature, montant)
     * liée à la réparation, dans la caisse du réparateur. Mise à jour du reste à payer : À CONFIRMER.
     */
    public OperationCaisseDTO enregistrerPaiement(Long reparateurId, Long reparationId,
                                                  NatureOperation nature, double montant) {
        throw new UnsupportedOperationException("TODO enregistrerPaiement");
    }
}
