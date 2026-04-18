package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import dao.ClasseDAO;
import dao.DBConnection;
import model.Classe;

public class EtudiantView extends JFrame {

    public JTextField txtNom, txtPrenom;
    public JComboBox<String> comboClasse;
    public JButton btnAjouter, btnModifier, btnSupprimer;
    public JTable table;
    public DefaultTableModel model;
    public List<Classe> classesList;

    public EtudiantView() {
        setTitle("Gestion des Étudiants");
        setSize(900, 500); 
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

        JLabel lblPrenom = new JLabel("Prénom:");
        lblPrenom.setForeground(textWhite);
        lblPrenom.setFont(labelFont);

        JLabel lblClasse = new JLabel("Classe:");
        lblClasse.setForeground(textWhite);
        lblClasse.setFont(labelFont);

        
        txtNom = new JTextField(12);
        txtPrenom = new JTextField(12);
        comboClasse = new JComboBox<>();
        comboClasse.setPreferredSize(new Dimension(150, 25));

    
        btnAjouter = createStyledButton("Ajouter", new Color(52, 152, 219));  
        btnModifier = createStyledButton("Modifier", new Color(46, 204, 113)); 
        btnSupprimer = createStyledButton("Supprimer", new Color(231, 76, 60)); 

    
        top.add(lblNom);
        top.add(txtNom);
        top.add(lblPrenom);
        top.add(txtPrenom);
        top.add(lblClasse);
        top.add(comboClasse);
        top.add(btnAjouter);
        top.add(btnModifier);
        top.add(btnSupprimer);

        
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nom");
        model.addColumn("Prénom");
        model.addColumn("Classe");

        table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(52, 152, 219, 100)); 
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        
        ClasseDAO classeDAO = new ClasseDAO(DBConnection.getConnection());
        classesList = classeDAO.findAll(); 
        for (Classe c : classesList) {
            comboClasse.addItem(c.getNom());
        }
    }

   
    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 15, 7, 15)); // Padding
        return btn;
    }
    
}