package controller;

import view.FormationView;
import dao.FormationDAO;
import dao.DBConnection; 
import model.Formation;

import java.util.List;

public class FormationController {

    FormationView view;
    FormationDAO dao;

    public FormationController(FormationView view) {
        this.view = view;
        this.dao = new FormationDAO(DBConnection.getConnection());

        load();

        view.btnAjouter.addActionListener(e -> {
        
            dao.save(new Formation(
                view.txtNom.getText(),
                view.txtDuree.getText(),
                Double.parseDouble(view.txtPrix.getText())
            ));
            load();
            clearFields();
        });

        view.btnModifier.addActionListener(e -> {
            int row = view.table.getSelectedRow();
            if (row != -1) {
                int id = (int) view.model.getValueAt(row, 0);
                dao.modifier(new Formation(
                    id,
                    view.txtNom.getText(),
                    view.txtDuree.getText(),
                    Double.parseDouble(view.txtPrix.getText())
                ));
                load();
                clearFields();
            }
        });

        view.btnSupprimer.addActionListener(e -> {
            int row = view.table.getSelectedRow();
            if (row != -1) {
                int id = (int) view.model.getValueAt(row, 0);
                dao.supprimer(id);
                load();
                clearFields();
            }
        });

        view.table.getSelectionModel().addListSelectionListener(e -> {
            int row = view.table.getSelectedRow();
            if (row != -1) {
                view.txtNom.setText(view.model.getValueAt(row, 1).toString());
                view.txtDuree.setText(view.model.getValueAt(row, 2).toString());
                view.txtPrix.setText(view.model.getValueAt(row, 3).toString());
            }
        });
    }

    private void load() {
        view.model.setRowCount(0);
        // 4. Changement : getAll() -> findAll()
        List<Formation> list = dao.findAll();

        for (Formation f : list) {
            view.model.addRow(new Object[]{
                f.getId(),
                f.getNom(),
                f.getDuree(),
                f.getPrix()
            });
        }
    }
    private void clearFields() {
        view.txtNom.setText("");
        view.txtDuree.setText("");
        view.txtPrix.setText("");
    }
}