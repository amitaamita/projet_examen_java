package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClasseView extends JFrame {

    public JTextField txtNom;
    public JButton btnAjouter, btnModifier, btnSupprimer;
    public JTable table;
    public DefaultTableModel model;

    public ClasseView() {
        setTitle("Gestion des Classes");
        setSize(700, 450); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());

        JPanel top = new JPanel();
        top.setBackground(new Color(44, 62, 80)); 
        top.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 25)); 

        JLabel lblNom = new JLabel("Nom Classe:");
        lblNom.setForeground(Color.WHITE);
        lblNom.setFont(new Font("Arial", Font.BOLD, 13));

        txtNom = new JTextField(15);

        btnAjouter = createBtn("Ajouter", new Color(52, 152, 219));   
        btnModifier = createBtn("Modifier", new Color(46, 204, 113)); 
        btnSupprimer = createBtn("Supprimer", new Color(231, 76, 60)); 

        top.add(lblNom);
        top.add(txtNom);
        top.add(btnAjouter);
        top.add(btnModifier);
        top.add(btnSupprimer);

        // --- TABLEAU ---
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nom");

        table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(52, 152, 219, 100));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JScrollPane scroll = new JScrollPane(table);

        // Assemblage
        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        add(panel);
    }

    private JButton createBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15)); 
        return btn;
    }
}