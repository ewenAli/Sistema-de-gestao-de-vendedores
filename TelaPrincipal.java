package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.event.MenuListener;
import javax.swing.event.MenuEvent;

import model.Utilizador;
import model.Sessao;
import controller.LogController;
import dao.ExceptionDAO;
import javax.swing.ImageIcon;

public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private Utilizador utilizador;

    public TelaPrincipal(Utilizador utilizador) {
        this.utilizador = utilizador;
        Sessao.iniciarSessao(utilizador);

        setTitle("Sistema de Gestão - " + (utilizador != null ? utilizador.getNome() : ""));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1100, 650);
        setLocationRelativeTo(null);

        UIManager.put("Menu.selectionBackground", new Color(0, 150, 136));
        UIManager.put("Menu.selectionForeground", Color.WHITE);
        UIManager.put("MenuItem.selectionBackground", new Color(0, 150, 136));
        UIManager.put("MenuItem.selectionForeground", Color.WHITE);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Color.WHITE);
        menuBar.setBorder(new MatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));
        setJMenuBar(menuBar);

        // ===== MENUS =====
        JMenu mnVendas = criarMenu("Vendas");
        final JMenuItem mntmGerirVendas = criarItem("Gerir Vendas");
        mnVendas.add(mntmGerirVendas);
        menuBar.add(mnVendas);

        JMenu mnVendedores = criarMenu("Vendedores");
        final JMenuItem mntmGerirVendedores = criarItem("Gerir Vendedores");
        mnVendedores.add(mntmGerirVendedores);
        menuBar.add(mnVendedores);

        JMenu mnProdutos = criarMenu("Produtos");
        final JMenuItem mntmGerirProdutos = criarItem("Gerir Produtos");
        mnProdutos.add(mntmGerirProdutos);
        menuBar.add(mnProdutos);

        JMenu mnFornecedores = criarMenu("Fornecedores");
        final JMenuItem mntmGerirFornecedores = criarItem("Gerir Fornecedores");
        mnFornecedores.add(mntmGerirFornecedores);
        menuBar.add(mnFornecedores);

        JMenu mnRelatorios = criarMenu("Relatórios");
        final JMenuItem mntmVerLogs = criarItem("Ver Logs");
        mnRelatorios.add(mntmVerLogs);
        menuBar.add(mnRelatorios);

        // ===== ADMINISTRAÇÃO (REMOVER O PAINEL ADMINISTRATIVO) =====
        JMenu mnAdm = criarMenu("Administração");
        final JMenuItem mntmCadastrarUsuario = criarItem("Cadastrar Usuário");
        final JMenuItem mntmResetarSenha = criarItem("Resetar Senha");
        mnAdm.add(mntmCadastrarUsuario);
        mnAdm.add(mntmResetarSenha);
        // 🔴 REMOVIDO: Painel Administrativo
        menuBar.add(mnAdm);

        final JMenu mnSair = criarMenu("Sair");
        menuBar.add(mnSair);

        // ===== PERMISSÕES =====
        mnVendas.setEnabled(false);
        mnVendedores.setEnabled(false);
        mnProdutos.setEnabled(false);
        mnFornecedores.setEnabled(false);
        mnRelatorios.setEnabled(false);
        mnAdm.setEnabled(false);

        if (utilizador != null) {
            String nivel = utilizador.getNomePerfil();

            if ("OPERADOR".equals(nivel)) {
                mnVendas.setEnabled(true);
            }

            if ("SUPER-OPERADOR".equals(nivel)) {
                mnVendas.setEnabled(true);
                mnProdutos.setEnabled(true);
            }

            if ("ADMINISTRADOR".equals(nivel)) {
                mnVendas.setEnabled(true);
                mnVendedores.setEnabled(true);
                mnProdutos.setEnabled(true);
                mnFornecedores.setEnabled(true);
                mnAdm.setEnabled(true);
            }

            if ("AUDITOR".equals(nivel)) {
                mnRelatorios.setEnabled(true);
            }
        }

        // ===== EVENTOS DOS MENUS =====
        mntmGerirVendas.addActionListener(e -> {
            new TelaRegistoVenda(utilizador).setVisible(true);
        });

        mntmGerirVendedores.addActionListener(e -> {
            new TelaVendedor().setVisible(true);
        });

        mntmGerirProdutos.addActionListener(e -> {
            new TelaProduto().setVisible(true);
        });

        mntmGerirFornecedores.addActionListener(e -> {
            new TelaFornecedor().setVisible(true);
        });

        mntmVerLogs.addActionListener(e -> {
            new TelaLog().setVisible(true);
        });

        mntmCadastrarUsuario.addActionListener(e -> {
            new TelaCadastro().setVisible(true);
        });

        mntmResetarSenha.addActionListener(e -> {
            new TelaResetSenha().setVisible(true);
        });

        mnSair.addMenuListener(new MenuListener() {
            public void menuSelected(MenuEvent e) {
                mnSair.setSelected(false);
                int confirm = JOptionPane.showConfirmDialog(TelaPrincipal.this, 
                    "Tem certeza que deseja sair?", "Sair", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    LogController logController = new LogController();
                    try {
                        logController.cadastrarLog(0, "LOGOUT", "Usuário " + utilizador.getUsername() + " saiu do sistema",
                                                  utilizador.getUsername(), utilizador.getNomePerfil(), new Date());
                    } catch (ExceptionDAO ex) {
                        System.out.println("Erro ao registar log: " + ex.getMessage());
                    }
                    Sessao.terminarSessao();
                    new TelaLogin().setVisible(true);
                    dispose();
                }
            }
            public void menuDeselected(MenuEvent e) {}
            public void menuCanceled(MenuEvent e) {}
        });

        // ===== PAINEL CENTRAL =====
        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 246, 248));
        contentPane.setLayout(new BorderLayout());
        setContentPane(contentPane);

        JPanel painelCentro = new JPanel();
        painelCentro.setBackground(new Color(245, 246, 248));
        painelCentro.setLayout(new GridBagLayout());
        contentPane.add(painelCentro, BorderLayout.CENTER);

        JPanel cartao = new JPanel();
        cartao.setBackground(Color.WHITE);
        cartao.setPreferredSize(new Dimension(460, 220));
        cartao.setLayout(new GridBagLayout());
        cartao.setBorder(new CompoundBorder(new MatteBorder(0, 0, 3, 0, new Color(0, 150, 136)), new EmptyBorder(30, 30, 30, 30)));
        GridBagConstraints gbc_cartao = new GridBagConstraints();
        gbc_cartao.gridx = 0;
        gbc_cartao.gridy = 0;
        painelCentro.add(cartao, gbc_cartao);

        JLabel lblIcone = new JLabel();
        ImageIcon icon = new ImageIcon(TelaPrincipal.class.getResource("/imagens/carrinho-de-compras.png"));
        Image imagem = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        lblIcone.setIcon(new ImageIcon(imagem));
        lblIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        lblIcone.setHorizontalAlignment(SwingConstants.CENTER);
        GridBagConstraints gbc_lblIcone = new GridBagConstraints();
        gbc_lblIcone.insets = new Insets(0, 0, 5, 0);
        gbc_lblIcone.gridx = 1;
        gbc_lblIcone.gridy = 0;
        cartao.add(lblIcone, gbc_lblIcone);

        JLabel lblBemVindo = new JLabel("Sistema de gestão de vendedores");
        lblBemVindo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblBemVindo.setForeground(new Color(23, 55, 94));
        lblBemVindo.setHorizontalAlignment(SwingConstants.CENTER);
        GridBagConstraints gbc_lblBemVindo = new GridBagConstraints();
        gbc_lblBemVindo.insets = new Insets(0, 0, 5, 0);
        gbc_lblBemVindo.gridx = 1;
        gbc_lblBemVindo.gridy = 1;
        cartao.add(lblBemVindo, gbc_lblBemVindo);

        JPanel painelRodape = new JPanel();
        painelRodape.setBackground(new Color(23, 55, 94));
        painelRodape.setPreferredSize(new Dimension(0, 28));
        painelRodape.setLayout(new BorderLayout());
        contentPane.add(painelRodape, BorderLayout.SOUTH);

        String perfilTexto = (utilizador != null) ? utilizador.getNomePerfil() : "—";
        JLabel lblStatus = new JLabel(" Utilizador: " + (utilizador != null ? utilizador.getNome() : "—") + "  |  Perfil: " + perfilTexto);
        lblStatus.setForeground(Color.WHITE);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        painelRodape.add(lblStatus, BorderLayout.WEST);
    }

    private JMenu criarMenu(String texto) {
        JMenu menu = new JMenu(texto);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return menu;
    }

    private JMenuItem criarItem(String texto) {
        JMenuItem item = new JMenuItem(texto);
        item.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return item;
    }
}