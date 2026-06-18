package org.view;

import org.controller.LoginController;
import org.model.Usuario;

import javax.swing.*;
import java.awt.event.*;

public class JanelaLogin extends JFrame {

    private JTextField txtLogin;
    private JPasswordField txtSenha;

    public JanelaLogin() {
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblLogin = new JLabel("Login:");
        lblLogin.setBounds(30, 30, 100, 25);
        add(lblLogin);

        txtLogin = new JTextField();
        txtLogin.setBounds(100, 30, 150, 25);
        add(txtLogin);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(30, 70, 100, 25);
        add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(100, 70, 150, 25);
        add(txtSenha);

        JButton btnLogin = new JButton("Entrar");
        btnLogin.setBounds(100, 110, 100, 25);
        add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fazerLogin();
            }
        });
    }

    private void fazerLogin() {
        String login = txtLogin.getText();
        String senha = new String(txtSenha.getPassword());
        if (login.trim().isEmpty() || senha.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha login e senha!");
            return;
        }
        LoginController controller = new LoginController();
        Usuario usuario = controller.autenticar(login, senha);

        if (usuario != null) {
            JOptionPane.showMessageDialog(this, "Login OK!");
            new JanelaMenu().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Login inválido!");
        }
    }
}