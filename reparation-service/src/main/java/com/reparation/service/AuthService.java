package com.reparation.service;

import com.reparation.common.dto.LoginResponse;
import com.reparation.common.enums.Role;
import com.reparation.dao.JpaUtil;
import com.reparation.dao.UtilisateurDao;
import com.reparation.model.Reparateur;
import com.reparation.model.Utilisateur;

/** Cas « Se connecter » et « Créer un nouveau mot de passe » (séquence 06). */
public class AuthService {

    /**
     * seConnecter(identifiant, motDePasse).
     * EXEMPLE COMPLET : à suivre comme modèle pour les autres méthodes.
     * TODO : comparer un hash (BCrypt) au lieu du mot de passe en clair.
     */
    public LoginResponse seConnecter(String identifiant, String motDePasse) {
        return JpaUtil.inTransaction(em -> {
            Utilisateur u = new UtilisateurDao(em).findByIdentifiant(identifiant)
                    .filter(x -> x.getMotDePasse().equals(motDePasse))
                    .orElseThrow(() -> new BusinessException("Identifiant ou mot de passe incorrect"));

            LoginResponse r = new LoginResponse();
            r.utilisateurId = u.getId();
            if (u instanceof Reparateur rep) {
                r.role = Role.REPARATEUR;
                r.premiereConnexion = rep.isPremiereConnexion();
            } else {
                r.role = Role.PROPRIETAIRE;
            }
            return r;
        });
    }

    /**
     * definirMotDePasse(nouveauMotDePasse) — imposé au réparateur à sa première connexion.
     * TODO : charger le réparateur, changer le mot de passe, premiereConnexion = false.
     */
    public void definirMotDePasse(Long reparateurId, String nouveauMotDePasse) {
        throw new UnsupportedOperationException("TODO definirMotDePasse");
    }
}
