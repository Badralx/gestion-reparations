package com.reparation.client.ui;

import com.reparation.client.api.ApiClient;
import com.reparation.client.api.ApiException;
import com.reparation.common.dto.AppareilDTO;
import com.reparation.common.dto.SuiviReparationDTO;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;

/**
 * Séquence 08 : le client saisit son code de suivi et voit l'état.
 * EXEMPLE COMPLET d'un écran Swing qui appelle le serveur : à suivre comme modèle.
 */
public class SuiviClientFrame extends JFrame {

    private final ApiClient api = new ApiClient();
    private final JTextField code = new JTextField(15);
    private final JLabel etat = new JLabel("—");
    private final DefaultTableModel appareils =
            new DefaultTableModel(new Object[]{"Appareil", "Cause", "État"}, 0);

    public SuiviClientFrame() {
        super("Suivi de ma réparation");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel haut = new JPanel();
        haut.add(new JLabel("Code de suivi :"));
        haut.add(code);
        JButton chercher = new JButton("Consulter");
        haut.add(chercher);
        haut.add(new JLabel("   État :"));
        haut.add(etat);

        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        p.add(haut, BorderLayout.NORTH);
        p.add(new JScrollPane(new JTable(appareils)), BorderLayout.CENTER);

        chercher.addActionListener(e -> consulter());
        getRootPane().setDefaultButton(chercher);

        setContentPane(p);
        setSize(560, 320);
        setLocationRelativeTo(null);
    }

    private void consulter() {
        appareils.setRowCount(0);
        try {
            SuiviReparationDTO s = api.consulterSuivi(code.getText().trim());
            etat.setText(String.valueOf(s.etat));
            for (AppareilDTO a : s.appareils) {
                appareils.addRow(new Object[]{a.typeAppareil, a.causeReparation, a.etat});
            }
        } catch (ApiException ex) {
            etat.setText("—");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Suivi", JOptionPane.WARNING_MESSAGE);
        }
    }
}
