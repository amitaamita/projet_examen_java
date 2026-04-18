package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InscriptionView extends JFrame {
    public JTextField txtIdEtudiant, txtDate, txtMontant;
    public JComboBox<String> comboFormation;
    public JButton btnInscrire, btnModifier, btnSupprimer;
    public JTable table;
    public DefaultTableModel model;

    public InscriptionView() {
        setTitle("Gestion des Inscriptions - IPG");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 20));
        topPanel.setBackground(new Color(44, 62, 80));

        txtIdEtudiant = new JTextField(5);
        comboFormation = new JComboBox<>(new String[]{"Java", "Réseau", "Comptabilité"});
        txtDate = new JTextField(10);
        txtMontant = new JTextField(8);

        btnInscrire = createStyledButton("Inscrire", new Color(52, 152, 219));
        btnModifier = createStyledButton("Modifier", new Color(46, 204, 113));
        btnSupprimer = createStyledButton("Supprimer", new Color(231, 76, 60));

        ajouterComposant(topPanel, "ID Étudiant:", txtIdEtudiant);
        ajouterComposant(topPanel, "Formation:", comboFormation);
        ajouterComposant(topPanel, "Date:", txtDate);
        ajouterComposant(topPanel, "Montant:", txtMontant);
        
        topPanel.add(btnInscrire);
        topPanel.add(btnModifier);
        topPanel.add(btnSupprimer);

        // Définition des 6 colonnes
        String[] columns = {"ID Insc.", "ID Etu.", "Nom Étudiant", "Formation", "Date", "Montant"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void ajouterComposant(JPanel panel, String label, JComponent comp) {
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE);
        panel.add(lbl);
        panel.add(comp);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        return btn;
    }

    public void mettreAJourTableau(java.util.List<model.Inscription> listeInscriptions) {
        // 1. On vide le tableau
        model.setRowCount(0);

        // 2. On parcourt la liste
        for (model.Inscription ins : listeInscriptions) {
            
            // FUSION : On combine le nom et le prénom pour la colonne 3
            String nomComplet = ins.getNom().toUpperCase() + " " + ins.getPrenom();

            // 3. On ajoute la ligne avec exactement 6 éléments
            model.addRow(new Object[]{
                ins.getId(),           // Col 1 : ID Insc.
                ins.getEtudiantId(),   // Col 2 : ID Etu.
                nomComplet,            // Col 3 : Nom Étudiant (Fusionné !)
                ins.getNomFormation(), // Col 4 : Formation (C'est ici qu'on remplit "Java", etc.)
                ins.getDate(),         // Col 5 : Date
                ins.getMontant()       // Col 6 : Montant
            });
        }
    }
}