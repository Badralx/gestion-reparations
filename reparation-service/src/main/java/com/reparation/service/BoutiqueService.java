package com.reparation.service;

import com.reparation.model.Boutique;
import com.reparation.model.Reparateur;

/** Cas du propriétaire : « Créer une boutique », « Créer un compte réparateur ». */
public class BoutiqueService {

    /**
     * Créer une boutique (numéro de patente obligatoire et unique).
     * TODO : vérifier que le numéro n'existe pas, enregistrer la boutique.
     */
    public Boutique creerBoutique(Long proprietaireId, String numeroPatente) {
        throw new UnsupportedOperationException("TODO creerBoutique");
    }

    /**
     * Créer un compte réparateur avec son pourcentage (part du propriétaire).
     * TODO : créer le Reparateur (premiereConnexion = true) ET sa Caisse dans la même transaction.
     */
    public Reparateur creerReparateur(Long proprietaireId, String identifiant, String motDePasseInitial,
                                      double pourcentage) {
        throw new UnsupportedOperationException("TODO creerReparateur");
    }
}
