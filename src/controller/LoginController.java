package controller;

import view.LoginView;
import view.MenuView;
import dao.AdminDAO;
import dao.DBConnection; 
import model.Admin;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class LoginController {

    public LoginController(LoginView view) {

        view.btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String login = view.txtLogin.getText();
                String password = new String(view.txtPassword.getPassword());

                Admin admin = new Admin(login, password);
                
                // 2. On passe la connexion au constructeur
                AdminDAO dao = new AdminDAO(DBConnection.getConnection());

                if (dao.checkLogin(admin.getLogin(), admin.getPassword())) {
                    view.dispose();
                    MenuView menu = new MenuView();
                    menu.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(view, "Login ou mot de passe incorrect !");
                }
            }
        });
    }
}