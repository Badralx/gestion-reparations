package com.reparation.common.dto;

/** Séquence 06 : seConnecter(identifiant, motDePasse). */
public class LoginRequest {

    public String identifiant;
    public String motDePasse;

    public LoginRequest() {
    }

    public LoginRequest(String identifiant, String motDePasse) {
        this.identifiant = identifiant;
        this.motDePasse = motDePasse;
    }
}
