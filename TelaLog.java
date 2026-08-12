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
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import controller.LogController;
import dao.ExceptionDAO;
import model.Log;

public class TelaLog extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COR_PRIMARIA = new Color(23, 55, 94);
    private static final Color COR_FUNDO = new Color(245, 246, 248);
    private static final Color COR_BORDA = new Color(210, 210, 210);

    private JPanel contentPane;
    private JTable tblLogs;
    private JTextField txtPesquisar;

    public TelaLog() {
        setTitle("Logs do Sistema");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 780, 550);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(COR_FUNDO);
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(COR_PRIMARIA);
        painelTopo.setBounds(0, 0, 780, 60);
        painelTopo.setLayout(null);
        contentPane.add(painelTopo);

        JLabel lblTitulo = new JLabel("Logs do Sistema");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 15, 300, 30);
        painelTopo.add(lblTitulo);

        // Painel de Pesquisa
        JPanel painelPesquisa = new JPanel();
        painelPesquisa.setBackground(Color.WHITE);
        painelPesquisa.setBounds(20, 80, 720, 45);
        painelPesquisa.setLayout(null);
        painelPesquisa.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(painelPesquisa);

        JLabel lblPesquisar = new JLabel("Pesquisar:");
        lblPesquisar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPesquisar.setBounds(10, 12, 70, 20);
        painelPesquisa.add(lblPesquisar);

        txtPesquisar = new JTextField();
        txtPesquisar.setBounds(80, 10, 500, 25);
        txtPesquisar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPesquisar.setBorder(new LineBorder(COR_BORDA));
        painelPesquisa.add(txtPesquisar);

        JButton btnPesquisar = new JButton("Pesquisar");
        btnPesquisar.setBounds(590, 8, 120, 28);
        btnPesquisar.setBackground(COR_PRIMARIA);
        btnPesquisar.setForeground(Color.WHITE);
        btnPesquisar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnPesquisar.setFocusPainted(false);
        btnPesquisar.setBorderPainted(false);
        painelPesquisa.add(btnPesquisar);

        JLabel lblTabela = new JLabel("Registo de Atividades");
        lblTabela.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTabela.setForeground(COR_PRIMARIA);
        lblTabela.setBounds(20, 140, 300, 20);
        contentPane.add(lblTabela);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 165, 720, 310);
        scrollPane.setBorder(new LineBorder(COR_BORDA));
        contentPane.add(scrollPane);

        tblLogs = new JTable();
        tblLogs.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Data/Hora", "Ação", "Descrição", "Usuário", "Perfil" }
        ));
        tblLogs.setRowHeight(26);
        tblLogs.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblLogs.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblLogs.getTableHeader().setBackground(new Color(240, 241, 243));
        tblLogs.getTableHeader().setForeground(COR_PRIMARIA);
        scrollPane.setViewportView(tblLogs);

        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(20, 490, 120, 32);
        btnAtualizar.setBackground(Color.WHITE);
        btnAtualizar.setForeground(COR_PRIMARIA);
        btnAtualizar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnAtualizar.setFocusPainted(false);
        btnAtualizar.setBorder(new LineBorder(COR_PRIMARIA));
        contentPane.add(btnAtualizar);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(620, 490, 120, 32);
        btnVoltar.setBackground(new Color(235, 235, 235));
        btnVoltar.setForeground(new Color(60, 60, 60));
        btnVoltar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnVoltar.setFocusPainted(false);
        btnVoltar.setBorderPainted(false);
        contentPane.add(btnVoltar);

        carregarTabela("");

        btnPesquisar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String termo = txtPesquisar.getText().trim();
                carregarTabela(termo);
            }
        });

        txtPesquisar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String termo = txtPesquisar.getText().trim();
                carregarTabela(termo);
            }
        });

        btnAtualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtPesquisar.setText("");
                carregarTabela("");
            }
        });

        btnVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void carregarTabela(String termo) {
        DefaultTableModel model = (DefaultTableModel) tblLogs.getModel();
        model.setRowCount(0);
        
        try {
            LogController controller = new LogController();
            ArrayList<Log> lista = controller.pesquisarLogs(termo);
            
            for (Log l : lista) {
                model.addRow(new Object[]{
                    l.getIdLog(),
                    l.getDataHora(),
                    l.getAcao(),
                    l.getDescricao(),
                    l.getUsername(),
                    l.getPerfil()
                });
            }
        } catch (ExceptionDAO e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar logs: " + e.getMessage());
        }
    }
}