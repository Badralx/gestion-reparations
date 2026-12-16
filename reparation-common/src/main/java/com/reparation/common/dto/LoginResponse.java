package com.reparation.common.dto;

import com.reparation.common.enums.Role;

/** Réponse de connexion. premiereConnexion = true : le réparateur doit définir un nouveau mot de passe. */
public class LoginResponse {

    public Long utilisateurId;
    public Role role;
    public boolean premiereConnexion;
}
