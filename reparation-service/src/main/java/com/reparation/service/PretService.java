package com.reparation.service;

import com.reparation.common.dto.PretDTO;

import java.util.List;

/** Cas « Accorder un prêt », « Enregistrer un remboursement », « Consulter ses prêts » (activité 05, séq. 10). */
public class PretService {

    /**
     * accorderPret(emprunteur, montant).
     * Contraintes : prêteur != emprunteur, même boutique, montant > 0.
     * TODO en UNE transaction : enregistrerPret, sortie (pret) chez le prêteur,
     * entrée (pret) chez l'emprunteur, les 2 OperationCaisse liées au prêt.
     */
    public PretDTO accorderPret(Long preteurId, Long emprunteurId, double montant) {
        throw new UnsupportedOperationException("TODO accorderPret");
    }

    /**
     * enregistrerRemboursement(prêt, montant).
     * TODO en UNE transaction : Remboursement, sortie chez l'emprunteur, entrée chez le prêteur.
     * Ne pas dépasser le reste dû. À CONFIRMER : qui enregistre, une ou plusieurs fois.
     */
    public PretDTO enregistrerRemboursement(Long reparateurId, Long pretId, double montant) {
        throw new UnsupportedOperationException("TODO enregistrerRemboursement");
    }

    /** Réparateur : ses propres prêts (accordés et reçus). TODO. */
    public List<PretDTO> consulterSesPrets(Long reparateurId) {
        throw new UnsupportedOperationException("TODO consulterSesPrets");
    }

    /** Propriétaire : prêts de tous les réparateurs de sa boutique. TODO. */
    public List<PretDTO> consulterPretsDeLaBoutique(Long proprietaireId) {
        throw new UnsupportedOperationException("TODO consulterPretsDeLaBoutique");
    }
}
