package com.reparation.client.ui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;

/**
 * Espace propriétaire (cas d'utilisation du propriétaire).
 * Chaque onglet = un cas d'utilisation. Remplacer aFaire(...) par un vrai JPanel
 * (voir SuiviClientFrame comme modèle).
 */
public class ProprietaireFrame extends JFrame {

    public ProprietaireFrame() {
        super("Espace propriétaire");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane onglets = new JTabbedPane();
        onglets.addTab("Boutique", aFaire("Créer une boutique"));
        onglets.addTab("Réparateurs", aFaire("Créer un compte réparateur (avec pourcentage)"));
        onglets.addTab("Réparations", aFaire("Consulter les réparations de la boutique"));
        onglets.addTab("Caisses", aFaire("Consulter les caisses des réparateurs"));
        onglets.addTab("Prêts", aFaire("Consulter les prêts de tous les réparateurs"));
        onglets.addTab("Ma part", aFaire("Consulter les montants de sa part"));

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
