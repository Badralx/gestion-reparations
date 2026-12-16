package com.reparation.service;

import com.reparation.common.dto.OperationCaisseDTO;
import com.reparation.common.enums.SensOperation;

import java.util.List;

/** Cas « Consulter sa caisse », « Consulter les caisses », « Consulter sa part » (activité 04). */
public class CaisseService {

    /** Le réparateur ne voit QUE sa propre caisse. TODO : CaisseDao + OperationCaisseDao. */
    public List<OperationCaisseDTO> consulterSaCaisse(Long reparateurId) {
        throw new UnsupportedOperationException("TODO consulterSaCaisse");
    }

    /** Le propriétaire choisit un réparateur de SA boutique et consulte sa caisse. TODO. */
    public List<OperationCaisseDTO> consulterCaisseReparateur(Long proprietaireId, Long reparateurId) {
        throw new UnsupportedOperationException("TODO consulterCaisseReparateur");
    }

    /** Solde = somme des entrées - somme des sorties. TODO. */
    public double solde(Long reparateurId) {
        throw new UnsupportedOperationException("TODO solde");
    }

    /**
     * Autre opération justifiée (dépense, etc.). À CONFIRMER : nature, qui l'enregistre, justification.
     * TODO.
     */
    public OperationCaisseDTO enregistrerOperationJustifiee(Long reparateurId, SensOperation sens,
                                                            double montant, String justification) {
        throw new UnsupportedOperationException("TODO enregistrerOperationJustifiee");
    }

    /**
     * Part du propriétaire = somme, pour chaque réparateur, des paiements réellement reçus
     * (OperationCaisseDao.totalPaiementsReparations) x pourcentage / 100.
     * À CONFIRMER : fréquence, enregistrée en sortie de caisse ou seulement calculée.
     * TODO.
     */
    public double calculerPartProprietaire(Long proprietaireId) {
        throw new UnsupportedOperationException("TODO calculerPartProprietaire");
    }
}
