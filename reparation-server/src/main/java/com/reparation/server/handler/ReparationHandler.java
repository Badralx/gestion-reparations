package com.reparation.server.handler;

import com.reparation.common.dto.CreerReparationRequest;
import com.reparation.common.enums.Etat;
import com.reparation.service.ReparationService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;

/**
 * Espace réparateur (en-tête X-Utilisateur-Id = id du réparateur) :
 * GET  /api/reparations                                  ses réparations
 * POST /api/reparations                                  créer une réparation
 * PUT  /api/reparations/appareils/{appareilId}/etat/{etat}  changer l'état d'un appareil
 */
public class ReparationHandler extends JsonHandler {

    private final ReparationService service = new ReparationService();

    @Override
    protected Object handleRequest(HttpExchange ex) throws IOException {
        Long reparateurId = utilisateurId(ex);
        String[] s = segments(ex);
        String m = method(ex);

        if (m.equals("GET") && s.length == 0) {
            return service.listerReparationsDuReparateur(reparateurId);
        }
        if (m.equals("POST") && s.length == 0) {
            CreerReparationRequest r = body(ex, CreerReparationRequest.class);
            return service.creerReparation(reparateurId, r.nomClient, r.telephoneClient,
                    r.appareils, r.avance, r.resteAPayer);
        }
        if (m.equals("PUT") && s.length == 4 && s[0].equals("appareils") && s[2].equals("etat")) {
            return service.changerEtatAppareil(reparateurId, Long.valueOf(s[1]), Etat.valueOf(s[3]));
        }
        throw routeInconnue(ex);
    }
}
