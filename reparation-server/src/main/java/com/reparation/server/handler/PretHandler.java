package com.reparation.server.handler;

import com.reparation.common.dto.PretRequest;
import com.reparation.common.dto.RemboursementRequest;
import com.reparation.service.PretService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;

/**
 * Prêts du réparateur connecté (séquence 10) :
 * GET  /api/prets                  ses prêts (accordés et reçus)
 * POST /api/prets                  {emprunteurId, montant}
 * POST /api/prets/remboursements   {pretId, montant}
 */
public class PretHandler extends JsonHandler {

    private final PretService service = new PretService();

    @Override
    protected Object handleRequest(HttpExchange ex) throws IOException {
        Long reparateurId = utilisateurId(ex);
        String[] s = segments(ex);
        String m = method(ex);

        if (m.equals("GET") && s.length == 0) {
            return service.consulterSesPrets(reparateurId);
        }
        if (m.equals("POST") && s.length == 0) {
            PretRequest r = body(ex, PretRequest.class);
            return service.accorderPret(reparateurId, r.emprunteurId, r.montant);
        }
        if (m.equals("POST") && s.length == 1 && s[0].equals("remboursements")) {
            RemboursementRequest r = body(ex, RemboursementRequest.class);
            return service.enregistrerRemboursement(reparateurId, r.pretId, r.montant);
        }
        throw routeInconnue(ex);
    }
}
