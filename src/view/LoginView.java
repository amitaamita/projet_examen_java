package view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    public JTextField txtLogin;
    public JPasswordField txtPassword;
    public JButton btnLogin;

    public LoginView() {
        setTitle("IPG - Connexion");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(15, 32, 39)); // bleu nuit
        panel.setLayout(null);

        JLabel title = new JLabel("Connexion");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(140, 20, 200, 30);
        panel.add(title);

        JLabel lblLogin = new JLabel("Login");
        lblLogin.setForeground(Color.WHITE);
        lblLogin.setBounds(50, 80, 100, 25);
        panel.add(lblLogin);

        txtLogin = new JTextField();
        txtLogin.setBounds(150, 80, 180, 30);
        txtLogin.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        panel.add(txtLogin);

        JLabel lblPass = new JLabel("Mot de passe");
        lblPass.setForeground(Color.WHITE);
        lblPass.setBounds(50, 130, 100, 25);
        panel.add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 130, 180, 30);
        txtPassword.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        panel.add(txtPassword);

        btnLogin = new JButton("Se connecter");
        btnLogin.setBounds(130, 190, 140, 35);
        btnLogin.setBackground(new Color(52, 152, 219));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(null);
        panel.add(btnLogin);

        add(panel);
    }
}