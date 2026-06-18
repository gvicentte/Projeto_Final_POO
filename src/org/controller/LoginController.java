package org.controller;

import org.dao.UsuarioDAO;
import org.model.Usuario;

public class LoginController {

    private UsuarioDAO dao = new UsuarioDAO();

    public Usuario autenticar(String login, String senha) {
        return dao.autenticar(login, senha);
    }
}