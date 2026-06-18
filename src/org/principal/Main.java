package org.principal;

import org.view.JanelaLogin;

import javax.swing.*;

public class Main {

  public static void main(String[] args) {

    try {
      // Deixa o visual padrão do sistema (fica mais bonito)
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception e) {
      e.printStackTrace();
    }

    // Abre a tela de login
    SwingUtilities.invokeLater(() -> {
      new JanelaLogin().setVisible(true);
    });
  }
}
