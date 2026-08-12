package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import controller.UtilizadorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Utilizador;
import model.Sessao;
import service.ArquivoSenhaService;

public class TelaCadastro extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_FUNDO = new Color(245, 246, 248);
    private static final Color COR_BORDA = new Color(210, 210, 210);

    private JPanel contentPane;
    private JComboBox<String> cmbPerfil;
    private JTextField txtNome;
    private JTextField txtApelido;
    private JTextField txtSenha;
    private JTable tblUsuarios;
    private ArquivoSenhaService arquivoService;
    private LogController logController;

    public static void main(String[] args) {
        try {
            TelaCadastro frame = new TelaCadastro();
            frame.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TelaCadastro() {
        arquivoService = new ArquivoSenhaService();
        logController = new LogController();
        
        setTitle("Cadastrar Novo Usuário");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(COR_FUNDO);
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(COR_PRIMARIA);
        painelTopo.setBounds(0, 0, 800, 60);
        painelTopo.setLayout(null);
        contentPane.add(painelTopo);

        JLabel lblTitulo = new JLabel("Cadastrar Novo Usuário");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 15, 400, 30);
        painelTopo.add(lblTitulo);

        JPanel cartaoForm = new JPanel();
        cartaoForm.setBackground(Color.WHITE);
        cartaoForm.setBounds(20, 80, 740, 190);
        cartaoForm.setLayout(null);
        cartaoForm.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(cartaoForm);

        JLabel lblPerfil = new JLabel("Nível de Acesso");
        lblPerfil.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPerfil.setForeground(new Color(80, 80, 80));
        lblPerfil.setBounds(20, 15, 150, 18);
        cartaoForm.add(lblPerfil);

        cmbPerfil = new JComboBox<>();
        cmbPerfil.setBounds(20, 35, 200, 30);
        cmbPerfil.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cartaoForm.add(cmbPerfil);
        carregarPerfis();

        JLabel lblNome = new JLabel("Nome");
        lblNome.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNome.setForeground(new Color(80, 80, 80));
        lblNome.setBounds(250, 15, 150, 18);
        cartaoForm.add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(250, 35, 200, 30);
        txtNome.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNome.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtNome);

        JLabel lblApelido = new JLabel("Apelido");
        lblApelido.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblApelido.setForeground(new Color(80, 80, 80));
        lblApelido.setBounds(480, 15, 150, 18);
        cartaoForm.add(lblApelido);

        txtApelido = new JTextField();
        txtApelido.setBounds(480, 35, 240, 30);
        txtApelido.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtApelido.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtApelido);

        JLabel lblSenha = new JLabel("Senha Gerada");
        lblSenha.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSenha.setForeground(new Color(80, 80, 80));
        lblSenha.setBounds(20, 80, 150, 18);
        cartaoForm.add(lblSenha);

        txtSenha = new JTextField();
        txtSenha.setEditable(false);
        txtSenha.setBackground(new Color(245, 245, 245));
        txtSenha.setBounds(20, 100, 200, 30);
        txtSenha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSenha.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtSenha);

        JButton btnGerarSenha = new JButton("Gerar Senha");
        btnGerarSenha.setBounds(250, 100, 150, 30);
        btnGerarSenha.setBackground(Color.WHITE);
        btnGerarSenha.setForeground(COR_PRIMARIA);
        btnGerarSenha.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnGerarSenha.setFocusPainted(false);
        btnGerarSenha.setBorder(new LineBorder(COR_PRIMARIA));
        cartaoForm.add(btnGerarSenha);

        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(20, 145, 120, 32);
        btnCadastrar.setBackground(COR_ACAO);
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCadastrar.setFocusPainted(false);
        btnCadastrar.setBorderPainted(false);
        cartaoForm.add(btnCadastrar);

        JButton btnListar = new JButton("Listar");
        btnListar.setBounds(155, 145, 100, 32);
        btnListar.setBackground(Color.WHITE);
        btnListar.setForeground(COR_PRIMARIA);
        btnListar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnListar.setFocusPainted(false);
        btnListar.setBorder(new LineBorder(COR_PRIMARIA));
        cartaoForm.add(btnListar);

        JButton btnRemover = new JButton("Remover");
        btnRemover.setBounds(270, 145, 120, 32);
        btnRemover.setBackground(new Color(211, 47, 47));
        btnRemover.setForeground(Color.WHITE);
        btnRemover.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRemover.setFocusPainted(false);
        btnRemover.setBorderPainted(false);
        cartaoForm.add(btnRemover);

        JLabel lblTabela = new JLabel("Usuários Cadastrados");
        lblTabela.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTabela.setForeground(COR_PRIMARIA);
        lblTabela.setBounds(20, 285, 300, 20);
        contentPane.add(lblTabela);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 310, 740, 260);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(scrollPane);

        tblUsuarios = new JTable();
        tblUsuarios.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Nome", "Apelido", "Nível de Acesso", "Username" }
        ));
        tblUsuarios.setRowHeight(26);
        tblUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblUsuarios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblUsuarios.getTableHeader().setBackground(new Color(240, 241, 243));
        tblUsuarios.getTableHeader().setForeground(COR_PRIMARIA);
        scrollPane.setViewportView(tblUsuarios);

        carregarTabela();

        
        btnGerarSenha.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtNome.getText().trim().isEmpty() || txtApelido.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(TelaCadastro.this, "Preencha nome e apelido!");
                    return;
                }
                String primeiraLetra = txtNome.getText().trim().substring(0, 1).toUpperCase();
                txtSenha.setText(primeiraLetra + txtApelido.getText().trim() + "321");
            }
        });

        
        btnCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = txtNome.getText().trim();
                String apelido = txtApelido.getText().trim();
                String senha = txtSenha.getText().trim();
                String perfil = (String) cmbPerfil.getSelectedItem();
                String username = (nome + apelido).toLowerCase();
                int idPerfil = buscarIdPerfil(perfil);

                if (nome.isEmpty() || apelido.isEmpty() || senha.isEmpty()) {
                    JOptionPane.showMessageDialog(TelaCadastro.this, "Preencha todos os campos e gere a senha!");
                    return;
                }

                try {
                    UtilizadorController controller = new UtilizadorController();
                    boolean sucesso = controller.cadastrarUtilizador(0, nome, apelido, senha, idPerfil, perfil, username);
                    
                    if (sucesso) {
                        
                        arquivoService.salvarSenha(nome + " " + apelido, username, senha, perfil);
                        
                        // registar log
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("CADASTRO_USUARIO", 
                            "Usuário '" + username + "' (Perfil: " + perfil + ") cadastrado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaCadastro.this, 
                            "Usuário cadastrado com sucesso!\n\n" +
                            "Username: " + username + "\n" +
                            "Senha: " + senha + "\n\n" +
                            "Arquivo: senhas_usuarios/" + username + ".txt");
                        limparCampos();
                        carregarTabela();
                    } else {
                        JOptionPane.showMessageDialog(TelaCadastro.this, "Erro ao cadastrar usuário!");
                    }
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaCadastro.this, "Erro: " + ex.getMessage());
                }
            }
        });

        
        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                carregarTabela();
            }
        });

       
        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblUsuarios.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaCadastro.this, "Selecione um usuário!");
                    return;
                }
                int id = (int) tblUsuarios.getValueAt(linha, 0);
                String username = (String) tblUsuarios.getValueAt(linha, 4);
                int confirm = JOptionPane.showConfirmDialog(TelaCadastro.this, 
                    "Tem certeza que quer remover o usuário '" + username + "'?", 
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        UtilizadorController controller = new UtilizadorController();
                        if (controller.removerUtilizador(id)) {
                            // REGISTAR LOG
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO_USUARIO", 
                                "Usuário '" + username + "' removido",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaCadastro.this, "Removido com sucesso!");
                            carregarTabela();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaCadastro.this, "Erro: " + ex.getMessage());
                    }
                }
            }
        });
    }

    private void carregarPerfis() {
        cmbPerfil.removeAllItems();
        cmbPerfil.addItem("ADMINISTRADOR");
        cmbPerfil.addItem("SUPER-OPERADOR");
        cmbPerfil.addItem("OPERADOR");
        cmbPerfil.addItem("AUDITOR");
    }

    private int buscarIdPerfil(String nomePerfil) {
        if (nomePerfil.equals("ADMINISTRADOR")) return 3;
        if (nomePerfil.equals("SUPER-OPERADOR")) return 2;
        if (nomePerfil.equals("OPERADOR")) return 1;
        if (nomePerfil.equals("AUDITOR")) return 4;
        return -1;
    }

    private void carregarTabela() {
        DefaultTableModel model = (DefaultTableModel) tblUsuarios.getModel();
        model.setRowCount(0);
        
        try {
            UtilizadorController controller = new UtilizadorController();
            ArrayList<Utilizador> lista = controller.listarUtilizadores();
            
            for (Utilizador u : lista) {
                model.addRow(new Object[]{
                    u.getIdUser(),
                    u.getNome(),
                    u.getApelido(),
                    u.getNomePerfil(),
                    u.getUsername()
                });
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + e.getMessage());
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtApelido.setText("");
        txtSenha.setText("");
    }
}