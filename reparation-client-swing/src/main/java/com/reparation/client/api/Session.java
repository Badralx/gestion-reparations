package com.reparation.client.api;

import com.reparation.common.dto.LoginResponse;

/** Utilisateur connecté dans l'application Swing. */
public final class Session {

    private static LoginResponse courant;

    private Session() {
    }

    public static void ouvrir(LoginResponse login) {
        courant = login;
    }

    public static LoginResponse get() {
        return courant;
    }

    public static Long utilisateurId() {
        return courant == null ? null : courant.utilisateurId;
    }

    public static void fermer() {
        courant = null;
    }
}
