package com.reparation.common.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * Un seul Gson configuré pour tout le projet (serveur ET client Swing),
 * pour que le JSON soit identique des deux côtés.
 */
public final class GsonFactory {

    private static final Gson GSON = new GsonBuilder()
            .serializeNulls()
            .setPrettyPrinting()
            .create();

    private GsonFactory() {
    }

    public static Gson gson() {
        return GSON;
    }
}
