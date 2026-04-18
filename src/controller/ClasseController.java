package controller;

import view.ClasseView;
import dao.ClasseDAO;
import dao.DBConnection;
import model.Classe;
import java.awt.event.*;
import java.util.List;

public class ClasseController {

    private ClasseView view;
    private ClasseDAO dao;

    public ClasseController(ClasseView view) {
        this.view = view;
        this.dao = new ClasseDAO(DBConnection.getConnection());

        loadTable();

        view.btnAjouter.addActionListener(e -> ajouter());
        view.btnModifier.addActionListener(e -> modifier());
        view.btnSupprimer.addActionListener(e -> supprimer());

        view.table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = view.table.getSelectedRow();
                if (row != -1) {
                    view.txtNom.setText(view.model.getValueAt(row, 1).toString());
                }
            }
        });
    }

    private void loadTable() {
        view.model.setRowCount(0);
        List<Classe> list = dao.findAll();
        for (Classe c : list) {
            view.model.addRow(new Object[]{ c.getId(), c.getNom() });
        }
    }

    private void ajouter() {
        String nom = view.txtNom.getText();
        if (nom.isEmpty()) return;
        dao.save(new Classe(nom));
        loadTable();
        view.txtNom.setText(""); 
    }

    private void modifier() {
        int row = view.table.getSelectedRow();
        if (row == -1) return;
        int id = (int) view.model.getValueAt(row, 0);
        String nom = view.txtNom.getText();
        dao.modifier(new Classe(id, nom));
        loadTable();
        view.txtNom.setText("");
    }

    private void supprimer() {
        int row = view.table.getSelectedRow();
        if (row == -1) return;
        int id = (int) view.model.getValueAt(row, 0);
        
        dao.supprimer(id); 
        
        loadTable();
        view.txtNom.setText("");
    }
}