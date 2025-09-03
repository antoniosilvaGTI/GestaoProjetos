package controller;

import dao.UsuarioDAO;
import model.Usuario;

public class AuthController {

    public Usuario autenticar(String login, String senha) {
        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario = dao.buscarPorLogin(login);

        if (usuario != null && usuario.getSenha().equals(senha)) {
            return usuario; // Login válido
        }
        return null; // Login inválido
    }
}
