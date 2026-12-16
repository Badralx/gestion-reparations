package com.reparation.service;

import com.reparation.common.dto.AppareilDTO;
import com.reparation.common.dto.ReparationDTO;
import com.reparation.common.dto.SuiviReparationDTO;
import com.reparation.common.enums.Etat;
import com.reparation.dao.JpaUtil;
import com.reparation.dao.ReparationDao;

import java.util.List;

/**
 * Cas « Créer une réparation » (séq. 07), « Suivre ses réparations » (activité 14),
 * « Consulter l'état d'une réparation » (séq. 08).
 */
public class ReparationService {

    /**
     * Séquence 07 : creerReparation + ajouterAppareil (1..*) + renseignerMontants
     * + renseignerClient + enregistrerReparation -> genererCodeSuivi
     * -> opt [avance payée] enregistrerEntreeCaisse(avance).
     * TODO : tout faire dans UNE transaction ; au moins 1 appareil ;
     * si avance > 0 créer l'OperationCaisse (entree, avance) dans la caisse du réparateur.
     */
    public ReparationDTO creerReparation(Long reparateurId, String nomClient, String telephoneClient,
                                         List<AppareilDTO> appareils, double avance, double resteAPayer) {
        throw new UnsupportedOperationException("TODO creerReparation");
    }

    /** TODO : genererCodeSuivi() — format À CONFIRMER (ex : REP-2026-000123), doit être unique. */
    String genererCodeSuivi() {
        throw new UnsupportedOperationException("TODO genererCodeSuivi");
    }

    /**
     * Activité 14 : le réparateur modifie l'état d'un appareil d'une de SES réparations.
     * L'état de la réparation est recalculé automatiquement (Reparation.getEtat()).
     * TODO : vérifier que la réparation appartient au réparateur ; transitions À CONFIRMER.
     */
    public ReparationDTO changerEtatAppareil(Long reparateurId, Long appareilId, Etat nouvelEtat) {
        throw new UnsupportedOperationException("TODO changerEtatAppareil");
    }

    /** « Suivre ses réparations ». TODO : ReparationDao.findByReparateur + DtoMapper. */
    public List<ReparationDTO> listerReparationsDuReparateur(Long reparateurId) {
        throw new UnsupportedOperationException("TODO listerReparationsDuReparateur");
    }

    /** « Consulter les réparations de la boutique » (propriétaire, lecture seule). TODO. */
    public List<ReparationDTO> listerReparationsDeLaBoutique(Long proprietaireId) {
        throw new UnsupportedOperationException("TODO listerReparationsDeLaBoutique");
    }

    /**
     * Séquence 08 : consulterSuivi(codeSuivi) — client sans compte.
     * EXEMPLE COMPLET qui traverse toutes les couches (DAO -> service -> serveur -> Swing).
     */
    public SuiviReparationDTO consulterSuivi(String codeSuivi) {
        return JpaUtil.inTransaction(em -> new ReparationDao(em).findByCodeSuivi(codeSuivi)
                .map(DtoMapper::toSuiviDto)
                .orElseThrow(() -> new NotFoundException("Aucune réparation trouvée pour ce code")));
    }
}
