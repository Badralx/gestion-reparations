package com.reparation.service;

import com.reparation.common.enums.Etat;
import com.reparation.model.Appareil;
import com.reparation.model.Reparation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Règles d'état de l'activité 14 (sans base de données). Modèle pour vos propres tests. */
class EtatReparationTest {

    private Reparation reparationAvec(Etat... etats) {
        Reparation r = new Reparation("Client", "0600000000", null);
        for (Etat e : etats) {
            Appareil a = new Appareil("Téléphone", "Écran", 100);
            a.setEtat(e);
            r.ajouterAppareil(a);
        }
        return r;
    }

    @Test
    void tousTerminesDonneTermine() {
        assertEquals(Etat.termine, reparationAvec(Etat.termine, Etat.termine).getEtat());
    }

    @Test
    void tousLivresDonneLivre() {
        assertEquals(Etat.livre, reparationAvec(Etat.livre, Etat.livre).getEtat());
    }

    @Test
    void unBloqueDonneBloque() {
        assertEquals(Etat.bloque, reparationAvec(Etat.enCours, Etat.bloque).getEtat());
    }

    @Test
    void coutTotalEstLaSomme() {
        assertEquals(200, reparationAvec(Etat.enCours, Etat.enCours).getCoutTotal());
    }
}
