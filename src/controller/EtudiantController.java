package controller;

import view.EtudiantView;
import dao.EtudiantDAO;
import dao.DBConnection; 
import model.Etudiant;

import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class EtudiantController {

    private EtudiantView view;
    private EtudiantDAO dao;

    public EtudiantController(EtudiantView view){
        this.view = view;
        // 2. On passe la connexion au constructeur du DAO
        this.dao = new EtudiantDAO(DBConnection.getConnection());

        loadTable();

        view.btnAjouter.addActionListener(e -> ajouter());
        view.btnModifier.addActionListener(e -> modifier());
        view.btnSupprimer.addActionListener(e -> supprimer());

        view.table.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                int row = view.table.getSelectedRow();
                if(row != -1){
                    view.txtNom.setText(view.model.getValueAt(row, 1).toString());
                    view.txtPrenom.setText(view.model.getValueAt(row, 2).toString());
                    String classeNom = view.model.getValueAt(row, 3).toString();
                    view.comboClasse.setSelectedItem(classeNom);
                }
            }
        });
    }

    private void loadTable(){
        view.model.setRowCount(0);
        // 3. Changement de nom : getAll() devient findAll()
        List<Etudiant> list = dao.findAll(); 
        for(Etudiant e : list){
            String nomClasse = "Inconnu";
            for(var c : view.classesList){
                if(c.getId() == e.getClasseId()){
                    nomClasse = c.getNom();
                    break;
                }
            }
            view.model.addRow(new Object[]{ e.getId(), e.getNom(), e.getPrenom(), nomClasse });
        }
    }

    private void ajouter(){
        String nom = view.txtNom.getText();
        String prenom = view.txtPrenom.getText();
        int indexClasse = view.comboClasse.getSelectedIndex();
        if(nom.isEmpty() || prenom.isEmpty() || indexClasse==-1){
            JOptionPane.showMessageDialog(view,"Veuillez remplir tous les champs !");
            return;
        }
        int classeId = view.classesList.get(indexClasse).getId();
        dao.save(new Etudiant(nom, prenom, classeId));
        loadTable();
        view.txtNom.setText(""); view.txtPrenom.setText(""); view.comboClasse.setSelectedIndex(0);
    }

       private void modifier(){
        int row = view.table.getSelectedRow();
        if(row == -1) return;

        int id = (int) view.model.getValueAt(row, 0);
        String nom = view.txtNom.getText();
        String prenom = view.txtPrenom.getText();
        int indexClasse = view.comboClasse.getSelectedIndex();
        int classeId = view.classesList.get(indexClasse).getId();

        dao.modifier(new Etudiant(id, nom, prenom, classeId));
        loadTable();
    }

    private void supprimer(){
        int row = view.table.getSelectedRow();
        if(row == -1) return;

        int id = (int) view.model.getValueAt(row, 0);
        dao.supprimer(id);
        loadTable();
    }
}