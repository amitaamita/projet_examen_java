package view;

import controller.ClasseController;
import controller.EtudiantController;
import controller.FormationController;
import controller.InscriptionController; 
import controller.PaiementController;
import controller.NoteController;


import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MenuView extends JFrame {
   public MenuView() {
      this.setTitle("IPG - Menu Principal");
      this.setSize(500, 600); 
      this.setDefaultCloseOperation(3);
      this.setLocationRelativeTo((Component)null);
      
      JPanel panel = new JPanel();
      panel.setBackground(new Color(44, 62, 80));
      // Passage à 8 lignes pour le titre + 7 boutons
      panel.setLayout(new GridLayout(8, 1, 15, 15));
      
      JLabel title = new JLabel("MENU PRINCIPAL", 0);
      title.setForeground(Color.WHITE);
      title.setFont(new Font("Arial", 1, 20));
      
      JButton btnClasse = this.createButton("Gestion Classes");
      JButton btnEtudiant = this.createButton("Gestion Étudiants");
      JButton btnFormation = this.createButton("Gestion Formations");
      JButton btnInscription = this.createButton("Gestion Inscriptions"); 
      JButton btnPaiement = this.createButton("Gestion Paiements");       
      JButton btnNote = this.createButton("Saisie des Notes");             
      JButton btnLogout = this.createButton("Déconnexion");
      
      panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
      panel.add(title);
      panel.add(btnClasse);
      panel.add(btnEtudiant);
      panel.add(btnFormation);
      panel.add(btnInscription); 
      panel.add(btnPaiement);    
      panel.add(btnNote);         
      panel.add(btnLogout);
      
      this.add(panel);
      this.setVisible(true);
      
   
      btnClasse.addActionListener((e) -> {
         ClasseView v = new ClasseView();
         new ClasseController(v);
         v.setVisible(true);
      });
      btnEtudiant.addActionListener((e) -> {
         EtudiantView v = new EtudiantView();
         new EtudiantController(v);
         v.setVisible(true);
      });
      btnFormation.addActionListener((e) -> {
         FormationView v = new FormationView();
         new FormationController(v);
         v.setVisible(true);
      });
      
      // Nouveaux Listeners
      btnInscription.addActionListener((e) -> {
          InscriptionView v = new InscriptionView();
          new InscriptionController(v);
          v.setVisible(true);
      });

      btnPaiement.addActionListener((e) -> {
          PaiementView v = new PaiementView(); 
          new PaiementController(v);
          v.setVisible(true);
      });

      btnNote.addActionListener((e) -> {
          NoteView v = new NoteView();
          new NoteController(v);
          v.setVisible(true);
      });
      
      btnLogout.addActionListener((e) -> {
         this.dispose();
         (new LoginView()).setVisible(true);
      });
   }

   private JButton createButton(String text) {
      JButton btn = new JButton(text);
      btn.setBackground(new Color(52, 152, 219));
      btn.setForeground(Color.WHITE);
      btn.setFont(new Font("Arial", 1, 14));
      btn.setFocusPainted(false);
      return btn;
   }
}