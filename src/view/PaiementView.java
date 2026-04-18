package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PaiementView extends JFrame {
    // Champs de saisie
    public JTextField txtIdPaiement, txtIdInscription, txtNom, txtPrenom, txtFormation, txtMontant, txtDate;
    public JButton btnPayer, btnSupprimer, btnModifier, btnVider;
    
    // Tableau
    public JTable table;
    public DefaultTableModel model;

    public PaiementView() {
        setTitle("Gestion des Paiements - IPG");
        setSize(1450, 600); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- PANNEAU SUPÉRIEUR (Barre de saisie) ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        topPanel.setBackground(new Color(44, 62, 80));

        // ID Paiement (Grisé car géré par la base de données, mais nécessaire pour MODIFIER)
        JLabel lblIdP = createWhiteLabel("ID Paie:");
        txtIdPaiement = new JTextField(3);
        txtIdPaiement.setEditable(false); 
        txtIdPaiement.setBackground(Color.LIGHT_GRAY);

        // ID Inscription
        JLabel lblId = createWhiteLabel("ID Inscr:");
        txtIdInscription = new JTextField(4);

        // Informations Étudiant
        JLabel lblNom = createWhiteLabel("Nom:");
        txtNom = new JTextField(10);
        JLabel lblPrenom = createWhiteLabel("Prénom:");
        txtPrenom = new JTextField(10);

        // Formation
        JLabel lblForm = createWhiteLabel("Formation:");
        txtFormation = new JTextField(10);

        // Montant
        JLabel lblMontant = createWhiteLabel("Montant (FCFA):");
        txtMontant = new JTextField(8);

        
        JLabel lblDate = createWhiteLabel("Date:");
        String dateAujourdhui = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        txtDate = new JTextField(dateAujourdhui, 8);

       
        btnPayer = createStyledButton("Enregistrer", new Color(52, 152, 219)); // Vert
        btnModifier = createStyledButton("Modifier", new Color(46, 204, 113));  // Jaune
        btnSupprimer = createStyledButton("Supprimer", new Color(231, 76, 60)); // Rouge
        btnVider = createStyledButton("Vider", new Color(149, 165, 166));      // Gris

      
        topPanel.add(lblIdP);
        topPanel.add(txtIdPaiement);
        topPanel.add(lblId);
        topPanel.add(txtIdInscription);
        topPanel.add(lblNom);
        topPanel.add(txtNom);
        topPanel.add(lblPrenom);
        topPanel.add(txtPrenom);
        topPanel.add(lblForm);
        topPanel.add(txtFormation);
        topPanel.add(lblMontant);
        topPanel.add(txtMontant);
        topPanel.add(lblDate);
        topPanel.add(txtDate);
        
        topPanel.add(btnPayer);
        topPanel.add(btnModifier);
        topPanel.add(btnSupprimer);
        topPanel.add(btnVider);

        // --- TABLEAU ---
        String[] columns = {"ID Paiement", "ID Inscr.", "Nom", "Prénom", "Formation", "Montant", "Date"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);

     
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

  
    private JLabel createWhiteLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        return label;
    }

 
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
        return btn;
    }
}