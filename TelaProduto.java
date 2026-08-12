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
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;

import controller.ProdutoController;
import controller.FornecedorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Produto;
import model.Fornecedor;
import model.Sessao;
import model.Utilizador;

public class TelaProduto extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_FUNDO = new Color(245, 246, 248);
    private static final Color COR_BORDA = new Color(210, 210, 210);

    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtCodigo;
    private JTextField txtPreco;
    private JTextField txtUnidade;
    private JComboBox<String> cmbFornecedor;
    private JTable tblProdutos;

    private ArrayList<Fornecedor> listaFornecedores;
    private LogController logController;

    public TelaProduto() {
        logController = new LogController();
        
        setTitle("Gestão de Produtos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 760, 560);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(COR_FUNDO);
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(COR_PRIMARIA);
        painelTopo.setBounds(0, 0, 760, 60);
        painelTopo.setLayout(null);
        contentPane.add(painelTopo);

        JLabel lblTitulo = new JLabel("Gestão de Produtos");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 15, 300, 30);
        painelTopo.add(lblTitulo);

        JPanel cartaoForm = new JPanel();
        cartaoForm.setBackground(Color.WHITE);
        cartaoForm.setBounds(20, 80, 700, 200);
        cartaoForm.setLayout(null);
        cartaoForm.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(cartaoForm);

        JLabel lblId = new JLabel("ID");
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblId.setForeground(new Color(80, 80, 80));
        lblId.setBounds(20, 15, 80, 18);
        cartaoForm.add(lblId);

        txtId = new JTextField();
        txtId.setEditable(false);
        txtId.setBackground(new Color(245, 245, 245));
        txtId.setBounds(20, 35, 80, 30);
        txtId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtId.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtId);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNome.setForeground(new Color(80, 80, 80));
        lblNome.setBounds(120, 15, 150, 18);
        cartaoForm.add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(120, 35, 220, 30);
        txtNome.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNome.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtNome);

        JLabel lblCodigo = new JLabel("Código");
        lblCodigo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblCodigo.setForeground(new Color(80, 80, 80));
        lblCodigo.setBounds(360, 15, 150, 18);
        cartaoForm.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(360, 35, 140, 30);
        txtCodigo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCodigo.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtCodigo);

        JLabel lblPreco = new JLabel("Preço");
        lblPreco.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPreco.setForeground(new Color(80, 80, 80));
        lblPreco.setBounds(520, 15, 150, 18);
        cartaoForm.add(lblPreco);

        txtPreco = new JTextField();
        txtPreco.setBounds(520, 35, 160, 30);
        txtPreco.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPreco.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtPreco);

        JLabel lblUnidade = new JLabel("Unidade");
        lblUnidade.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblUnidade.setForeground(new Color(80, 80, 80));
        lblUnidade.setBounds(20, 80, 150, 18);
        cartaoForm.add(lblUnidade);

        txtUnidade = new JTextField();
        txtUnidade.setBounds(20, 100, 180, 30);
        txtUnidade.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtUnidade.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtUnidade);

        JLabel lblFornecedor = new JLabel("Fornecedor");
        lblFornecedor.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblFornecedor.setForeground(new Color(80, 80, 80));
        lblFornecedor.setBounds(220, 80, 150, 18);
        cartaoForm.add(lblFornecedor);

        cmbFornecedor = new JComboBox<>();
        cmbFornecedor.setBounds(220, 100, 300, 30);
        cmbFornecedor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cartaoForm.add(cmbFornecedor);

        JButton btnRegistar = new JButton("Registar");
        btnRegistar.setBounds(20, 150, 120, 32);
        btnRegistar.setBackground(COR_ACAO);
        btnRegistar.setForeground(Color.WHITE);
        btnRegistar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRegistar.setFocusPainted(false);
        btnRegistar.setBorderPainted(false);
        cartaoForm.add(btnRegistar);

        JButton btnEditar = new JButton("Editar");
        btnEditar.setBounds(155, 150, 110, 32);
        btnEditar.setBackground(Color.WHITE);
        btnEditar.setForeground(COR_PRIMARIA);
        btnEditar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnEditar.setFocusPainted(false);
        btnEditar.setBorder(new LineBorder(COR_PRIMARIA));
        cartaoForm.add(btnEditar);

        JButton btnRemover = new JButton("Remover");
        btnRemover.setBounds(280, 150, 120, 32);
        btnRemover.setBackground(new Color(211, 47, 47));
        btnRemover.setForeground(Color.WHITE);
        btnRemover.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRemover.setFocusPainted(false);
        btnRemover.setBorderPainted(false);
        cartaoForm.add(btnRemover);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(580, 150, 100, 32);
        btnVoltar.setBackground(new Color(235, 235, 235));
        btnVoltar.setForeground(new Color(60, 60, 60));
        btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        cartaoForm.add(btnVoltar);

        JLabel lblTabela = new JLabel("Produtos Registados");
        lblTabela.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTabela.setForeground(COR_PRIMARIA);
        lblTabela.setBounds(20, 295, 300, 20);
        contentPane.add(lblTabela);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 320, 700, 190);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(scrollPane);

        tblProdutos = new JTable();
        tblProdutos.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Nome", "Código", "Preço", "Unidade", "Fornecedor" }
        ));
        tblProdutos.setRowHeight(26);
        tblProdutos.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblProdutos.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblProdutos.getTableHeader().setBackground(new Color(240, 241, 243));
        tblProdutos.getTableHeader().setForeground(COR_PRIMARIA);
        scrollPane.setViewportView(tblProdutos);

        carregarFornecedores();
        carregarTabela();

        tblProdutos.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                int linha = tblProdutos.getSelectedRow();
                if (linha == -1) return;
                txtId.setText(String.valueOf(tblProdutos.getValueAt(linha, 0)));
                txtNome.setText(String.valueOf(tblProdutos.getValueAt(linha, 1)));
                txtCodigo.setText(String.valueOf(tblProdutos.getValueAt(linha, 2)));
                txtPreco.setText(String.valueOf(tblProdutos.getValueAt(linha, 3)));
                txtUnidade.setText(String.valueOf(tblProdutos.getValueAt(linha, 4)));
                
                String nomeFornecedor = String.valueOf(tblProdutos.getValueAt(linha, 5));
                for (int i = 0; i < cmbFornecedor.getItemCount(); i++) {
                    if (cmbFornecedor.getItemAt(i).equals(nomeFornecedor)) {
                        cmbFornecedor.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });

        // ===== REGISTAR =====
        btnRegistar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!validarCampos()) return;
                try {
                    int codigo = Integer.parseInt(txtCodigo.getText().trim());
                    double preco = Double.parseDouble(txtPreco.getText().trim());
                    int index = cmbFornecedor.getSelectedIndex();
                    
                    if (index < 0 || index >= listaFornecedores.size()) {
                        JOptionPane.showMessageDialog(TelaProduto.this, "Selecione um fornecedor!");
                        return;
                    }
                    
                    Fornecedor fornecedor = listaFornecedores.get(index);
                    
                    ProdutoController controller = new ProdutoController();
                    boolean sucesso = controller.cadastrarProduto(0, txtNome.getText().trim(), 
                        codigo, preco, txtUnidade.getText().trim(), fornecedor);
                    
                    if (sucesso) {
                        // REGISTAR LOG
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("CADASTRO_PRODUTO", 
                            "Produto '" + txtNome.getText().trim() + "' cadastrado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaProduto.this, " Produto registado com sucesso!");
                        limparCampos();
                        carregarTabela();
                    } else {
                        JOptionPane.showMessageDialog(TelaProduto.this, "Erro ao registar produto!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaProduto.this, "Código e Preço devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaProduto.this, "Erro: " + ex.getMessage());
                }
            }
        });

        // ===== EDITAR =====
        btnEditar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblProdutos.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaProduto.this, "Selecione um produto!");
                    return;
                }
                if (!validarCampos()) return;
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    int codigo = Integer.parseInt(txtCodigo.getText().trim());
                    double preco = Double.parseDouble(txtPreco.getText().trim());
                    int index = cmbFornecedor.getSelectedIndex();
                    
                    if (index < 0 || index >= listaFornecedores.size()) {
                        JOptionPane.showMessageDialog(TelaProduto.this, "Selecione um fornecedor!");
                        return;
                    }
                    
                    Fornecedor fornecedor = listaFornecedores.get(index);
                    
                    ProdutoController controller = new ProdutoController();
                    boolean sucesso = controller.alterarProduto(id, txtNome.getText().trim(), 
                        codigo, preco, txtUnidade.getText().trim(), fornecedor);
                    
                    if (sucesso) {
                        // REGISTAR LOG
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("EDICAO_PRODUTO", 
                            "Produto ID " + id + " editado para '" + txtNome.getText().trim() + "'",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaProduto.this, "Produto editado com sucesso!");
                        limparCampos();
                        carregarTabela();
                    } else {
                        JOptionPane.showMessageDialog(TelaProduto.this, "Erro ao editar produto!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaProduto.this, "Código e Preço devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaProduto.this, "Erro: " + ex.getMessage());
                }
            }
        });

        // ===== REMOVER =====
        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblProdutos.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaProduto.this, "Selecione um produto!");
                    return;
                }
                int id = (int) tblProdutos.getValueAt(linha, 0);
                String nome = (String) tblProdutos.getValueAt(linha, 1);
                int confirm = JOptionPane.showConfirmDialog(TelaProduto.this, 
                    "Tem certeza que quer remover o produto '" + nome + "'?", 
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        ProdutoController controller = new ProdutoController();
                        if (controller.removerProduto(id)) {
                            // REGISTAR LOG
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO_PRODUTO", 
                                "Produto '" + nome + "' (ID " + id + ") removido",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaProduto.this, "Produto removido com sucesso!");
                            limparCampos();
                            carregarTabela();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaProduto.this, "Erro: " + ex.getMessage());
                    }
                }
            }
        });

        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty() || txtCodigo.getText().trim().isEmpty()
                || txtPreco.getText().trim().isEmpty() || txtUnidade.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }
        if (cmbFornecedor.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "Cadastre um fornecedor primeiro!");
            return false;
        }
        return true;
    }

    private void carregarFornecedores() {
        cmbFornecedor.removeAllItems();
        try {
            FornecedorController controller = new FornecedorController();
            listaFornecedores = controller.listarFornecedores();
            
            for (Fornecedor f : listaFornecedores) {
                cmbFornecedor.addItem(f.getNome());
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar fornecedores: " + e.getMessage());
        }
    }

    private void carregarTabela() {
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

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtCodigo.setText("");
        txtPreco.setText("");
        txtUnidade.setText("");
    }
}