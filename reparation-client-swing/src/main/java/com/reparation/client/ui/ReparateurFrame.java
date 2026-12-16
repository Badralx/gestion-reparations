package com.reparation.client.ui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;

/**
 * Espace réparateur (cas d'utilisation du réparateur).
 * Chaque onglet = un cas d'utilisation. Remplacer aFaire(...) par un vrai JPanel
 * (voir SuiviClientFrame comme modèle).
 */
public class ReparateurFrame extends JFrame {

    public ReparateurFrame() {
        super("Espace réparateur");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane onglets = new JTabbedPane();
        onglets.addTab("Mes réparations", aFaire("Suivre ses réparations + changer l'état d'un appareil (activité 14)"));
        onglets.addTab("Nouvelle réparation", aFaire("Créer une réparation (séquence 07)"));
        onglets.addTab("Paiement", aFaire("Enregistrer un paiement (séquence 09)"));
        onglets.addTab("Ma caisse", aFaire("Consulter sa caisse (activité 04)"));
        onglets.addTab("Prêts", aFaire("Accorder un prêt / enregistrer un remboursement / consulter ses prêts (séquence 10)"));

        setContentPane(onglets);
        setSize(900, 560);
        setLocationRelativeTo(null);
    }

    private static JPanel aFaire(String casUtilisation) {
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JLabel("TODO : " + casUtilisation, JLabel.CENTER), BorderLayout.CENTER);
        return p;
    }
}
