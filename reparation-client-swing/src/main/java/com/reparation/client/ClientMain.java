package com.reparation.client;

import com.reparation.client.ui.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Application Swing (propriétaire, réparateur, et suivi client).
 * Lancer : mvn -pl reparation-client-swing exec:java  (le serveur doit tourner)
 * Dans Docker, la fenêtre s'affiche sur http://localhost:6080
 */
public class ClientMain {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {
                // look and feel par défaut
            }
            new LoginFrame().setVisible(true);
        });
    }
}
