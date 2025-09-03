package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Usuario;
import util.ConnectionFactory;

public class UsuarioDAO {

    public boolean inserirUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (nome, cpf, email, cargo, login, senha, perfil) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getCpf());
            ps.setString(3, usuario.getEmail());
            ps.setString(4, usuario.getCargo());
            ps.setString(5, usuario.getLogin());
            ps.setString(6, usuario.getSenha());
            ps.setString(7, usuario.getPerfil());

            return ps.executeUpdate() > 0;
        } catch(Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public Usuario buscarPorLogin(String login) {
        String sql = "SELECT * FROM usuario WHERE login = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, login);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("cpf"),
                    rs.getString("email"),
                    rs.getString("cargo"),
                    rs.getString("login"),
                    rs.getString("senha"),
                    rs.getString("perfil")
                );
            }
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
}