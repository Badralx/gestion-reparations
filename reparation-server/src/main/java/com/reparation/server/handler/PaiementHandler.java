package com.reparation.server.handler;

import com.reparation.common.dto.PaiementRequest;
import com.reparation.service.PaiementService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;

/** POST /api/paiements  {reparationId, nature, montant}  (séquence 09). */
public class PaiementHandler extends JsonHandler {

    private final PaiementService service = new PaiementService();

    @Override
    protected Object handleRequest(HttpExchange ex) throws IOException {
        if (method(ex).equals("POST") && segments(ex).length == 0) {
            PaiementRequest r = body(ex, PaiementRequest.class);
            return service.enregistrerPaiement(utilisateurId(ex), r.reparationId, r.nature, r.montant);
        }
        throw routeInconnue(ex);
    }
}
