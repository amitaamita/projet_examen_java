package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NoteView extends JFrame {
    public JTextField txtNom, txtPrenom, txtMatiere, txtNote;
    public JComboBox<String> comboClasse;
    public JButton btnAjouter, btnModifier, btnSupprimer;
    public JTable table;
    public DefaultTableModel model;

    public NoteView() {
        setTitle("Gestion des Notes");
        
        setSize(1100, 500); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

      
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(44, 62, 80));
       
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 20));

        JLabel lblNom = new JLabel("Nom:"); lblNom.setForeground(Color.WHITE);
        txtNom = new JTextField(5); 
        
        JLabel lblPrenom = new JLabel("Prénom:"); lblPrenom.setForeground(Color.WHITE);
        txtPrenom = new JTextField(5); 

        JLabel lblMatiere = new JLabel("Matière:"); lblMatiere.setForeground(Color.WHITE);
        txtMatiere = new JTextField(5); 

        JLabel lblNote = new JLabel("Note:"); lblNote.setForeground(Color.WHITE);
        txtNote = new JTextField(3); 

        JLabel lblClasse = new JLabel("Classe:"); lblClasse.setForeground(Color.WHITE);
        comboClasse = new JComboBox<>(new String[]{"ing", "L3", "L2", "L1"});

        btnAjouter = createStyledButton("Ajouter", new Color(52, 152, 219));
        btnModifier = createStyledButton("Modifier", new Color(46, 204, 113));
        
        btnSupprimer = createStyledButton("Supprimer", new Color(231, 76, 60));

        topPanel.add(lblNom); topPanel.add(txtNom);
        topPanel.add(lblPrenom); topPanel.add(txtPrenom);
        topPanel.add(lblMatiere); topPanel.add(txtMatiere);
        topPanel.add(lblNote); topPanel.add(txtNote);
        topPanel.add(lblClasse); topPanel.add(comboClasse);
        topPanel.add(btnAjouter); 
        topPanel.add(btnModifier); 
        topPanel.add(btnSupprimer);

        
        String[] columns = {"ID", "Nom", "Prénom", "Matière", "Note", "Classe"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }
}