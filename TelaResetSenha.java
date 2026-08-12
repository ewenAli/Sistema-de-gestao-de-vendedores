package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import controller.UtilizadorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Sessao;
import model.Utilizador;
import service.ArquivoSenhaService;

public class TelaResetSenha extends JDialog {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_BORDA = new Color(210, 210, 210);
    private ArquivoSenhaService arquivoService;
    private LogController logController;

    private JPanel contentPane;
    private JTextField txtUsername;

    public TelaResetSenha() {
        setTitle("Resetar Senha");
        setModal(true);
        setBounds(100, 100, 440, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        
        arquivoService = new ArquivoSenhaService();
        logController = new LogController();

        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(COR_PRIMARIA);
        painelTopo.setBounds(0, 0, 440, 80);
        painelTopo.setLayout(null);
        contentPane.add(painelTopo);

        JLabel lblTitulo = new JLabel("Recuperar Senha");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 25, 440, 24);
        painelTopo.add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Digite o username para resetar a senha");
        lblSubtitulo.setForeground(new Color(210, 220, 230));
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setBounds(0, 50, 440, 18);
        painelTopo.add(lblSubtitulo);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblUsername.setForeground(new Color(80, 80, 80));
        lblUsername.setBounds(30, 105, 200, 18);
        contentPane.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(30, 125, 380, 32);
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtUsername.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(txtUsername);

        JButton btnResetar = new JButton("Resetar Senha");
        btnResetar.setBounds(30, 190, 185, 38);
        btnResetar.setBackground(COR_ACAO);
        btnResetar.setForeground(Color.WHITE);
        btnResetar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnResetar.setFocusPainted(false);
        btnResetar.setBorderPainted(false);
        contentPane.add(btnResetar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(225, 190, 185, 38);
        btnCancelar.setBackground(new Color(235, 235, 235));
        btnCancelar.setForeground(new Color(60, 60, 60));
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorderPainted(false);
        contentPane.add(btnCancelar);

        btnResetar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText().trim();
                if (username.isEmpty()) {
                    JOptionPane.showMessageDialog(TelaResetSenha.this, "Digite o username!");
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(TelaResetSenha.this,
                    "Resetar a senha do utilizador '" + username + "'?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        UtilizadorController controller = new UtilizadorController();
                        if (controller.resetarSenha(username)) {
                            String novaSenha = username.substring(0, 1).toUpperCase() + "321";
                            
                            // REGISTAR LOG
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("RESET_SENHA", 
                                "Senha do usuário '" + username + "' resetada",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            // Salvar nova senha
                            arquivoService.salvarSenha(username, username, novaSenha, "Resetado");
                            
                            JOptionPane.showMessageDialog(TelaResetSenha.this,
                                "✅ Senha resetada!\n\n" +
                                "🔑 Username: " + username + "\n" +
                                "🔒 Nova Senha: " + novaSenha + "\n\n" +
                                "📁 Arquivo: senhas_usuarios/" + username + ".txt");
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(TelaResetSenha.this, "Utilizador não encontrado!");
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaResetSenha.this, "Erro: " + ex.getMessage());
                    }
                }
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
}