package com.reparation.client.ui;

import com.reparation.client.api.ApiClient;
import com.reparation.client.api.ApiException;
import com.reparation.client.api.Session;
import com.reparation.common.dto.LoginResponse;
import com.reparation.common.enums.Role;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.GridLayout;

/** Écran de connexion (séquence 06) + accès au suivi client sans compte (séquence 08). */
public class LoginFrame extends JFrame {

    private final ApiClient api = new ApiClient();
    private final JTextField identifiant = new JTextField(15);
    private final JPasswordField motDePasse = new JPasswordField(15);

    public LoginFrame() {
        super("Gestion des réparations — Connexion");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        p.add(new JLabel("Identifiant"));
        p.add(identifiant);
        p.add(new JLabel("Mot de passe"));
        p.add(motDePasse);

        JButton connexion = new JButton("Se connecter");
        JButton suivi = new JButton("Je suis client : suivre ma réparation");
        p.add(connexion);
        p.add(suivi);

        connexion.addActionListener(e -> seConnecter());
        suivi.addActionListener(e -> new SuiviClientFrame().setVisible(true));
        getRootPane().setDefaultButton(connexion);

        setContentPane(p);
        pack();
        setLocationRelativeTo(null);
    }

    private void seConnecter() {
        try {
            LoginResponse r = api.login(identifiant.getText(), new String(motDePasse.getPassword()));
            Session.ouvrir(r);
            if (r.role == Role.REPARATEUR && r.premiereConnexion) {
                // TODO : ouvrir une boîte de dialogue « nouveau mot de passe » (séquence 06, opt [première connexion])
                JOptionPane.showMessageDialog(this, "Première connexion : vous devez définir un nouveau mot de passe.");
            }
            JFrame suivant = r.role == Role.PROPRIETAIRE ? new ProprietaireFrame() : new ReparateurFrame();
            suivant.setVisible(true);
            dispose();
        } catch (ApiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Connexion refusée", JOptionPane.ERROR_MESSAGE);
        }
    }
}
