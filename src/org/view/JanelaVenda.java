package org.view;

import org.dao.*;
import org.model.*;

import javax.swing.*;
import java.util.*;

public class JanelaVenda extends JFrame {

    private JComboBox<Cliente> comboCliente;
    private JComboBox<Produto> comboProduto;
    private JTextField txtQtd;
    private JTextArea area;

    private List<ItemVenda> itens = new ArrayList<>();

    public JanelaVenda() {
        setTitle("Venda");
        setSize(500, 400);
        setLayout(null);

        JLabel lblCliente = new JLabel("Selecione o cliente:");
        lblCliente.setBounds(20, 0, 200, 20);
        add(lblCliente);

        comboCliente = new JComboBox<>();
        comboCliente.setBounds(20, 20, 200, 25);
        add(comboCliente);

        JLabel lblProduto = new JLabel("Selecione o produto:");
        lblProduto.setBounds(20, 40, 200, 20);
        add(lblProduto);

        comboProduto = new JComboBox<>();
        comboProduto.setBounds(20, 60, 200, 25);
        add(comboProduto);

        JLabel lblQtd = new JLabel("Qtd:");
        lblQtd.setBounds(230, 40, 50, 20);
        add(lblQtd);

        txtQtd = new JTextField();
        txtQtd.setBounds(230, 60, 50, 25);
        add(txtQtd);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(290, 60, 80, 25);
        add(btnAdd);

        area = new JTextArea();
        area.setBounds(20, 100, 440, 150);
        add(area);

        JButton btnFinalizar = new JButton("Finalizar");
        btnFinalizar.setBounds(20, 270, 120, 30);
        add(btnFinalizar);

        carregarDados();

        btnAdd.addActionListener(e -> adicionarItem());
        btnFinalizar.addActionListener(e -> finalizar());
    }

    private void carregarDados() {
        for (Cliente c : new ClienteDAO().listar()) comboCliente.addItem(c);
        for (Produto p : new ProdutoDAO().listar()) comboProduto.addItem(p);
    }

    private void adicionarItem() {

        Produto p = (Produto) comboProduto.getSelectedItem();

        if (p == null) {
            JOptionPane.showMessageDialog(this, "Selecione um produto!");
            return;
        }

        int qtd;

        try {
            qtd = Integer.parseInt(txtQtd.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantidade inválida!");
            return;
        }

        if (qtd <= 0) {
            JOptionPane.showMessageDialog(this, "Quantidade deve ser maior que 0!");
            return;
        }

        ItemVenda item = new ItemVenda();
        item.setProduto(p);
        item.setQuantidade(qtd);
        item.setPrecoUnit(p.getPreco());

        itens.add(item);

        area.append(p.getNome() + " x" + qtd + "\n");

        txtQtd.setText("");
    }

    private void finalizar() {

        if (comboCliente.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente!");
            return;
        }

        if (itens.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Adicione itens!");
            return;
        }

        Venda venda = new Venda();
        venda.setCliente((Cliente) comboCliente.getSelectedItem());
        venda.getItens().addAll(itens);

        new VendaDAO().inserir(venda);

        JOptionPane.showMessageDialog(this, "Venda realizada!");

        area.setText("");
        itens.clear();
    }
}