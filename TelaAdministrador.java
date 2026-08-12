package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;
import javax.swing.UIManager;

import controller.FornecedorController;
import controller.ProdutoController;
import controller.VendedorController;
import controller.VendaController;
import controller.UtilizadorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Fornecedor;
import model.Produto;
import model.Vendedor;
import model.Utilizador;
import model.Venda;
import model.VendaProduto;
import model.Sessao;
import service.ArquivoSenhaService;

public class TelaAdministrador extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_FUNDO = new Color(245, 246, 248);
    private static final Color COR_BORDA = new Color(210, 210, 210);
    private static final Color COR_TEXTO_LABEL = new Color(80, 80, 80);
    private ArquivoSenhaService arquivoService;
    private LogController logController;

    private JPanel contentPane;

    // Usuários
    private JTextField txtUserNome;
    private JTextField txtUserApelido;
    private JTextField txtUserSenha;
    private JComboBox<String> cmbUserPerfil;
    private JTable tblUtilizadores;

    // Fornecedores
    private JTextField txtFornecedorNome;
    private JTextField txtFornecedorCodigo;
    private JTextField txtFornecedorContacto;
    private JTable tblFornecedores;

    // Produtos
    private JTextField txtProdutoNome;
    private JTextField txtProdutoCodigo;
    private JTextField txtProdutoPreco;
    private JTextField txtProdutoUnidade;
    private JComboBox<String> cmbProdutoFornecedor;
    private JTable tblProdutos;
    private ArrayList<Fornecedor> listaFornecedoresProduto;

    // Vendas
    private JComboBox<String> cmbVendaProduto;
    private JTextField txtVendaQuantidade;
    private JTextField txtVendaPreco;
    private JTextField txtVendaVendedor;
    private JTable tblVendas;
    private ArrayList<Produto> listaProdutosVenda;

    public TelaAdministrador() {
        setTitle("Painel Administrativo");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 950, 650);
        setLocationRelativeTo(null);
        
        arquivoService = new ArquivoSenhaService();
        logController = new LogController();

        contentPane = new JPanel();
        contentPane.setBackground(COR_FUNDO);
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Cabeçalho
        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(COR_PRIMARIA);
        painelTopo.setBounds(0, 0, 950, 60);
        painelTopo.setLayout(null);
        contentPane.add(painelTopo);

        JLabel lblTitulo = new JLabel("PAINEL ADMINISTRATIVO");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 17, 400, 26);
        painelTopo.add(lblTitulo);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(830, 15, 100, 30);
        btnVoltar.setBackground(COR_ACAO);
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        painelTopo.add(btnVoltar);

        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        // Abas
        UIManager.put("TabbedPane.selected", Color.WHITE);
        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(20, 80, 900, 540);
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabbedPane.setBackground(Color.WHITE);
        contentPane.add(tabbedPane);

        tabbedPane.addTab("Usuários", criarPainelUsuarios());
        tabbedPane.addTab("Fornecedores", criarPainelFornecedores());
        tabbedPane.addTab("Produtos", criarPainelProdutos());
        tabbedPane.addTab("Vendas", criarPainelVendas());
    }

    private JPanel criarPainelUsuarios() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);

        JLabel lblPerfil = criarLabel("Perfil", 20, 15);
        panel.add(lblPerfil);
        cmbUserPerfil = new JComboBox<>();
        cmbUserPerfil.setBounds(20, 35, 180, 30);
        cmbUserPerfil.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(cmbUserPerfil);
        carregarPerfis();

        JLabel lblNome = criarLabel("Nome", 220, 15);
        panel.add(lblNome);
        txtUserNome = criarCampo(220, 35, 180);
        panel.add(txtUserNome);

        JLabel lblApelido = criarLabel("Apelido", 420, 15);
        panel.add(lblApelido);
        txtUserApelido = criarCampo(420, 35, 180);
        panel.add(txtUserApelido);

        JLabel lblSenha = criarLabel("Senha", 620, 15);
        panel.add(lblSenha);
        txtUserSenha = criarCampo(620, 35, 150);
        txtUserSenha.setEditable(false);
        txtUserSenha.setBackground(new Color(245, 245, 245));
        panel.add(txtUserSenha);

        JButton btnGerarSenha = criarBotaoSecundario("Gerar Senha", 20, 80, 140);
        panel.add(btnGerarSenha);

        JButton btnCadastrarUser = criarBotaoPrimario("Cadastrar", 180, 80, 120);
        panel.add(btnCadastrarUser);

        JButton btnResetSenha = criarBotaoSecundario("Reset Senha", 310, 80, 130);
        panel.add(btnResetSenha);

        JButton btnListarUsers = criarBotaoSecundario("Listar", 450, 80, 100);
        panel.add(btnListarUsers);

        JButton btnRemoverUser = criarBotaoPerigo("Remover", 560, 80, 120);
        panel.add(btnRemoverUser);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 130, 850, 340);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        panel.add(scrollPane);

        tblUtilizadores = criarTabela(new String[] { "ID", "Nome", "Apelido", "Perfil", "Username" });
        scrollPane.setViewportView(tblUtilizadores);

        carregarTabelaUsuarios();

        btnGerarSenha.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtUserNome.getText().trim().isEmpty() || txtUserApelido.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Preencha nome e apelido!");
                    return;
                }
                String primeiraLetra = txtUserNome.getText().trim().substring(0, 1).toUpperCase();
                txtUserSenha.setText(primeiraLetra + txtUserApelido.getText().trim() + "321");
            }
        });

        btnCadastrarUser.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtUserSenha.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "clique no botao gerar senha!");
                    return;
                }
                
                String nome = txtUserNome.getText().trim();
                String apelido = txtUserApelido.getText().trim();
                String senha = txtUserSenha.getText().trim();
                String nomePerfil = (String) cmbUserPerfil.getSelectedItem();
                String username = (nome + apelido).toLowerCase();
                int idPerfil = buscarIdPerfil(nomePerfil);

                try {
                    UtilizadorController controller = new UtilizadorController();
                    boolean sucesso = controller.cadastrarUtilizador(0, nome, apelido, senha, idPerfil, nomePerfil, username);
                    
                    if (sucesso) {
                        // SALVAR SENHA
                        arquivoService.salvarSenha(nome + " " + apelido, username, senha, nomePerfil);
                        
                        // REGISTAR LOG
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("CADASTRO_USUARIO", 
                            "Usuário '" + username + "' (Perfil: " + nomePerfil + ") cadastrado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaAdministrador.this, 
                            "Usuário cadastrado!\n\nUsername: " + username + "\nSenha: " + senha);
                        limparCamposUser();
                        carregarTabelaUsuarios();
                    } else {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro ao cadastrar!");
                    }
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                }
            }
        });

        btnListarUsers.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                carregarTabelaUsuarios();
            }
        });

        btnRemoverUser.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblUtilizadores.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um utilizador!");
                    return;
                }
                int id = (int) tblUtilizadores.getValueAt(linha, 0);
                String username = (String) tblUtilizadores.getValueAt(linha, 4);
                int confirm = JOptionPane.showConfirmDialog(TelaAdministrador.this, 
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
                            
                            JOptionPane.showMessageDialog(TelaAdministrador.this, "Removido com sucesso!");
                            carregarTabelaUsuarios();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                    }
                }
            }
        });

        btnResetSenha.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaResetSenha().setVisible(true);
            }
        });

        return panel;
    }

    private JPanel criarPainelFornecedores() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);

        JLabel lblNome = criarLabel("Nome", 20, 15);
        panel.add(lblNome);
        txtFornecedorNome = criarCampo(20, 35, 250);
        panel.add(txtFornecedorNome);

        JLabel lblCodigo = criarLabel("Código", 290, 15);
        panel.add(lblCodigo);
        txtFornecedorCodigo = criarCampo(290, 35, 150);
        panel.add(txtFornecedorCodigo);

        JLabel lblContacto = criarLabel("Contacto", 460, 15);
        panel.add(lblContacto);
        txtFornecedorContacto = criarCampo(460, 35, 180);
        panel.add(txtFornecedorContacto);

        JButton btnRegistar = criarBotaoPrimario("Registar", 20, 80, 120);
        panel.add(btnRegistar);

        JButton btnEditar = criarBotaoSecundario("Editar", 150, 80, 120);
        panel.add(btnEditar);

        JButton btnRemover = criarBotaoPerigo("Remover", 280, 80, 120);
        panel.add(btnRemover);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 130, 850, 340);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        panel.add(scrollPane);

        tblFornecedores = criarTabela(new String[] { "ID", "Nome", "Código", "Contacto" });
        scrollPane.setViewportView(tblFornecedores);

        carregarTabelaFornecedores();

        btnRegistar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!validarCamposFornecedor()) return;
                try {
                    int codigo = Integer.parseInt(txtFornecedorCodigo.getText().trim());

                    FornecedorController controller = new FornecedorController();
                    boolean sucesso = controller.cadastrarFornecedor(0, txtFornecedorNome.getText().trim(), codigo, txtFornecedorContacto.getText().trim());
                    
                    if (sucesso) {
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("CADASTRO_FORNECEDOR", 
                            "Fornecedor '" + txtFornecedorNome.getText().trim() + "' cadastrado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Fornecedor registado com sucesso!");
                        limparCamposFornecedor();
                        carregarTabelaFornecedores();
                    } else {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro ao registar!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Código deve ser número!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                }
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblFornecedores.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um fornecedor!");
                    return;
                }
                if (!validarCamposFornecedor()) return;
                try {
                    int id = (int) tblFornecedores.getValueAt(linha, 0);
                    int codigo = Integer.parseInt(txtFornecedorCodigo.getText().trim());

                    FornecedorController controller = new FornecedorController();
                    boolean sucesso = controller.alterarFornecedor(id, txtFornecedorNome.getText().trim(), codigo, txtFornecedorContacto.getText().trim());
                    
                    if (sucesso) {
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("EDICAO_FORNECEDOR", 
                            "Fornecedor ID " + id + " editado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Fornecedor editado com sucesso!");
                        limparCamposFornecedor();
                        carregarTabelaFornecedores();
                    } else {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro ao editar!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "ID e Código devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                }
            }
        });

        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblFornecedores.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um fornecedor!");
                    return;
                }
                int id = (int) tblFornecedores.getValueAt(linha, 0);
                int confirm = JOptionPane.showConfirmDialog(TelaAdministrador.this, "Tem certeza que quer remover?");
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        FornecedorController controller = new FornecedorController();
                        if (controller.removerFornecedor(id)) {
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO_FORNECEDOR", 
                                "Fornecedor ID " + id + " removido",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaAdministrador.this, "Fornecedor removido com sucesso!");
                            limparCamposFornecedor();
                            carregarTabelaFornecedores();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                    }
                }
            }
        });

        return panel;
    }

    private JPanel criarPainelProdutos() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);

        JLabel lblNome = criarLabel("Nome", 20, 15);
        panel.add(lblNome);
        txtProdutoNome = criarCampo(20, 35, 220);
        panel.add(txtProdutoNome);

        JLabel lblCodigo = criarLabel("Código", 260, 15);
        panel.add(lblCodigo);
        txtProdutoCodigo = criarCampo(260, 35, 130);
        panel.add(txtProdutoCodigo);

        JLabel lblPreco = criarLabel("Preço", 410, 15);
        panel.add(lblPreco);
        txtProdutoPreco = criarCampo(410, 35, 130);
        panel.add(txtProdutoPreco);

        JLabel lblUnidade = criarLabel("Unidade", 560, 15);
        panel.add(lblUnidade);
        txtProdutoUnidade = criarCampo(560, 35, 130);
        panel.add(txtProdutoUnidade);

        JLabel lblFornecedor = criarLabel("Fornecedor", 710, 15);
        panel.add(lblFornecedor);
        cmbProdutoFornecedor = new JComboBox<>();
        cmbProdutoFornecedor.setBounds(710, 35, 150, 30);
        cmbProdutoFornecedor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(cmbProdutoFornecedor);

        JButton btnRegistar = criarBotaoPrimario("Registar", 20, 80, 120);
        panel.add(btnRegistar);

        JButton btnEditar = criarBotaoSecundario("Editar", 150, 80, 120);
        panel.add(btnEditar);

        JButton btnRemover = criarBotaoPerigo("Remover", 280, 80, 120);
        panel.add(btnRemover);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 130, 850, 340);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        panel.add(scrollPane);

        tblProdutos = criarTabela(new String[] { "ID", "Nome", "Código", "Preço", "Unidade", "Fornecedor" });
        scrollPane.setViewportView(tblProdutos);

        carregarFornecedoresProduto();
        carregarTabelaProdutos();

        btnRegistar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!validarCamposProduto()) return;
                try {
                    int codigo = Integer.parseInt(txtProdutoCodigo.getText().trim());
                    double preco = Double.parseDouble(txtProdutoPreco.getText().trim());
                    int index = cmbProdutoFornecedor.getSelectedIndex();
                    
                    if (index < 0 || index >= listaFornecedoresProduto.size()) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um fornecedor!");
                        return;
                    }
                    
                    Fornecedor fornecedor = listaFornecedoresProduto.get(index);
                    
                    ProdutoController controller = new ProdutoController();
                    boolean sucesso = controller.cadastrarProduto(0, txtProdutoNome.getText().trim(), 
                        codigo, preco, txtProdutoUnidade.getText().trim(), fornecedor);
                    
                    if (sucesso) {
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("CADASTRO_PRODUTO", 
                            "Produto '" + txtProdutoNome.getText().trim() + "' cadastrado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Produto registado com sucesso!");
                        limparCamposProduto();
                        carregarTabelaProdutos();
                    } else {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro ao registar!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Código e Preço devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                }
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblProdutos.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um produto!");
                    return;
                }
                if (!validarCamposProduto()) return;
                try {
                    int id = (int) tblProdutos.getValueAt(linha, 0);
                    int codigo = Integer.parseInt(txtProdutoCodigo.getText().trim());
                    double preco = Double.parseDouble(txtProdutoPreco.getText().trim());
                    int index = cmbProdutoFornecedor.getSelectedIndex();
                    
                    if (index < 0 || index >= listaFornecedoresProduto.size()) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um fornecedor!");
                        return;
                    }
                    
                    Fornecedor fornecedor = listaFornecedoresProduto.get(index);
                    
                    ProdutoController controller = new ProdutoController();
                    boolean sucesso = controller.alterarProduto(id, txtProdutoNome.getText().trim(), 
                        codigo, preco, txtProdutoUnidade.getText().trim(), fornecedor);
                    
                    if (sucesso) {
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("EDICAO_PRODUTO", 
                            "Produto ID " + id + " editado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Produto editado com sucesso!");
                        limparCamposProduto();
                        carregarTabelaProdutos();
                    } else {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro ao editar!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Código e Preço devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                }
            }
        });

        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblProdutos.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um produto!");
                    return;
                }
                int id = (int) tblProdutos.getValueAt(linha, 0);
                String nome = (String) tblProdutos.getValueAt(linha, 1);
                int confirm = JOptionPane.showConfirmDialog(TelaAdministrador.this, 
                    "Tem certeza que quer remover o produto '" + nome + "'?", 
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        ProdutoController controller = new ProdutoController();
                        if (controller.removerProduto(id)) {
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO_PRODUTO", 
                                "Produto '" + nome + "' (ID " + id + ") removido",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaAdministrador.this, "Produto removido com sucesso!");
                            limparCamposProduto();
                            carregarTabelaProdutos();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                    }
                }
            }
        });

        return panel;
    }

    private JPanel criarPainelVendas() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);

        JLabel lblProduto = criarLabel("Produto", 20, 15);
        panel.add(lblProduto);
        cmbVendaProduto = new JComboBox<>();
        cmbVendaProduto.setBounds(20, 35, 200, 30);
        cmbVendaProduto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(cmbVendaProduto);

        JLabel lblQuantidade = criarLabel("Quantidade", 240, 15);
        panel.add(lblQuantidade);
        txtVendaQuantidade = criarCampo(240, 35, 140);
        panel.add(txtVendaQuantidade);

        JLabel lblPreco = criarLabel("Preço Unit.", 400, 15);
        panel.add(lblPreco);
        txtVendaPreco = criarCampo(400, 35, 140);
        panel.add(txtVendaPreco);

        JLabel lblVendedor = criarLabel("Vendedor (Código)", 20, 80);
        panel.add(lblVendedor);
        txtVendaVendedor = criarCampo(20, 100, 160);
        panel.add(txtVendaVendedor);

        JButton btnRegistar = criarBotaoPrimario("Registar Venda", 200, 95, 150);
        panel.add(btnRegistar);

        JButton btnListar = criarBotaoSecundario("Listar Vendas", 365, 95, 140);
        panel.add(btnListar);

        JButton btnRemover = criarBotaoPerigo("Remover", 520, 95, 140);
        panel.add(btnRemover);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 145, 850, 325);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        panel.add(scrollPane);

        tblVendas = criarTabela(new String[] { "ID", "Vendedor", "Produto", "Qtd", "Preço", "Data" });
        scrollPane.setViewportView(tblVendas);

        carregarComboBoxesVenda();
        carregarTabelaVendas();

    
        btnRegistar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!validarCamposVenda()) return;
                try {
                    int indexProduto = cmbVendaProduto.getSelectedIndex();
                    int quantidade = Integer.parseInt(txtVendaQuantidade.getText().trim());
                    double preco = Double.parseDouble(txtVendaPreco.getText().trim());
                    int codigoVendedor = Integer.parseInt(txtVendaVendedor.getText().trim());

                    
                    VendedorController vendedorController = new VendedorController();
                    if (!vendedorController.existeVendedor(codigoVendedor)) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Código de vendedor não encontrado!");
                        return;
                    }

                    if (indexProduto < 0 || indexProduto >= listaProdutosVenda.size()) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione um produto!");
                        return;
                    }

                    Produto produto = listaProdutosVenda.get(indexProduto);
                    Vendedor vendedor = vendedorController.buscarVendedorPorCodigo(codigoVendedor);

                    
                    VendaProduto vp = new VendaProduto();
                    vp.setIdProduto(produto.getIdProduto());  
                    vp.setPrecoUnitario(preco);
                    vp.setQuantidade(quantidade);
                    
                    ArrayList<VendaProduto> itens = new ArrayList<>();
                    itens.add(vp);

                    double total = preco * quantidade;
                    double comissao = total * 0.05;

                    
                    int idCliente = 1;  
                    
                    
                    VendaController controller = new VendaController();
                    boolean sucesso = controller.cadastrarVenda(0, new Date(), comissao, 
                        vendedor, idCliente, itens);
                    
                    if (sucesso) {
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("VENDA", 
                            "Venda registada - Produto: " + produto.getNome() + 
                            ", Qtd: " + quantidade + ", Vendedor: " + vendedor.getNome(),
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Venda registada com sucesso!");
                        limparCamposVenda();
                        carregarTabelaVendas();
                        carregarComboBoxesVenda();
                    } else {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro ao registar venda!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, 
                        "Quantidade, Preço e Vendedor devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        });

        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                carregarTabelaVendas();
            }
        });

        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblVendas.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaAdministrador.this, "Selecione uma venda!");
                    return;
                }
                int id = (int) tblVendas.getValueAt(linha, 0);
                int confirm = JOptionPane.showConfirmDialog(TelaAdministrador.this, "Tem certeza que quer remover?");
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        VendaController controller = new VendaController();
                        if (controller.removerVenda(id)) {
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO_VENDA", 
                                "Venda #" + id + " removida",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaAdministrador.this, "Venda removida com sucesso!");
                            carregarTabelaVendas();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaAdministrador.this, "Erro: " + ex.getMessage());
                    }
                }
            }
        });

        return panel;
    }

    

    private JLabel criarLabel(String texto, int x, int y) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setForeground(COR_TEXTO_LABEL);
        label.setBounds(x, y, 150, 18);
        return label;
    }

    private JTextField criarCampo(int x, int y, int largura) {
        JTextField campo = new JTextField();
        campo.setBounds(x, y, largura, 30);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBorder(new LineBorder(COR_BORDA));
        return campo;
    }

    private JButton criarBotaoPrimario(String texto, int x, int y, int largura) {
        JButton btn = new JButton(texto);
        btn.setBounds(x, y, largura, 32);
        btn.setBackground(COR_ACAO);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        return btn;
    }

    private JButton criarBotaoSecundario(String texto, int x, int y, int largura) {
        JButton btn = new JButton(texto);
        btn.setBounds(x, y, largura, 32);
        btn.setBackground(Color.WHITE);
        btn.setForeground(COR_PRIMARIA);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(COR_PRIMARIA));
        return btn;
    }

    private JButton criarBotaoPerigo(String texto, int x, int y, int largura) {
        JButton btn = new JButton(texto);
        btn.setBounds(x, y, largura, 32);
        btn.setBackground(new Color(211, 47, 47));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        return btn;
    }

    private JTable criarTabela(String[] colunas) {
        JTable tabela = new JTable();
        tabela.setModel(new DefaultTableModel(new Object[][] {}, colunas));
        tabela.setRowHeight(26);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setGridColor(new Color(230, 230, 230));
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabela.getTableHeader().setBackground(new Color(240, 241, 243));
        tabela.getTableHeader().setForeground(COR_PRIMARIA);
        return tabela;
    }

    

    private void carregarPerfis() {
        cmbUserPerfil.removeAllItems();
        cmbUserPerfil.addItem("ADMINISTRADOR");
        cmbUserPerfil.addItem("SUPER-OPERADOR");
        cmbUserPerfil.addItem("OPERADOR");
        cmbUserPerfil.addItem("AUDITOR");
    }

    private int buscarIdPerfil(String nomePerfil) {
        if (nomePerfil.equals("ADMINISTRADOR")) return 3;
        if (nomePerfil.equals("SUPER-OPERADOR")) return 2;
        if (nomePerfil.equals("OPERADOR")) return 1;
        if (nomePerfil.equals("AUDITOR")) return 4;
        return -1;
    }

    private void carregarTabelaUsuarios() {
        DefaultTableModel model = (DefaultTableModel) tblUtilizadores.getModel();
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

    private void limparCamposUser() {
        txtUserNome.setText("");
        txtUserApelido.setText("");
        txtUserSenha.setText("");
    }

    

    private boolean validarCamposFornecedor() {
        if (txtFornecedorNome.getText().trim().isEmpty() || 
            txtFornecedorCodigo.getText().trim().isEmpty() || 
            txtFornecedorContacto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }
        return true;
    }

    private void carregarTabelaFornecedores() {
        DefaultTableModel model = (DefaultTableModel) tblFornecedores.getModel();
        model.setRowCount(0);
        
        try {
            FornecedorController controller = new FornecedorController();
            ArrayList<Fornecedor> lista = controller.listarFornecedores();
            
            for (Fornecedor f : lista) {
                model.addRow(new Object[]{
                    f.getIdFornecedor(),
                    f.getNome(),
                    f.getCodigoFornecedor(),
                    f.getContacto()
                });
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + e.getMessage());
        }
    }

    private void limparCamposFornecedor() {
        txtFornecedorNome.setText("");
        txtFornecedorCodigo.setText("");
        txtFornecedorContacto.setText("");
    }

    

    private boolean validarCamposProduto() {
        if (txtProdutoNome.getText().trim().isEmpty() || 
            txtProdutoCodigo.getText().trim().isEmpty() || 
            txtProdutoPreco.getText().trim().isEmpty() || 
            txtProdutoUnidade.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }
        if (cmbProdutoFornecedor.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "Cadastre um fornecedor primeiro!");
            return false;
        }
        return true;
    }

    private void carregarFornecedoresProduto() {
        cmbProdutoFornecedor.removeAllItems();
        try {
            FornecedorController controller = new FornecedorController();
            listaFornecedoresProduto = controller.listarFornecedores();
            
            for (Fornecedor f : listaFornecedoresProduto) {
                cmbProdutoFornecedor.addItem(f.getNome());
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar fornecedores: " + e.getMessage());
        }
    }

    private void carregarTabelaProdutos() {
        DefaultTableModel model = (DefaultTableModel) tblProdutos.getModel();
        model.setRowCount(0);
        
        try {
            ProdutoController controller = new ProdutoController();
            ArrayList<Produto> lista = controller.listarProdutos();
            
            for (Produto p : lista) {
                model.addRow(new Object[]{
                    p.getIdProduto(),
                    p.getNome(),
                    p.getCodigoProduto(),
                    p.getPrecoUnitario(),
                    p.getUnidadeMedida(),
                    p.getFornecedor().getNome()
                });
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + e.getMessage());
        }
    }

    private void limparCamposProduto() {
        txtProdutoNome.setText("");
        txtProdutoCodigo.setText("");
        txtProdutoPreco.setText("");
        txtProdutoUnidade.setText("");
    }

    // ===== MÉTODOS VENDAS =====

    private boolean validarCamposVenda() {
        if (cmbVendaProduto.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "Cadastre produtos primeiro!");
            return false;
        }
        if (txtVendaQuantidade.getText().trim().isEmpty() || 
            txtVendaPreco.getText().trim().isEmpty() || 
            txtVendaVendedor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }
        return true;
    }

    private void carregarComboBoxesVenda() {
        cmbVendaProduto.removeAllItems();
        
        try {
            ProdutoController controller = new ProdutoController();
            listaProdutosVenda = controller.listarProdutos();
            for (Produto p : listaProdutosVenda) {
                cmbVendaProduto.addItem(p.getNome());
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produtos: " + e.getMessage());
        }
    }

    private void carregarTabelaVendas() {
        DefaultTableModel model = (DefaultTableModel) tblVendas.getModel();
        model.setRowCount(0);
        
        try {
            VendaController controller = new VendaController();
            ArrayList<Venda> lista = controller.listarVendas();
            
            for (Venda v : lista) {
                String nomeVendedor = v.getVendedor() != null ? v.getVendedor().getNome() : "";
                String nomeProduto = v.getItens() != null && !v.getItens().isEmpty() ? 
                    v.getItens().get(0).getProduto().getNome() : "";
                model.addRow(new Object[]{
                    v.getIdVenda(),
                    nomeVendedor,
                    nomeProduto,
                    v.getItens() != null ? v.getItens().size() : 0,
                    v.getTotal(),
                    v.getDataVenda()
                });
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + e.getMessage());
        }
    }

    private void limparCamposVenda() {
        txtVendaQuantidade.setText("");
        txtVendaPreco.setText("");
        txtVendaVendedor.setText("");
    }
}