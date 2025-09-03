package view;

import javax.swing.*;
import controller.AuthController;
import model.Usuario;
import javax.swing.SwingUtilities;

public class LoginView extends JFrame {

    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JButton btnEntrar;

    public LoginView() {
        setTitle("Login - Gestão de Projetos");
        setSize(350, 180);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblLogin = new JLabel("Login:");
        lblLogin.setBounds(30, 25, 80, 25);
        txtLogin = new JTextField();
        txtLogin.setBounds(110, 25, 180, 25);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(30, 65, 80, 25);
        txtSenha = new JPasswordField();
        txtSenha.setBounds(110, 65, 180, 25);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(110, 105, 100, 30);

        add(lblLogin);
        add(txtLogin);
        add(lblSenha);
        add(txtSenha);
        add(btnEntrar);

        btnEntrar.addActionListener(e -> {
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());

            AuthController auth = new AuthController();
            Usuario user = auth.autenticar(login, senha);

            if(user != null) {
                JOptionPane.showMessageDialog(this, "Bem-vindo(a) " + user.getNome() + "!");
                // Aqui você chamaria a tela principal
                // MainView mv = new MainView(user);
                // mv.setVisible(true);
                dispose(); // Fecha a tela de login
            } else {
                JOptionPane.showMessageDialog(this, "Login ou senha inválidos!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginView lv = new LoginView();
            lv.setVisible(true);
        });
    }
}