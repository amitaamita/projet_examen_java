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
        
        // Listener pour le bouton Inscrire
        this.view.btnInscrire.addActionListener(e -> {
            try {
                int idEtudiant = Integer.parseInt(view.txtIdEtudiant.getText());
                int idFormation = view.comboFormation.getSelectedIndex() + 1; 
                String date = view.txtDate.getText();
                String montant = view.txtMontant.getText(); 

                Inscription ins = new Inscription(idEtudiant, idFormation, date, montant);
                
                if (envoyerRequete("ADD_INSCRIPTION", ins)) {
                    JOptionPane.showMessageDialog(view, "Inscription réussie !");
                    actualiserTableau(); 
                    viderChamps();
                } else {
                    JOptionPane.showMessageDialog(view, "Le serveur a refusé l'inscription.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "Veuillez vérifier les ID et le montant.");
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

    // --- MÉTHODE CORRIGÉE POUR LE DÉCALAGE ---
    public void actualiserTableau() {
        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject(new Request("GET_ALL_INSCRIPTIONS", null));
            out.flush();

            List<Inscription> liste = (List<Inscription>) in.readObject();

            view.model.setRowCount(0); // On vide le tableau
            
            for (Inscription i : liste) {
                // 1. FUSION : On combine le nom et le prénom ici
                // .toUpperCase() met le nom en majuscules (ex: DIOP anta)
                String nomComplet = i.getNom().toUpperCase() + " " + i.getPrenom();

                // 2. ALIGNEMENT : On ajoute les colonnes dans le bon ordre
                view.model.addRow(new Object[]{
                    i.getIdInsc(),      // Col 1: ID Insc.
                    i.getEtudiantId(),  // Col 2: ID Etu.
                    nomComplet,         // Col 3: Nom Étudiant (Fusionné !)
                    i.getFormation(),   // Col 4: Formation (Prendra sa place correcte)
                    i.getDate(),        // Col 5: Date
                    i.getMontant()      // Col 6: Montant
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