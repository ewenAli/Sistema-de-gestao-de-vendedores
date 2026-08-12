package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import controller.VendaController;
import controller.VendedorController;
import controller.ProdutoController;
import controller.ClienteController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Venda;
import model.VendaProduto;
import model.Vendedor;
import model.Produto;

import model.Utilizador;
import model.Sessao;

public class TelaRegistoVenda extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_FUNDO = new Color(245, 246, 248);
    private static final Color COR_BORDA = new Color(210, 210, 210);

    private JPanel contentPane;
    private JTextField txtCliente;        // ← CAMPO DE TEXTO PARA CLIENTE
    private JComboBox<String> cmbProduto;
    private JTextField txtQuantidade;
    private JTextField txtPrecoUnitario;
    private JTextField txtVendedor;
    private JTable tblVendas;
    private ArrayList<Produto> listaProdutos;
    private Utilizador utilizador;
    private LogController logController;

    public TelaRegistoVenda(Utilizador utilizador) {
        this.utilizador = utilizador;
        logController = new LogController();
        
        setTitle("Gestão de Vendas");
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

        JLabel lblTitulo = new JLabel("Gestão de Vendas");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 15, 300, 30);
        painelTopo.add(lblTitulo);

        JPanel cartaoForm = new JPanel();
        cartaoForm.setBackground(Color.WHITE);
        cartaoForm.setBounds(20, 80, 700, 220);
        cartaoForm.setLayout(null);
        cartaoForm.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(cartaoForm);

        // ===== CLIENTE (CAMPO DE TEXTO) =====
        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblCliente.setForeground(new Color(80, 80, 80));
        lblCliente.setBounds(20, 15, 120, 18);
        cartaoForm.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(20, 35, 300, 30);
        txtCliente.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCliente.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtCliente);

        // ===== PRODUTO =====
        JLabel lblProduto = new JLabel("Produto");
        lblProduto.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblProduto.setForeground(new Color(80, 80, 80));
        lblProduto.setBounds(360, 15, 120, 18);
        cartaoForm.add(lblProduto);

        cmbProduto = new JComboBox<>();
        cmbProduto.setBounds(360, 35, 300, 30);
        cmbProduto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cartaoForm.add(cmbProduto);

        // ===== QUANTIDADE =====
        JLabel lblQuantidade = new JLabel("Quantidade");
        lblQuantidade.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblQuantidade.setForeground(new Color(80, 80, 80));
        lblQuantidade.setBounds(20, 80, 120, 18);
        cartaoForm.add(lblQuantidade);

        txtQuantidade = new JTextField();
        txtQuantidade.setBounds(20, 100, 140, 30);
        txtQuantidade.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtQuantidade.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtQuantidade);

        // ===== PREÇO =====
        JLabel lblPreco = new JLabel("Preço Unit.");
        lblPreco.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPreco.setForeground(new Color(80, 80, 80));
        lblPreco.setBounds(190, 80, 120, 18);
        cartaoForm.add(lblPreco);

        txtPrecoUnitario = new JTextField();
        txtPrecoUnitario.setBounds(190, 100, 140, 30);
        txtPrecoUnitario.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPrecoUnitario.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtPrecoUnitario);

        // ===== VENDEDOR =====
        JLabel lblVendedor = new JLabel("Vendedor (Código)");
        lblVendedor.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblVendedor.setForeground(new Color(80, 80, 80));
        lblVendedor.setBounds(360, 80, 150, 18);
        cartaoForm.add(lblVendedor);

        txtVendedor = new JTextField();
        txtVendedor.setBounds(360, 100, 140, 30);
        txtVendedor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtVendedor.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtVendedor);

        // ===== BOTÕES =====
        JButton btnRegistar = new JButton("Registar Venda");
        btnRegistar.setBounds(20, 155, 150, 32);
        btnRegistar.setBackground(COR_ACAO);
        btnRegistar.setForeground(Color.WHITE);
        btnRegistar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRegistar.setFocusPainted(false);
        btnRegistar.setBorderPainted(false);
        cartaoForm.add(btnRegistar);

        JButton btnListar = new JButton("Listar Vendas");
        btnListar.setBounds(185, 155, 140, 32);
        btnListar.setBackground(Color.WHITE);
        btnListar.setForeground(COR_PRIMARIA);
        btnListar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnListar.setFocusPainted(false);
        btnListar.setBorder(new LineBorder(COR_PRIMARIA));
        cartaoForm.add(btnListar);

        JButton btnRemover = new JButton("Remover Venda");
        btnRemover.setBounds(340, 155, 150, 32);
        btnRemover.setBackground(new Color(211, 47, 47));
        btnRemover.setForeground(Color.WHITE);
        btnRemover.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRemover.setFocusPainted(false);
        btnRemover.setBorderPainted(false);
        cartaoForm.add(btnRemover);

        String nivel = utilizador.getNomePerfil();
        if ("OPERADOR".equals(nivel)) {
            btnRemover.setEnabled(false);
        }

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(600, 155, 100, 32);
        btnVoltar.setBackground(new Color(235, 235, 235));
        btnVoltar.setForeground(new Color(60, 60, 60));
        btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        cartaoForm.add(btnVoltar);

        // ===== TABELA =====
        JLabel lblTabela = new JLabel("Vendas Registadas");
        lblTabela.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTabela.setForeground(COR_PRIMARIA);
        lblTabela.setBounds(20, 305, 300, 20);
        contentPane.add(lblTabela);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 330, 700, 180);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(scrollPane);

        tblVendas = new JTable();
        tblVendas.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Cliente", "Vendedor", "Produto", "Qtd", "Preço", "Data" }
        ));
        tblVendas.setRowHeight(26);
        tblVendas.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblVendas.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblVendas.getTableHeader().setBackground(new Color(240, 241, 243));
        tblVendas.getTableHeader().setForeground(COR_PRIMARIA);
        scrollPane.setViewportView(tblVendas);

        carregarComboBoxes();
        carregarTabela();

        // ===== REGISTAR VENDA =====
        btnRegistar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!validarCampos()) return;
                try {
                    String nomeCliente = txtCliente.getText().trim();
                    int indexProduto = cmbProduto.getSelectedIndex();
                    int quantidade = Integer.parseInt(txtQuantidade.getText().trim());
                    double preco = Double.parseDouble(txtPrecoUnitario.getText().trim());
                    int codigoVendedor = Integer.parseInt(txtVendedor.getText().trim());

                    if (nomeCliente.isEmpty()) {
                        JOptionPane.showMessageDialog(TelaRegistoVenda.this, 
                            "Digite o nome do cliente!");
                        return;
                    }

                    if (indexProduto < 0 || indexProduto >= listaProdutos.size()) {
                        JOptionPane.showMessageDialog(TelaRegistoVenda.this, 
                            "Selecione um produto!");
                        return;
                    }

                    // Verificar vendedor
                    VendedorController vendedorController = new VendedorController();
                    if (!vendedorController.existeVendedor(codigoVendedor)) {
                        JOptionPane.showMessageDialog(TelaRegistoVenda.this, 
                            "Código de vendedor não encontrado!");
                        return;
                    }

                    
                    ClienteController clienteController = new ClienteController();
                    int idCliente = clienteController.criarOuBuscarCliente(nomeCliente);

                    Produto produto = listaProdutos.get(indexProduto);
                    Vendedor vendedor = vendedorController.buscarVendedorPorCodigo(codigoVendedor);

                    // Criar item da venda
                    VendaProduto vp = new VendaProduto();
                    vp.setProduto(produto);
                    vp.setPrecoUnitario(preco);
                    vp.setQuantidade(quantidade);
                    
                    ArrayList<VendaProduto> itens = new ArrayList<>();
                    itens.add(vp);

                    double total = preco * quantidade;
                    double comissao = total * 0.05;

                    
                    VendaController controller = new VendaController();
                    boolean sucesso = controller.cadastrarVenda(0, new Date(), comissao, 
                        vendedor, idCliente, itens);
                    
                    if (sucesso) {
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("VENDA", 
                            "Venda registada - Cliente: " + nomeCliente + 
                            ", Produto: " + produto.getNome() + 
                            ", Qtd: " + quantidade + ", Vendedor: " + vendedor.getNome(),
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaRegistoVenda.this, "Venda registada com sucesso!");
                        limparCampos();
                        carregarTabela();
                        carregarComboBoxes();
                    } else {
                        JOptionPane.showMessageDialog(TelaRegistoVenda.this, "Erro ao registar venda!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaRegistoVenda.this, 
                        "Quantidade, Preço e Vendedor devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaRegistoVenda.this, "Erro: " + ex.getMessage());
                    ex.printStackTrace();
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
                int linha = tblVendas.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaRegistoVenda.this, 
                        "Selecione uma venda!");
                    return;
                }
                int id = (int) tblVendas.getValueAt(linha, 0);
                int confirm = JOptionPane.showConfirmDialog(TelaRegistoVenda.this, 
                    "Tem certeza que quer remover a venda #" + id + "?", 
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        VendaController controller = new VendaController();
                        if (controller.removerVenda(id)) {
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO_VENDA", 
                                "Venda #" + id + " removida",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaRegistoVenda.this, 
                                " Venda removida com sucesso!");
                            carregarTabela();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaRegistoVenda.this, 
                            " Erro: " + ex.getMessage());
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
        if (txtCliente.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, " Digite o nome do cliente!");
            return false;
        }
        if (cmbProduto.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, " Cadastre produtos primeiro!");
            return false;
        }
        if (txtQuantidade.getText().trim().isEmpty() || 
            txtPrecoUnitario.getText().trim().isEmpty() || 
            txtVendedor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, " Preencha todos os campos!");
            return false;
        }
        return true;
    }

    
    private void carregarComboBoxes() {
        // Carregar produtos
        cmbProduto.removeAllItems();
        try {
            ProdutoController produtoController = new ProdutoController();
            listaProdutos = produtoController.listarProdutos();
            for (Produto p : listaProdutos) {
                cmbProduto.addItem(p.getNome());
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, " Erro ao carregar produtos: " + e.getMessage());
        }
    }

    
    private void carregarTabela() {
        DefaultTableModel model = (DefaultTableModel) tblVendas.getModel();
        model.setRowCount(0);
        
        try {
            VendaController controller = new VendaController();
            ArrayList<Venda> lista = controller.listarVendas();
            
            for (Venda v : lista) {
                String nomeVendedor = v.getVendedor() != null ? v.getVendedor().getNome() : "N/A";
                
                // 
                String nomeCliente = v.getNomeCliente() != null ? v.getNomeCliente() : "N/A";
                
                String nomeProduto = "N/A";
                int quantidade = 0;
                double preco = 0;
                
                if (v.getItens() != null && !v.getItens().isEmpty()) {
                    VendaProduto vp = v.getItens().get(0);
                    if (vp.getProduto() != null) {
                        nomeProduto = vp.getProduto().getNome();
                    }
                    quantidade = vp.getQuantidade();
                    preco = vp.getPrecoUnitario();
                }
                
                model.addRow(new Object[]{
                    v.getIdVenda(),
                    nomeCliente,
                    nomeVendedor,
                    nomeProduto,
                    quantidade,
                    preco,
                    v.getDataVenda()
                });
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar vendas: " + e.getMessage());
            e.printStackTrace();
        }
    }

    
    private void limparCampos() {
        txtCliente.setText("");
        txtQuantidade.setText("");
        txtPrecoUnitario.setText("");
        txtVendedor.setText("");
    }
}