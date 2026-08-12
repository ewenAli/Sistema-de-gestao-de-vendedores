package view;

import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;

import controller.UtilizadorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Utilizador;


public class TelaLogin extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    TelaLogin frame = new TelaLogin();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public TelaLogin() {
        setTitle("Sistema de Gestão de Vendedores - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 480);
        setLocationRelativeTo(null);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(new Color(23, 55, 94));
        painelTopo.setBounds(0, 0, 420, 130);
        painelTopo.setLayout(null);
        contentPane.add(painelTopo);

        JLabel lblTitulo = new JLabel("Gestão de Vendedores");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 45, 420, 30);
        painelTopo.add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Acesso ao sistema");
        lblSubtitulo.setForeground(new Color(210, 220, 230));
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setBounds(0, 78, 420, 20);
        painelTopo.add(lblSubtitulo);

        JLabel lblUsuario = new JLabel("Usuário");
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblUsuario.setForeground(new Color(60, 60, 60));
        lblUsuario.setBounds(50, 160, 200, 18);
        contentPane.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(50, 180, 320, 34);
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuario.setBorder(new LineBorder(new Color(200, 200, 200)));
        contentPane.add(txtUsuario);

        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSenha.setForeground(new Color(60, 60, 60));
        lblSenha.setBounds(50, 225, 200, 18);
        contentPane.add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(50, 245, 320, 34);
        txtSenha.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSenha.setBorder(new LineBorder(new Color(200, 200, 200)));
        contentPane.add(txtSenha);

        JButton btnEntrar = new JButton("Login");
        btnEntrar.setBounds(50, 300, 320, 40);
        btnEntrar.setBackground(new Color(0, 150, 136));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorderPainted(false);
        contentPane.add(btnEntrar);

        JButton btnAlterarSenha = new JButton("Alterar Senha");
        btnAlterarSenha.setBounds(50, 350, 320, 34);
        btnAlterarSenha.setBackground(Color.WHITE);
        btnAlterarSenha.setForeground(new Color(23, 55, 94));
        btnAlterarSenha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnAlterarSenha.setFocusPainted(false);
        btnAlterarSenha.setBorder(new LineBorder(new Color(23, 55, 94)));
        contentPane.add(btnAlterarSenha);

        JLabel lblRodape = new JLabel("Sistema de Gestão de Vendedores");
        lblRodape.setForeground(new Color(150, 150, 150));
        lblRodape.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblRodape.setHorizontalAlignment(SwingConstants.CENTER);
        lblRodape.setBounds(0, 410, 420, 20);
        contentPane.add(lblRodape);

        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                autenticar();
            }
        });

        txtSenha.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                autenticar();
            }
        });

        btnAlterarSenha.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = JOptionPane.showInputDialog(TelaLogin.this, "Digite o seu username:");
                if (nome != null && !nome.trim().isEmpty()) {
                    new TelaAlterarSenha(nome.trim(), false).setVisible(true);
                }
            }
        });
    }

    private void autenticar() {
        String usuario = txtUsuario.getText().trim();
        String senha = new String(txtSenha.getPassword()).trim();

        if (usuario.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor preencha os campos em branco.", 
                "Campos obrigatórios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UtilizadorController controller = new UtilizadorController();
        Utilizador utilizador = null;
        
        try {
            utilizador = controller.autenticar(usuario, senha);
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao autenticar: " + e.getMessage());
            return;
        }

        if (utilizador == null) {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.", 
                "Erro de autenticação", JOptionPane.ERROR_MESSAGE);
            txtSenha.setText("");
            return;
        }

        
        LogController logController = new LogController();
        try {
            logController.cadastrarLog(0, "LOGIN", "Usuário " + utilizador.getUsername() + " fez login", 
                                      utilizador.getUsername(), utilizador.getNomePerfil(), new Date());
        } catch (ExceptionDAO e) {
            System.out.println("Erro ao registar log: " + e.getMessage());
        }

        JOptionPane.showMessageDialog(this, "Bem-vindo " + utilizador.getNome() + "!", 
            "Login efetuado", JOptionPane.INFORMATION_MESSAGE);
        new TelaPrincipal(utilizador).setVisible(true);
        dispose();
    }
}