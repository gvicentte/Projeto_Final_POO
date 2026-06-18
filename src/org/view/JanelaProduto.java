package org.view;

import org.dao.CategoriaDAO;
import org.dao.ProdutoDAO;
import org.model.*;

import javax.swing.*;
import java.util.List;

public class JanelaProduto extends JFrame {

    private JTextField txtNome, txtPreco, txtEstoque;
    private JComboBox<Categoria> combo;

    public JanelaProduto() {
        setTitle("Produto");
        setSize(400, 300);
        setLayout(null);


        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 0, 100, 20);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(20, 20, 200, 25);
        add(txtNome);

        JLabel lblPreco = new JLabel("Preço:");
        lblPreco.setBounds(20, 40, 100, 20);
        add(lblPreco);

        txtPreco = new JTextField();
        txtPreco.setBounds(20, 60, 200, 25);
        add(txtPreco);

        JLabel lblEstoque = new JLabel("Estoque:");
        lblEstoque.setBounds(20, 80, 100, 20);
        add(lblEstoque);

        txtEstoque = new JTextField();
        txtEstoque.setBounds(20, 100, 200, 25);
        add(txtEstoque);


        JLabel lblCategoria = new JLabel("Categoria:");
        lblCategoria.setBounds(20, 120, 100, 20);
        add(lblCategoria);

        combo = new JComboBox<>();
        combo.setBounds(20, 140, 200, 25);
        add(combo);

        carregarCategorias();

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(240, 20, 100, 25);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> salvar());
    }

    private void carregarCategorias() {
        List<Categoria> lista = new CategoriaDAO().listar();
        for (Categoria c : lista) {
            combo.addItem(c);
        }
    }

    private void salvar() {

        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o nome!");
            return;
        }

        double preco;
        int estoque;

        try {
            preco = Double.parseDouble(txtPreco.getText());
            estoque = Integer.parseInt(txtEstoque.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preço ou estoque inválido!");
            return;
        }

        if (preco <= 0 || estoque < 0) {
            JOptionPane.showMessageDialog(this, "Valores inválidos!");
            return;
        }

        if (combo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma categoria!");
            return;
        }

        Produto p = new Produto();
        p.setNome(txtNome.getText());
        p.setPreco(preco);
        p.setEstoque(estoque);
        p.setCategoria((Categoria) combo.getSelectedItem());

        new ProdutoDAO().inserir(p);

        JOptionPane.showMessageDialog(this, "Produto salvo!");

        txtNome.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
    }
}