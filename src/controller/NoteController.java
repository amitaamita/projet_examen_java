package controller;

import java.io.*;
import java.net.*;
import java.util.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import model.Note;
import model.Request;
import view.NoteView;

public class NoteController {
    private String host = "localhost";
    private int port = 1234;
    private NoteView view;

    public NoteController(NoteView view) {
        this.view = view;
        
        // --- ACTION AJOUTER ---
        this.view.btnAjouter.addActionListener(e -> {
            executerAction("ADD_NOTE");
        });

        // --- ACTION MODIFIER ---
        this.view.btnModifier.addActionListener(e -> {
            executerAction("UPDATE_NOTE");
        });

        // --- ACTION SUPPRIMER ---
        this.view.btnSupprimer.addActionListener(e -> {
            supprimerSelection();
        });

     
       this.view.table.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        int row = view.table.getSelectedRow();
        if (row != -1) {
            try {
               
                Object nom = view.model.getValueAt(row, 1);
                Object prenom = view.model.getValueAt(row, 2);
                Object matiere = view.model.getValueAt(row, 3);
                Object note = view.model.getValueAt(row, 4);
                Object classe = view.model.getValueAt(row, 5);

                view.txtNom.setText(nom != null ? nom.toString() : "");
                view.txtPrenom.setText(prenom != null ? prenom.toString() : "");
                view.txtMatiere.setText(matiere != null ? matiere.toString() : "");
                view.txtNote.setText(note != null ? note.toString() : "");
                
                if (classe != null) {
                    view.comboClasse.setSelectedItem(classe.toString());
                }
            } catch (Exception ex) {
                System.err.println("Erreur lors de la sélection de la ligne : " + ex.getMessage());
            }
        }
    }
});

        // Chargement initial des données
        actualiserTableau();
    }

    private void executerAction(String typeAction) {
        try {
            Note n = new Note();
            n.setNomEtudiant(view.txtNom.getText());
            n.setPrenomEtudiant(view.txtPrenom.getText());
            n.setMatiere(view.txtMatiere.getText());
            n.setValeur(Double.parseDouble(view.txtNote.getText()));
            n.setClasse(view.comboClasse.getSelectedItem().toString());
if (typeAction.equals("UPDATE_NOTE")) {
    int row = view.table.getSelectedRow();
    if (row != -1) {
       
        int idRecupere = (int) view.model.getValueAt(row, 0);
        n.setIdNote(idRecupere); 
        System.out.println("DEBUG Client: Envoi de l'ID -> " + idRecupere);
    }
}
            if (envoyerRequete(typeAction, n)) {
                JOptionPane.showMessageDialog(view, "Opération réussie !");
                actualiserTableau();
                viderChamps();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "La note doit être un nombre valide.");
        }
    }

    private void supprimerSelection() {
        int row = view.table.getSelectedRow();
        if (row != -1) {
            int idNote = (int) view.model.getValueAt(row, 0);
            
            // --- C'EST ICI QU'IL FAUT LE METTRE ---
            System.out.println("DEBUG Client: Tentative de suppression ID -> " + idNote);
            
            int confirm = JOptionPane.showConfirmDialog(view, "Supprimer ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (envoyerRequete("DELETE_NOTE", idNote)) {
                    actualiserTableau();
                    viderChamps();
                }
            }
        } else {
            JOptionPane.showMessageDialog(view, "Sélectionnez une note.");
        }
    }
    

 private boolean envoyerRequete(String action, Object data) {
    try (Socket socket = new Socket(host, port);
         ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
         ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
        
        out.writeObject(new Request(action, data));
        out.flush();
        
        Object response = in.readObject();
        System.out.println("DEBUG: Reçu du serveur -> " + response);

        if (response instanceof Boolean) {
            return (Boolean) response;
        } else {
            System.err.println("ERREUR: Le serveur a renvoyé un " + response.getClass().getSimpleName() + " au lieu d'un Boolean");
            return false;
        }
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

    public void actualiserTableau() {
        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
            
            out.writeObject(new Request("GET_ALL_NOTES", null));
            List<Note> notes = (List<Note>) in.readObject();
            
            view.model.setRowCount(0);
            for (Note n : notes) {
                view.model.addRow(new Object[]{
                    n.getIdNote(), n.getNomEtudiant(), n.getPrenomEtudiant(),
                    n.getMatiere(), n.getValeur(), n.getClasse()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void viderChamps() {
        view.txtNom.setText("");
        view.txtPrenom.setText("");
        view.txtMatiere.setText("");
        view.txtNote.setText("");
    }
}