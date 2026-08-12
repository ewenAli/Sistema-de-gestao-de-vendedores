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

import controller.VendedorController;
import controller.LogController;
import dao.ExceptionDAO;
import model.Vendedor;
import model.Sessao;
import model.Utilizador;

public class TelaVendedor extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_ACAO = new Color(0, 150, 136);
    private static final Color COR_FUNDO = new Color(245, 246, 248);
    private static final Color COR_BORDA = new Color(210, 210, 210);

    private JPanel contentPane;
    private JTextField txtCodigo;
    private JTextField txtNome;
    private JTextField txtContacto;
    private JTextField txtGenero;
    private JTextField txtEstadoCivil;
    private JTextField txtDias;
    private JTable tblVendedores;
    private LogController logController;

    

    public TelaVendedor() {
        logController = new LogController();
        
        setTitle("Gestão de Vendedores");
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

        JLabel lblTitulo = new JLabel("Gestão de Vendedores");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 15, 300, 30);
        painelTopo.add(lblTitulo);

        JPanel cartaoForm = new JPanel();
        cartaoForm.setBackground(Color.WHITE);
        cartaoForm.setBounds(20, 80, 700, 190);
        cartaoForm.setLayout(null);
        cartaoForm.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(cartaoForm);

        JLabel lblCodigo = new JLabel("Código");
        lblCodigo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblCodigo.setForeground(new Color(80, 80, 80));
        lblCodigo.setBounds(20, 15, 100, 18);
        cartaoForm.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(20, 35, 140, 30);
        txtCodigo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCodigo.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtCodigo);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNome.setForeground(new Color(80, 80, 80));
        lblNome.setBounds(190, 15, 150, 18);
        cartaoForm.add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(190, 35, 250, 30);
        txtNome.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNome.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtNome);

        JLabel lblContacto = new JLabel("Contacto");
        lblContacto.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblContacto.setForeground(new Color(80, 80, 80));
        lblContacto.setBounds(460, 15, 150, 18);
        cartaoForm.add(lblContacto);

        txtContacto = new JTextField();
        txtContacto.setBounds(460, 35, 200, 30);
        txtContacto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtContacto.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtContacto);

        JLabel lblGenero = new JLabel("Género");
        lblGenero.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblGenero.setForeground(new Color(80, 80, 80));
        lblGenero.setBounds(20, 80, 100, 18);
        cartaoForm.add(lblGenero);

        txtGenero = new JTextField();
        txtGenero.setBounds(20, 100, 140, 30);
        txtGenero.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtGenero.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtGenero);

        JLabel lblEstadoCivil = new JLabel("Estado Civil");
        lblEstadoCivil.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblEstadoCivil.setForeground(new Color(80, 80, 80));
        lblEstadoCivil.setBounds(190, 80, 150, 18);
        cartaoForm.add(lblEstadoCivil);

        txtEstadoCivil = new JTextField();
        txtEstadoCivil.setBounds(190, 100, 160, 30);
        txtEstadoCivil.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtEstadoCivil.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtEstadoCivil);

        JLabel lblDias = new JLabel("Dias Trabalhados");
        lblDias.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDias.setForeground(new Color(80, 80, 80));
        lblDias.setBounds(380, 80, 150, 18);
        cartaoForm.add(lblDias);

        txtDias = new JTextField();
        txtDias.setBounds(380, 100, 140, 30);
        txtDias.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtDias.setBorder(new LineBorder(COR_BORDA));
        cartaoForm.add(txtDias);

        JButton btnRegistar = new JButton("Registar");
        btnRegistar.setBounds(20, 145, 130, 32);
        btnRegistar.setBackground(COR_ACAO);
        btnRegistar.setForeground(Color.WHITE);
        btnRegistar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRegistar.setFocusPainted(false);
        btnRegistar.setBorderPainted(false);
        cartaoForm.add(btnRegistar);

        JButton btnEditar = new JButton("Editar");
        btnEditar.setBounds(160, 145, 110, 32);
        btnEditar.setBackground(Color.WHITE);
        btnEditar.setForeground(COR_PRIMARIA);
        btnEditar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnEditar.setFocusPainted(false);
        btnEditar.setBorder(new LineBorder(COR_PRIMARIA));
        cartaoForm.add(btnEditar);

        JButton btnRemover = new JButton("Remover");
        btnRemover.setBounds(280, 145, 120, 32);
        btnRemover.setBackground(new Color(211, 47, 47));
        btnRemover.setForeground(Color.WHITE);
        btnRemover.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRemover.setFocusPainted(false);
        btnRemover.setBorderPainted(false);
        cartaoForm.add(btnRemover);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(600, 145, 100, 32);
        btnVoltar.setBackground(new Color(235, 235, 235));
        btnVoltar.setForeground(new Color(60, 60, 60));
        btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        cartaoForm.add(btnVoltar);

        JLabel lblTabela = new JLabel("Vendedores Registados");
        lblTabela.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTabela.setForeground(COR_PRIMARIA);
        lblTabela.setBounds(20, 285, 300, 20);
        contentPane.add(lblTabela);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 310, 700, 200);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(scrollPane);

        tblVendedores = new JTable();
        tblVendedores.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "Código", "Nome", "Contacto", "Género", "Estado Civil", "Dias" }
        ));
        tblVendedores.setRowHeight(26);
        tblVendedores.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblVendedores.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblVendedores.getTableHeader().setBackground(new Color(240, 241, 243));
        tblVendedores.getTableHeader().setForeground(COR_PRIMARIA);
        scrollPane.setViewportView(tblVendedores);

        carregarTabela();
        
        
        //abaixo temos um ouvinte onde quando o usuario clica nas linhas da tabela os valores aparecem nos campos

        tblVendedores.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
            	
                int linha = tblVendedores.getSelectedRow();//verifica se ha uma linha selecionada
                if (linha == -1) return;
                txtCodigo.setText(String.valueOf(tblVendedores.getValueAt(linha, 0)));
                txtNome.setText(String.valueOf(tblVendedores.getValueAt(linha, 1)));
                txtContacto.setText(String.valueOf(tblVendedores.getValueAt(linha, 2)));
                txtGenero.setText(String.valueOf(tblVendedores.getValueAt(linha, 3)));
                txtEstadoCivil.setText(String.valueOf(tblVendedores.getValueAt(linha, 4)));
                txtDias.setText(String.valueOf(tblVendedores.getValueAt(linha, 5)));
            }
        });

        
        btnRegistar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                	//abaixo ocorre uma conversao do que o usuario digitou para o tipo de dados que nos queremos no caso numero inteiro
                    int codigo = Integer.parseInt(txtCodigo.getText().trim());
                    int dias = Integer.parseInt(txtDias.getText().trim());
                    
                    VendedorController controller = new VendedorController();
                    
                    boolean sucesso = controller.cadastrarVendedor(codigo, txtNome.getText().trim(), 
                        txtContacto.getText().trim(), txtGenero.getText().trim(), 
                        txtEstadoCivil.getText().trim(), dias);
                    
                    if (sucesso) {
                        
                        Utilizador user = Sessao.getUtilizadorLogado();
                        
                        logController.registarLog("CADASTRO VENDEDOR", 
                            "Vendedor '" + txtNome.getText().trim() + " (Código " + codigo + ") cadastrado",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaVendedor.this, "Vendedor cadastrado com sucesso!");
                        limparCampos();
                        carregarTabela();
                    } else {
                        JOptionPane.showMessageDialog(TelaVendedor.this, "Preencha todos os campos corretamente!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaVendedor.this, "Codigo e Dias devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaVendedor.this, "Erro: " + ex.getMessage());
                }
            }
        });

        
        btnEditar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linha = tblVendedores.getSelectedRow();
                if (linha == -1) {//Se nenhuma linha estiver selecionada ira pedir que selecione
                    JOptionPane.showMessageDialog(TelaVendedor.this, "Selecione um vendedor!");
                    return;
                }
                try {
                    int codigo = Integer.parseInt(txtCodigo.getText().trim());
                    int dias = Integer.parseInt(txtDias.getText().trim());
                    
                    VendedorController controller = new VendedorController();
                    boolean sucesso = controller.alterarVendedor(codigo, txtNome.getText().trim(), 
                        txtContacto.getText().trim(), txtGenero.getText().trim(), 
                        txtEstadoCivil.getText().trim(), dias);
                    
                    if (sucesso) {
                       
                        Utilizador user = Sessao.getUtilizadorLogado();
                        logController.registarLog("EDICAO VENDEDOR", 
                            "Vendedor Código " + codigo + " editado para '" + txtNome.getText().trim() + "'",
                            user != null ? user.getUsername() : "SISTEMA",
                            user != null ? user.getNomePerfil() : "SISTEMA");
                        
                        JOptionPane.showMessageDialog(TelaVendedor.this, "Vendedor editado com sucesso!");
                        limparCampos();
                        carregarTabela();
                    } else {
                        JOptionPane.showMessageDialog(TelaVendedor.this, "Preencha todos os campos corretamente!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(TelaVendedor.this, "Código e Dias devem ser números!");
                } catch (ExceptionDAO ex) {
                    JOptionPane.showMessageDialog(TelaVendedor.this, "Erro: " + ex.getMessage());
                }
            }
        });

        
        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	
                int linha = tblVendedores.getSelectedRow();
                if (linha == -1) {
                    JOptionPane.showMessageDialog(TelaVendedor.this, "Selecione um vendedor!");
                    return;
                }
                int codigo = (int) tblVendedores.getValueAt(linha, 0);
                String nome = (String) tblVendedores.getValueAt(linha, 1);
                int confirmar = JOptionPane.showConfirmDialog(TelaVendedor.this, 
                    "Tem certeza que quer remover o vendedor ?", 
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
                if (confirmar == JOptionPane.YES_OPTION) {
                    try {
                        VendedorController controller = new VendedorController();
                        if (controller.removerVendedor(codigo)) {
                            
                            Utilizador user = Sessao.getUtilizadorLogado();
                            logController.registarLog("REMOCAO VENDEDOR", 
                                "Vendedor '" + nome + "' (Código " + codigo + ") removido",
                                user != null ? user.getUsername() : "SISTEMA",
                                user != null ? user.getNomePerfil() : "SISTEMA");
                            
                            JOptionPane.showMessageDialog(TelaVendedor.this, "Vendedor removido com sucesso!");
                            limparCampos();
                            carregarTabela();
                        }
                    } catch (ExceptionDAO ex) {
                        JOptionPane.showMessageDialog(TelaVendedor.this, "Erro: " + ex.getMessage());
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

    private void carregarTabela() {
        DefaultTableModel model = (DefaultTableModel) tblVendedores.getModel();
        model.setRowCount(0);
        
        try {
            VendedorController controller = new VendedorController();
            ArrayList<Vendedor> lista = controller.listarVendedor();
            
            for (Vendedor v : lista) {
                model.addRow(new Object[]{
                    v.getCodigoVendedor(),
                    v.getNome(),
                    v.getContacto(),
                    v.getGenero(),
                    v.getEstadoCivil(),
                    v.getDiasTrabalhados()
                });
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + e.getMessage());
        }
    }

    private void limparCampos() {
        txtCodigo.setText("");
        txtNome.setText("");
        txtContacto.setText("");
        txtGenero.setText("");
        txtEstadoCivil.setText("");
        txtDias.setText("");
    }
}