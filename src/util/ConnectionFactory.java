package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:mysql://localhost:3306/gestao_projetos?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root"; // Coloque seu usuário do MySQL aqui (geralmente é 'root')
    private static final String PASSWORD = "12345"; // Coloque sua senha do MySQL aqui

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}