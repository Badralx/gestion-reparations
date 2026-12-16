package com.reparation.server.handler;

import com.reparation.service.ReparationService;
import com.sun.net.httpserver.HttpExchange;

/** GET /api/suivi/{codeSuivi} — client sans compte (séquence 08). */
public class SuiviHandler extends JsonHandler {

    private final ReparationService service = new ReparationService();

    @Override
    protected Object handleRequest(HttpExchange ex) {
        String[] s = segments(ex);
        if (method(ex).equals("GET") && s.length == 1) {
            return service.consulterSuivi(s[0]);
        }
        throw routeInconnue(ex);
    }
}
