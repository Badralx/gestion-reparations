package com.reparation.server.handler;

import com.reparation.common.dto.OperationJustifieeRequest;
import com.reparation.service.CaisseService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.util.Map;

/**
 * Caisse du réparateur connecté :
 * GET  /api/caisse              ses opérations
 * GET  /api/caisse/solde        son solde
 * POST /api/caisse/operations   autre opération justifiée
 */
public class CaisseHandler extends JsonHandler {

    private final CaisseService service = new CaisseService();

    @Override
    protected Object handleRequest(HttpExchange ex) throws IOException {
        Long reparateurId = utilisateurId(ex);
        String[] s = segments(ex);
        String m = method(ex);

        if (m.equals("GET") && s.length == 0) {
            return service.consulterSaCaisse(reparateurId);
        }
        if (m.equals("GET") && s.length == 1 && s[0].equals("solde")) {
            return Map.of("solde", service.solde(reparateurId));
        }
        if (m.equals("POST") && s.length == 1 && s[0].equals("operations")) {
            OperationJustifieeRequest r = body(ex, OperationJustifieeRequest.class);
            return service.enregistrerOperationJustifiee(reparateurId, r.sens, r.montant, r.justification);
        }
        throw routeInconnue(ex);
    }
}
