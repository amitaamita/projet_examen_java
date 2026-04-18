package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FormationView extends JFrame {

    public JTextField txtNom, txtDuree, txtPrix;
    public JButton btnAjouter, btnModifier, btnSupprimer;
    public JTable table;
    public DefaultTableModel model;

    public FormationView() {
        setTitle("Gestion des Formations");
        setSize(850, 450); // Ajustement de la taille
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

       
        JPanel top = new JPanel();
        top.setBackground(new Color(44, 62, 80)); 
        top.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 25));

        Font labelFont = new Font("Arial", Font.BOLD, 13);
        Color textWhite = Color.WHITE;

        JLabel lblNom = new JLabel("Nom:");
        lblNom.setForeground(textWhite);
        lblNom.setFont(labelFont);

        JLabel lblDuree = new JLabel("Durée:");
        lblDuree.setForeground(textWhite);
        lblDuree.setFont(labelFont);

        JLabel lblPrix = new JLabel("Prix:");
        lblPrix.setForeground(textWhite);
        lblPrix.setFont(labelFont);

        txtNom = new JTextField(12);
        txtDuree = new JTextField(8);
        txtPrix = new JTextField(8);

       
        btnAjouter = createStyledButton("Ajouter", new Color(52, 152, 219));   
        btnModifier = createStyledButton("Modifier", new Color(46, 204, 113)); 
        btnSupprimer = createStyledButton("Supprimer", new Color(231, 76, 60)); 

        top.add(lblNom);
        top.add(txtNom);
        top.add(lblDuree);
        top.add(txtDuree);
        top.add(lblPrix);
        top.add(txtPrix);
        top.add(btnAjouter);
        top.add(btnModifier);
        top.add(btnSupprimer);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nom");
        model.addColumn("Durée");
        model.addColumn("Prix");

        table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(52, 152, 219, 100)); 
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15));
        return btn;
    }
}