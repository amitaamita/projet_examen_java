package controller;

import dao.DBConnection; // Import nécessaire
import dao.PaiementDAO;
import model.Paiement;
import view.PaiementView;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class PaiementController {
    private PaiementView view;
    private PaiementDAO dao;

    public PaiementController(PaiementView view) {
        this.view = view;
        
       
        this.dao = new PaiementDAO(DBConnection.getConnection());

        // 1. Charger les données dès l'ouverture
        actualiserTableau();

        // 2. Action du bouton Enregistrer
        this.view.btnPayer.addActionListener(e -> enregistrerPaiement());

        // 3. Action du bouton Modifier
        this.view.btnModifier.addActionListener(e -> modifierPaiement());

        // Action du bouton Supprimer
        this.view.btnSupprimer.addActionListener(e -> supprimerPaiement());

        // 4. Action du bouton Vider
        this.view.btnVider.addActionListener(e -> viderChamps());

        // 5. Action quand on clique sur une ligne du tableau
        this.view.table.getSelectionModel().addListSelectionListener(e -> selectionnerLigne());
    }

    // --- MÉTHODE POUR AFFICHER LES DONNÉES DANS LE TABLEAU ---
    private void actualiserTableau() {
        DefaultTableModel model = (DefaultTableModel) view.table.getModel();
        model.setRowCount(0); 

        List<Paiement> liste = dao.findAll();
        for (Paiement p : liste) {
            Object[] row = {
                p.getId(), 
                p.getIdInscription(), 
                p.getNom(), 
                p.getPrenom(), 
                p.getFormation(), 
                p.getMontant(), 
                p.getDatePaiement()
            };
            model.addRow(row);
        }
    }

    private void enregistrerPaiement() {
        try {
            Paiement p = new Paiement();
            p.setIdInscription(Integer.parseInt(view.txtIdInscription.getText()));
            p.setNom(view.txtNom.getText()); 
            p.setPrenom(view.txtPrenom.getText()); 
            p.setFormation(view.txtFormation.getText()); 
            p.setMontant(Double.parseDouble(view.txtMontant.getText()));

            if (dao.save(p)) {
                JOptionPane.showMessageDialog(view, "Paiement enregistré !");
                actualiserTableau();
                viderChamps();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Erreur : vérifiez les nombres (ID Inscription ou Montant)");
        }
    }

    private void modifierPaiement() {
        try {
            if (view.txtIdPaiement.getText().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Sélectionnez d'abord un paiement dans le tableau.");
                return;
            }

            Paiement p = new Paiement();
            p.setId(Integer.parseInt(view.txtIdPaiement.getText()));
            p.setIdInscription(Integer.parseInt(view.txtIdInscription.getText()));
            p.setNom(view.txtNom.getText()); 
            p.setPrenom(view.txtPrenom.getText()); 
            p.setFormation(view.txtFormation.getText()); 
            p.setMontant(Double.parseDouble(view.txtMontant.getText()));

            if (dao.update(p)) {
                JOptionPane.showMessageDialog(view, "Paiement modifié avec succès !");
                actualiserTableau();
                viderChamps();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Erreur de format dans les saisies.");
        }
    }

    private void supprimerPaiement() {
        String idStr = view.txtIdPaiement.getText();
        if (!idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            int confirmation = JOptionPane.showConfirmDialog(view, "Voulez-vous vraiment supprimer ce paiement ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                if (dao.delete(id)) {
                    JOptionPane.showMessageDialog(view, "Paiement supprimé !");
                    actualiserTableau();
                    viderChamps();
                }
            }
        } else {
            JOptionPane.showMessageDialog(view, "Sélectionnez une ligne dans le tableau d'abord.");
        }
    }
    

    private void selectionnerLigne() {
        int row = view.table.getSelectedRow();
        if (row != -1) {
            view.txtIdPaiement.setText(view.table.getValueAt(row, 0).toString());
            view.txtIdInscription.setText(view.table.getValueAt(row, 1).toString());
            view.txtNom.setText(view.table.getValueAt(row, 2).toString());
            view.txtPrenom.setText(view.table.getValueAt(row, 3).toString());
            view.txtFormation.setText(view.table.getValueAt(row, 4).toString());
            view.txtMontant.setText(view.table.getValueAt(row, 5).toString());
            if(view.txtDate != null) view.txtDate.setText(view.table.getValueAt(row, 6).toString());
        }
    }

    private void viderChamps() {
        view.txtIdPaiement.setText("");
        view.txtIdInscription.setText("");
        view.txtNom.setText("");
        view.txtPrenom.setText("");
        view.txtFormation.setText("");
        view.txtMontant.setText("");
        if(view.txtDate != null) view.txtDate.setText("");
        view.table.clearSelection();
    }
}