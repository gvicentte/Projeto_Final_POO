package org.view;

import org.dao.ClienteDAO;
import org.model.Cliente;

import javax.swing.*;
import java.util.List;

public class JanelaCliente extends JFrame {

    private JTextField txtNome;
    private JTextArea area;

    public JanelaCliente() {
        setTitle("Cliente");
        setSize(400, 300);
        setLayout(null);

        JLabel lblNome = new JLabel("Digite o nome do cliente:");
        lblNome.setBounds(20, 0, 200, 20);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(20, 20, 200, 25);
        add(txtNome);

        JButton salvar = new JButton("Salvar");
        salvar.setBounds(230, 20, 100, 25);
        add(salvar);

        JButton listar = new JButton("Listar");
        listar.setBounds(20, 60, 100, 25);
        add(listar);

        area = new JTextArea();
        area.setBounds(20, 100, 320, 130);
        add(area);

        salvar.addActionListener(e -> salvar());
        listar.addActionListener(e -> listar());
    }


    private void salvar() {

        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o nome do cliente!");
            return;
        }

        Cliente c = new Cliente();
        c.setNome(txtNome.getText());

        new ClienteDAO().inserir(c);

        JOptionPane.showMessageDialog(this, "Cliente salvo!");

        txtNome.setText("");
    }


    private void listar() {
        List<Cliente> lista = new ClienteDAO().listar();
        area.setText("");

        for (Cliente c : lista) {
            area.append(c.getId() + " - " + c.getNome() + "\n");
        }
    }
}