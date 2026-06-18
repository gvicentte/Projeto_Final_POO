package org.view;

import org.dao.CategoriaDAO;
import org.model.Categoria;

import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class JanelaCategoria extends JFrame {

    private JTextField txtNome;
    private JTextArea area;

    public JanelaCategoria() {
        setTitle("Categoria");
        setSize(400, 300);
        setLayout(null);

        JLabel lblNome = new JLabel("Digite o nome da categoria:");
        lblNome.setBounds(20, 0, 200, 20);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(20, 20, 200, 25);
        add(txtNome);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(230, 20, 100, 25);
        add(btnSalvar);

        JButton btnListar = new JButton("Listar");
        btnListar.setBounds(20, 60, 100, 25);
        add(btnListar);

        area = new JTextArea();
        area.setBounds(20, 100, 320, 130);
        add(area);

        btnSalvar.addActionListener(e -> salvar());
        btnListar.addActionListener(e -> listar());
    }

    private void salvar() {

        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o nome da categoria!");
            return;
        }

        Categoria c = new Categoria();
        c.setNome(txtNome.getText());

        new CategoriaDAO().inserir(c);

        JOptionPane.showMessageDialog(this, "Salvo!");

        txtNome.setText("");
    }

    private void listar() {
        List<Categoria> lista = new CategoriaDAO().listar();
        area.setText("");

        for (Categoria c : lista) {
            area.append(c.getId() + " - " + c.getNome() + "\n");
        }
    }
}