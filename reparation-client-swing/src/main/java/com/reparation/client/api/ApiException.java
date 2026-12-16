package com.reparation.client.api;

/** Erreur renvoyée par le serveur (message lisible pour l'utilisateur). */
public class ApiException extends RuntimeException {

    private final int status;

    public ApiException(int status, String message) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}
