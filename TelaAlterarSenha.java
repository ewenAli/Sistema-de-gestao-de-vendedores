package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import controller.UtilizadorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Sessao;
import model.Utilizador;

public class TelaAlterarSenha extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_BORDA = new Color(210, 210, 210);
    private static final Color COR_AVISO = new Color(198, 40, 40);

    private JPanel contentPane;
    private JPasswordField txtSenhaAntiga;
    private JPasswordField txtSenhaNova;
    private JPasswordField txtConfirmarSenha;
    private String username;
    private boolean obrigatorio;
    private LogController logController;

    public TelaAlterarSenha(String username, boolean obrigatorio) {
        this.username = username;
        this.obrigatorio = obrigatorio;
        logController = new LogController();

        setTitle(obrigatorio ? "Alteração de Senha Obrigatória" : "Alterar Senha");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(COR_PRIMARIA);
        painelTopo.setBounds(0, 0, 460, 90);
        painelTopo.setLayout(null);
        contentPane.add(painelTopo);

        JLabel lblTitulo = new JLabel(obrigatorio ? "Alteração de Senha Obrigatória" : "Alterar Senha");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 30, 460, 25);
        painelTopo.add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("Defina uma nova senha de acesso");
        lblSubtitulo.setForeground(new Color(210, 220, 230));
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setBounds(0, 58, 460, 18);
        painelTopo.add(lblSubtitulo);

        int yBase = 110;

        if (obrigatorio) {
            JPanel painelAviso = new JPanel();
            painelAviso.setBackground(new Color(253, 236, 234));
            painelAviso.setBounds(30, yBase, 400, 45);
            painelAviso.setLayout(null);
            painelAviso.setBorder(new CompoundBorder(new LineBorder(new Color(245, 200, 195)), new EmptyBorder(0, 0, 0, 0)));
            contentPane.add(painelAviso);

            JLabel lblAviso = new JLabel("Primeiro login: é necessário alterar a senha");
            lblAviso.setForeground(COR_AVISO);
            lblAviso.setFont(new Font("Segoe UI", Font.BOLD, 12));
            lblAviso.setBounds(12, 8, 380, 16);
            painelAviso.add(lblAviso);

            JLabel lblInfo = new JLabel("A senha atual foi definida pelo administrador.");
            lblInfo.setForeground(new Color(120, 80, 75));
            lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            lblInfo.setBounds(12, 25, 380, 14);
            painelAviso.add(lblInfo);

            yBase += 60;
        }

        JLabel lblAntiga = new JLabel("Senha Atual");
        lblAntiga.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblAntiga.setForeground(new Color(80, 80, 80));
        lblAntiga.setBounds(30, yBase, 200, 18);
        contentPane.add(lblAntiga);

        txtSenhaAntiga = new JPasswordField();
        txtSenhaAntiga.setBounds(30, yBase + 20, 400, 32);
        txtSenhaAntiga.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSenhaAntiga.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(txtSenhaAntiga);

        JLabel lblNova = new JLabel("Nova Senha");
        lblNova.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNova.setForeground(new Color(80, 80, 80));
        lblNova.setBounds(30, yBase + 62, 200, 18);
        contentPane.add(lblNova);

        txtSenhaNova = new JPasswordField();
        txtSenhaNova.setBounds(30, yBase + 82, 400, 32);
        txtSenhaNova.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSenhaNova.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(txtSenhaNova);

        JLabel lblConfirmar = new JLabel("Confirmar Nova Senha");
        lblConfirmar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblConfirmar.setForeground(new Color(80, 80, 80));
        lblConfirmar.setBounds(30, yBase + 124, 200, 18);
        contentPane.add(lblConfirmar);

        txtConfirmarSenha = new JPasswordField();
        txtConfirmarSenha.setBounds(30, yBase + 144, 400, 32);
        txtConfirmarSenha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtConfirmarSenha.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(txtConfirmarSenha);

        JLabel lblDica = new JLabel("A senha deve ter pelo menos 4 caracteres");
        lblDica.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblDica.setForeground(new Color(150, 150, 150));
        lblDica.setBounds(30, yBase + 180, 400, 16);
        contentPane.add(lblDica);

        JButton btnConfirmar = new JButton(obrigatorio ? "Alterar" : "Confirmar");
        btnConfirmar.setBounds(30, yBase + 210, 195, 38);
        btnConfirmar.setBackground(COR_ACAO);
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnConfirmar.setFocusPainted(false);
        btnConfirmar.setBorderPainted(false);
        contentPane.add(btnConfirmar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(235, yBase + 210, 195, 38);
        btnCancelar.setBackground(new Color(235, 235, 235));
        btnCancelar.setForeground(new Color(60, 60, 60));
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorderPainted(false);
        contentPane.add(btnCancelar);

        setBounds(100, 100, 460, yBase + 280);

        btnConfirmar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String antiga = new String(txtSenhaAntiga.getPassword()).trim();
                String nova = new String(txtSenhaNova.getPassword()).trim();
                String confirmar = new String(txtConfirmarSenha.getPassword()).trim();

                if (antiga.isEmpty() || nova.isEmpty() || confirmar.isEmpty()) {
                    JOptionPane.showMessageDialog(TelaAlterarSenha.this, "Preencha todos os campos!");
                    return;
                }
                if (!nova.equals(confirmar)) {
                    JOptionPane.showMessageDialog(TelaAlterarSenha.this, "A nova senha e a confirmação não coincidem!");
                    return;
                }
                if (nova.length() < 4) {
                    JOptionPane.showMessageDialog(TelaAlterarSenha.this, "A senha deve ter pelo menos 4 caracteres!");
                    return;
                }
                if (nova.equals(antiga)) {
                    JOptionPane.showMessageDialog(TelaAlterarSenha.this, "A nova senha não pode ser igual à senha atual!");
                    return;
                }

                try {
                    UtilizadorController controller = new UtilizadorController();
                    if (controller.alterarSenha(TelaAlterarSenha.this.username, antiga, nova)) {
                    	
                        // registarlog
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("ALTERACAO_SENHA", 
                            "Senha do usuário '" + username + "' alterada",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaAlterarSenha.this, "Senha alterada com sucesso! Faça login com a nova senha.");
                        new TelaLogin().setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(TelaAlterarSenha.this, "Senha atual incorreta!");
                        txtSenhaAntiga.setText("");
                    }
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaAlterarSenha.this, "Erro: " + ex.getMessage());
                }
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaLogin().setVisible(true);
                dispose();
            }
        });
    }
}