package org.view;

import javax.swing.*;

public class JanelaMenu extends JFrame {

    public JanelaMenu() {

        setTitle("Sistema de Vendas");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza a tela

        // ======== BARRA DE MENU ========
        JMenuBar menuBar = new JMenuBar();

        // ======== MENU CADASTROS ========
        JMenu menuCadastros = new JMenu("Cadastros");

        JMenuItem itemCategoria = new JMenuItem("Categorias");
        itemCategoria.addActionListener(e -> new JanelaCategoria().setVisible(true));

        JMenuItem itemProduto = new JMenuItem("Produtos");
        itemProduto.addActionListener(e -> new JanelaProduto().setVisible(true));

        JMenuItem itemCliente = new JMenuItem("Clientes");
        itemCliente.addActionListener(e -> new JanelaCliente().setVisible(true));

        menuCadastros.add(itemCategoria);
        menuCadastros.add(itemProduto);
        menuCadastros.add(itemCliente);

        // ======== MENU VENDAS ========
        JMenu menuVendas = new JMenu("Vendas");

        JMenuItem itemVenda = new JMenuItem("Registrar Venda");
        itemVenda.addActionListener(e -> new JanelaVenda().setVisible(true));

        menuVendas.add(itemVenda);

        // ======== MENU SISTEMA ========
        JMenu menuSistema = new JMenu("Sistema");

        JMenuItem itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(e -> sair());

        menuSistema.add(itemSair);

        // ======== ADICIONA MENUS ========
        menuBar.add(menuCadastros);
        menuBar.add(menuVendas);
        menuBar.add(menuSistema);

        setJMenuBar(menuBar);

        // ======== MENSAGEM INICIAL ========
        JLabel lbl = new JLabel("Bem-vindo ao Sistema de Vendas", SwingConstants.CENTER);
        add(lbl);
    }

    // ======== FUNÇÃO SAIR ========
    private void sair() {
        int opcao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente sair?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
        );

        if (opcao == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}