package com.reparation.client.api;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.reparation.common.dto.ApiError;
import com.reparation.common.dto.LoginRequest;
import com.reparation.common.dto.LoginResponse;
import com.reparation.common.dto.SuiviReparationDTO;
import com.reparation.common.json.GsonFactory;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Tous les appels HTTP du client Swing vers le serveur passent par ici (JSON avec Gson).
 * Ajouter une méthode par route du serveur (voir les handlers de reparation-server).
 */
public class ApiClient {

    private static final String BASE_URL =
            System.getenv().getOrDefault("SERVER_URL", "http://localhost:8080");

    private final HttpClient http = HttpClient.newHttpClient();
    private final Gson gson = GsonFactory.gson();

    // ---------- Authentification ----------

    public LoginResponse login(String identifiant, String motDePasse) {
        return post("/api/auth/login", new LoginRequest(identifiant, motDePasse), LoginResponse.class);
    }

    // ---------- Client (sans compte) ----------

    public SuiviReparationDTO consulterSuivi(String codeSuivi) {
        return get("/api/suivi/" + URLEncoder.encode(codeSuivi, StandardCharsets.UTF_8), SuiviReparationDTO.class);
    }

    // TODO : ajouter ici les appels réparateur (reparations, paiements, caisse, prets)
    //        et propriétaire (boutique, reparateurs, caisses, part).

    // ---------- Outils génériques ----------

    public <T> T get(String path, Type type) {
        return send(request(path).GET().build(), type);
    }

    public <T> List<T> getList(String path, Class<T> elementType) {
        return get(path, TypeToken.getParameterized(List.class, elementType).getType());
    }

    public <T> T post(String path, Object body, Type type) {
        return send(request(path)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(body)))
                .build(), type);
    }

    public <T> T put(String path, Object body, Type type) {
        return send(request(path)
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(body == null ? "" : gson.toJson(body)))
                .build(), type);
    }

    private HttpRequest.Builder request(String path) {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(BASE_URL + path));
        if (Session.utilisateurId() != null) {
            b.header("X-Utilisateur-Id", String.valueOf(Session.utilisateurId()));
        }
        return b;
    }

    private <T> T send(HttpRequest req, Type type) {
        try {
            HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (res.statusCode() >= 400) {
                ApiError err = gson.fromJson(res.body(), ApiError.class);
                throw new ApiException(res.statusCode(), err != null ? err.message : "Erreur " + res.statusCode());
            }
            return gson.fromJson(res.body(), type);
        } catch (IOException e) {
            throw new ApiException(0, "Serveur injoignable (" + BASE_URL + ")");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException(0, "Requête interrompue");
        }
    }
}
