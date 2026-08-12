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
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;

import controller.FornecedorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Fornecedor;
import model.Sessao;
import model.Utilizador;

public class TelaFornecedor extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_FUNDO = new Color(245, 246, 248);
    private static final Color COR_BORDA = new Color(210, 210, 210);

    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtCodigo;
    private JTextField txtContacto;
    private JTable tblFornecedores;
    private LogController logController;

    public TelaFornecedor() {
        logController = new LogController();
        
        setTitle("Gestão de Fornecedores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 760, 540);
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

        JLabel lblTitulo = new JLabel("Gestão de Fornecedores");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 15, 300, 30);
        painelTopo.add(lblTitulo);

        JPanel cartaoForm = new JPanel();
        cartaoForm.setBackground(Color.WHITE);
        cartaoForm.setBounds(20, 80, 700, 170);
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
        txtNome.setBounds(120, 35, 250, 30);
        txtNome.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNome.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtNome);

        JLabel lblCodigo = new JLabel("Código");
        lblCodigo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblCodigo.setForeground(new Color(80, 80, 80));
        lblCodigo.setBounds(390, 15, 150, 18);
        cartaoForm.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(390, 35, 140, 30);
        txtCodigo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCodigo.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtCodigo);

        JLabel lblContacto = new JLabel("Contacto");
        lblContacto.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblContacto.setForeground(new Color(80, 80, 80));
        lblContacto.setBounds(550, 15, 150, 18);
        cartaoForm.add(lblContacto);

        txtContacto = new JTextField();
        txtContacto.setBounds(550, 35, 130, 30);
        txtContacto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtContacto.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtContacto);

        JButton btnRegistar = new JButton("Registar");
        btnRegistar.setBounds(20, 85, 120, 32);
        btnRegistar.setBackground(COR_ACAO);
        btnRegistar.setForeground(Color.WHITE);
        btnRegistar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRegistar.setFocusPainted(false);
        btnRegistar.setBorderPainted(false);
        cartaoForm.add(btnRegistar);

        JButton btnEditar = new JButton("Editar");
        btnEditar.setBounds(155, 85, 110, 32);
        btnEditar.setBackground(Color.WHITE);
        btnEditar.setForeground(COR_PRIMARIA);
        btnEditar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnEditar.setFocusPainted(false);
        btnEditar.setBorder(new LineBorder(COR_PRIMARIA));
        cartaoForm.add(btnEditar);

        JButton btnRemover = new JButton("Remover");
        btnRemover.setBounds(280, 85, 120, 32);
        btnRemover.setBackground(new Color(211, 47, 47));
        btnRemover.setForeground(Color.WHITE);
        btnRemover.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRemover.setFocusPainted(false);
        btnRemover.setBorderPainted(false);
        cartaoForm.add(btnRemover);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(580, 85, 100, 32);
        btnVoltar.setBackground(new Color(235, 235, 235));
        btnVoltar.setForeground(new Color(60, 60, 60));
        btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        cartaoForm.add(btnVoltar);

        JLabel lblTabela = new JLabel("Fornecedores Registados");
        lblTabela.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTabela.setForeground(COR_PRIMARIA);
        lblTabela.setBounds(20, 265, 300, 20);
        contentPane.add(lblTabela);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 290, 700, 200);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(scrollPane);

        tblFornecedores = new JTable();
        tblFornecedores.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Nome", "Código", "Contacto" }
        ));
        tblFornecedores.setRowHeight(26);
        tblFornecedores.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblFornecedores.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblFornecedores.getTableHeader().setBackground(new Color(240, 241, 243));
        tblFornecedores.getTableHeader().setForeground(COR_PRIMARIA);
        scrollPane.setViewportView(tblFornecedores);

        carregarTabela();

        
        tblFornecedores.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                int linha = tblFornecedores.getSelectedRow();
                if (linha == -1) return;
                txtId.setText(String.valueOf(tblFornecedores.getValueAt(linha, 0)));
                txtNome.setText(String.valueOf(tblFornecedores.getValueAt(linha, 1)));
                txtCodigo.setText(String.valueOf(tblFornecedores.getValueAt(linha, 2)));
                txtContacto.setText(String.valueOf(tblFornecedores.getValueAt(linha, 3)));
            }
        });

       
        btnRegistar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!validarCampos()) return;
                try {
                    int codigo = Integer.parseInt(txtCodigo.getText().trim());

                    
                    FornecedorController controller = new FornecedorController();
                    boolean sucesso = controller.cadastrarFornecedor(0, txtNome.getText().trim(), codigo, txtContacto.getText().trim());
                    
                    if (sucesso) {
                        
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("CADASTRO_FORNECEDOR", 
                            "Fornecedor '" + txtNome.getText().trim() + "' cadastrado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaFornecedor.this, "Fornecedor registado com sucesso!");
                        limparCampos();
                        carregarTabela();
                    } else {
                        JOptionPane.showMessageDialog(TelaFornecedor.this, "Erro ao registar fornecedor!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaFornecedor.this, "Código deve ser número!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaFornecedor.this, "Erro: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        });

        
        btnEditar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblFornecedores.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaFornecedor.this, "❌ Selecione um fornecedor!");
                    return;
                }
                if (!validarCampos()) return;
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    int codigo = Integer.parseInt(txtCodigo.getText().trim());

                    FornecedorController controller = new FornecedorController();
                    boolean sucesso = controller.alterarFornecedor(id, txtNome.getText().trim(), codigo, txtContacto.getText().trim());
                    
                    if (sucesso) {
                        // registar log
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("EDICAO_FORNECEDOR", 
                            "Fornecedor ID " + id + " editado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaFornecedor.this, "Fornecedor editado com sucesso!");
                        limparCampos();
                        carregarTabela();
                    } else {
                        JOptionPane.showMessageDialog(TelaFornecedor.this, "Erro ao editar fornecedor!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaFornecedor.this, " ID e Código devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaFornecedor.this, "Erro: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        });

        
        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblFornecedores.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaFornecedor.this, "Selecione um fornecedor!");
                    return;
                }
                int id = (int) tblFornecedores.getValueAt(linha, 0);
                String nome = (String) tblFornecedores.getValueAt(linha, 1);
                int confirm = JOptionPane.showConfirmDialog(TelaFornecedor.this, 
                    "Tem certeza que quer remover o fornecedor '" + nome + "'?", 
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        FornecedorController controller = new FornecedorController();
                        if (controller.removerFornecedor(id)) {
                            // REGISTAR LOG
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO_FORNECEDOR", 
                                "Fornecedor '" + nome + "' (ID " + id + ") removido",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaFornecedor.this, " Fornecedor removido com sucesso!");
                            limparCampos();
                            carregarTabela();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaFornecedor.this, " Erro: " + ex.getMessage());
                        ex.printStackTrace();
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
                || txtContacto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }
        return true;
    }

    private void carregarTabela() {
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
            e.printStackTrace();
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtCodigo.setText("");
        txtContacto.setText("");
    }
}