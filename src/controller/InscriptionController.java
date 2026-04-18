package controller;

import java.io.*;
import java.net.*;
import java.util.List;
import javax.swing.JOptionPane;
import model.Inscription;
import model.Request;
import view.InscriptionView;

public class InscriptionController {
    private InscriptionView view;
    private String host = "localhost";
    private int port = 1234;

    public InscriptionController(InscriptionView view) {
        this.view = view;
       this.view.btnInscrire.addActionListener(e -> {
    // 1. VERIFICATION DES CHAMPS VIDES
    if (view.txtIdEtudiant.getText().trim().isEmpty() || view.txtMontant.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(view, "Veuillez remplir tous les champs (ID et Montant).");
        return; 
    }

    try {
        int idEtudiant = Integer.parseInt(view.txtIdEtudiant.getText().trim());
        
     
int idFormation = (view.comboFormation.getSelectedIndex() == 0) ? 8 : 7;
       
        String date = view.txtDate.getText().trim();
        String montant = view.txtMontant.getText().trim(); 

        Inscription ins = new Inscription(idEtudiant, idFormation, date, montant);
        
        if (envoyerRequete("ADD_INSCRIPTION", ins)) {
            JOptionPane.showMessageDialog(view, "Inscription réussie !");
            actualiserTableau(); 
            viderChamps();
        } else {
       
            JOptionPane.showMessageDialog(view, "Erreur : L'ID Etudiant (" + idEtudiant + ") n'existe pas ou l'ID Formation (" + idFormation + ") est invalide.");
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(view, "L'ID et le Montant doivent être des nombres.");
    }
});

        // Listener pour le bouton Supprimer
        this.view.btnSupprimer.addActionListener(e -> {
            int row = view.table.getSelectedRow();
            if (row != -1) {
                int idInsc = (int) view.model.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(view, "Supprimer l'inscription n°" + idInsc + " ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    if (envoyerRequete("DELETE_INSCRIPTION", idInsc)) {
                        actualiserTableau();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(view, "Sélectionnez une ligne à supprimer.");
            }
        });

        actualiserTableau();
    }

    private boolean envoyerRequete(String action, Object data) {
        try (Socket socket = new Socket(host, port)) {
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.flush(); 
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject(new Request(action, data));
            out.flush();

            Object response = in.readObject();
            return (response instanceof Boolean && (Boolean) response);
        } catch (Exception e) {
            e.printStackTrace(); 
            return false;
        }
    }

    
    public void actualiserTableau() {
        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject(new Request("GET_ALL_INSCRIPTIONS", null));
            out.flush();

            List<Inscription> liste = (List<Inscription>) in.readObject();

            view.model.setRowCount(0); 
            
            for (Inscription i : liste) {
               
                String nomComplet = i.getNom().toUpperCase() + " " + i.getPrenom();

              
                view.model.addRow(new Object[]{
                    i.getIdInsc(),      
                    i.getEtudiantId(),  
                    nomComplet,         
                    i.getFormation(),   
                    i.getDate(),        
                    i.getMontant()      
                });
            }
        } catch (Exception e) {
            System.err.println("Erreur chargement tableau : " + e.getMessage());
        }
    }

    private void viderChamps() {
        view.txtIdEtudiant.setText("");
        view.txtDate.setText("2026-6-6");
        view.txtMontant.setText("");
    }
}