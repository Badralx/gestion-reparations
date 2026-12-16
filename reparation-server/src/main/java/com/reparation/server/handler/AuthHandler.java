package com.reparation.server.handler;

import com.reparation.common.dto.LoginRequest;
import com.reparation.common.dto.NouveauMotDePasseRequest;
import com.reparation.service.AuthService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.util.Map;

/**
 * POST /api/auth/login          {identifiant, motDePasse}
 * POST /api/auth/mot-de-passe   {utilisateurId, nouveauMotDePasse}
 */
public class AuthHandler extends JsonHandler {

    private final AuthService service = new AuthService();

    @Override
    protected Object handleRequest(HttpExchange ex) throws IOException {
        String[] s = segments(ex);
        if (method(ex).equals("POST") && s.length == 1 && s[0].equals("login")) {
            LoginRequest req = body(ex, LoginRequest.class);
            return service.seConnecter(req.identifiant, req.motDePasse);
        }
        if (method(ex).equals("POST") && s.length == 1 && s[0].equals("mot-de-passe")) {
            NouveauMotDePasseRequest req = body(ex, NouveauMotDePasseRequest.class);
            service.definirMotDePasse(req.utilisateurId, req.nouveauMotDePasse);
            return Map.of("ok", true);
        }
        throw routeInconnue(ex);
    }
}
