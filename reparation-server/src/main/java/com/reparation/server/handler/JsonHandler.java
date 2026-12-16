package com.reparation.server.handler;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.reparation.common.dto.ApiError;
import com.reparation.common.json.GsonFactory;
import com.reparation.service.BusinessException;
import com.reparation.service.NotFoundException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * Base de tous les handlers : lecture/écriture JSON avec Gson et conversion
 * des exceptions en codes HTTP. Chaque handler implémente seulement handleRequest().
 */
public abstract class JsonHandler implements HttpHandler {

    /** Utilisateur connecté transmis par le client Swing. TODO : remplacer par un vrai jeton de session. */
    protected static final String HEADER_UTILISATEUR = "X-Utilisateur-Id";

    protected final Gson gson = GsonFactory.gson();

    protected abstract Object handleRequest(HttpExchange ex) throws IOException;

    @Override
    public final void handle(HttpExchange ex) throws IOException {
        try {
            Object result = handleRequest(ex);
            send(ex, 200, result);
        } catch (NotFoundException e) {
            send(ex, 404, new ApiError(404, e.getMessage()));
        } catch (BusinessException | IllegalArgumentException | JsonParseException e) {
            send(ex, 400, new ApiError(400, e.getMessage()));
        } catch (UnsupportedOperationException e) {
            send(ex, 501, new ApiError(501, "Pas encore implémenté : " + e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            send(ex, 500, new ApiError(500, "Erreur serveur"));
        }
    }

    protected <T> T body(HttpExchange ex, Class<T> type) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(ex.getRequestBody(), StandardCharsets.UTF_8)) {
            T value = gson.fromJson(reader, type);
            if (value == null) {
                throw new IllegalArgumentException("Corps JSON manquant");
            }
            return value;
        }
    }

    protected Long utilisateurId(HttpExchange ex) {
        String id = ex.getRequestHeaders().getFirst(HEADER_UTILISATEUR);
        if (id == null) {
            throw new BusinessException("Non connecté (en-tête " + HEADER_UTILISATEUR + " manquant)");
        }
        return Long.valueOf(id);
    }

    /** Partie de l'URL après le contexte, découpée : /api/prets/12/remboursements -> [12, remboursements]. */
    protected String[] segments(HttpExchange ex) {
        String path = ex.getRequestURI().getPath().substring(ex.getHttpContext().getPath().length());
        path = path.replaceAll("^/+|/+$", "");
        return path.isEmpty() ? new String[0] : path.split("/");
    }

    protected String method(HttpExchange ex) {
        return ex.getRequestMethod().toUpperCase();
    }

    protected RuntimeException routeInconnue(HttpExchange ex) {
        return new NotFoundException("Route inconnue : " + ex.getRequestMethod() + " " + ex.getRequestURI());
    }

    private void send(HttpExchange ex, int status, Object body) throws IOException {
        byte[] bytes = gson.toJson(body).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }
}
