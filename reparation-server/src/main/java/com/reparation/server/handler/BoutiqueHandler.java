package com.reparation.server.handler;

import com.reparation.common.dto.CreerBoutiqueRequest;
import com.reparation.common.dto.CreerReparateurRequest;
import com.reparation.service.BoutiqueService;
import com.reparation.service.CaisseService;
import com.reparation.service.PretService;
import com.reparation.service.ReparationService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.util.Map;

/**
 * Espace propriétaire (en-tête X-Utilisateur-Id = id du propriétaire) :
 * POST /api/boutique                         créer la boutique
 * POST /api/boutique/reparateurs             créer un compte réparateur
 * GET  /api/boutique/reparations             réparations de la boutique
 * GET  /api/boutique/prets                   prêts de tous les réparateurs
 * GET  /api/boutique/caisses/{reparateurId}  caisse d'un réparateur
 * GET  /api/boutique/part                    montant de sa part
 */
public class BoutiqueHandler extends JsonHandler {

    private final BoutiqueService boutiqueService = new BoutiqueService();
    private final ReparationService reparationService = new ReparationService();
    private final PretService pretService = new PretService();
    private final CaisseService caisseService = new CaisseService();

    @Override
    protected Object handleRequest(HttpExchange ex) throws IOException {
        Long proprietaireId = utilisateurId(ex);
        String[] s = segments(ex);
        String m = method(ex);

        if (m.equals("POST") && s.length == 0) {
            CreerBoutiqueRequest req = body(ex, CreerBoutiqueRequest.class);
            boutiqueService.creerBoutique(proprietaireId, req.numeroPatente);
            return Map.of("ok", true);
        }
        if (m.equals("POST") && s.length == 1 && s[0].equals("reparateurs")) {
            CreerReparateurRequest req = body(ex, CreerReparateurRequest.class);
            Long id = boutiqueService.creerReparateur(proprietaireId, req.identifiant,
                    req.motDePasseInitial, req.pourcentage).getId();
            return Map.of("reparateurId", id);
        }
        if (m.equals("GET") && s.length == 1 && s[0].equals("reparations")) {
            return reparationService.listerReparationsDeLaBoutique(proprietaireId);
        }
        if (m.equals("GET") && s.length == 1 && s[0].equals("prets")) {
            return pretService.consulterPretsDeLaBoutique(proprietaireId);
        }
        if (m.equals("GET") && s.length == 2 && s[0].equals("caisses")) {
            return caisseService.consulterCaisseReparateur(proprietaireId, Long.valueOf(s[1]));
        }
        if (m.equals("GET") && s.length == 1 && s[0].equals("part")) {
            return Map.of("part", caisseService.calculerPartProprietaire(proprietaireId));
        }
        throw routeInconnue(ex);
    }
}
