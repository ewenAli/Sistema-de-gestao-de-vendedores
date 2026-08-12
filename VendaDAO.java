package dao;

import model.Venda;
import model.VendaProduto;
import model.Vendedor;
import model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class VendaDAO {

    public void cadastrarVenda(Venda venda) throws ExceptionDAO {
        Connection connection = null;
        PreparedStatement pstVenda = null;
        PreparedStatement pstItem = null;
        ResultSet rs = null;

        try {
            connection = new Conexao().getConnection();
            connection.setAutoCommit(false);

            String sqlVenda = "INSERT INTO venda (dataVenda, comissaoGerada, codigoVendedor, idCliente) VALUES (?, ?, ?, ?)";
            pstVenda = connection.prepareStatement(sqlVenda);
            pstVenda.setDate(1, new java.sql.Date(venda.getDataVenda().getTime()));
            pstVenda.setDouble(2, venda.getComissaoGerada());
            pstVenda.setInt(3, venda.getVendedor().getCodigoVendedor());
            pstVenda.setInt(4, venda.getIdCliente());
            pstVenda.executeUpdate();

            rs = pstVenda.getGeneratedKeys();
            int idVenda = 0;
            if (rs.next()) {
                idVenda = rs.getInt(1);
                venda.setIdVenda(idVenda);
            }

            String sqlItem = "INSERT INTO venda_produto (idVenda, idProduto, precoUnitario, quantidade) VALUES (?, ?, ?, ?)";
            for (VendaProduto item : venda.getItens()) {
                pstItem = connection.prepareStatement(sqlItem);
                pstItem.setInt(1, idVenda);
                pstItem.setInt(2, item.getProduto().getIdProduto());
                pstItem.setDouble(3, item.getPrecoUnitario());
                pstItem.setInt(4, item.getQuantidade());
                pstItem.executeUpdate();
                pstItem.close();
                pstItem = null;
            }

            connection.commit();

        } catch (SQLException e) {
            try {
                if (connection != null) {
                    connection.rollback();
                }
            } catch (SQLException ex) {
                throw new ExceptionDAO("Erro: " + ex.getMessage());
            }
            throw new ExceptionDAO("Erro ao cadastrar venda: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstVenda != null) pstVenda.close();
                if (pstItem != null) pstItem.close();
                if (connection != null) {
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public void removerVenda(int id) throws ExceptionDAO {
        Connection connection = null;
        PreparedStatement pstItem = null;
        PreparedStatement pstVenda = null;

        try {
            connection = new Conexao().getConnection();
            connection.setAutoCommit(false);

            String sqlItem = "DELETE FROM venda_produto WHERE idVenda=?";
            pstItem = connection.prepareStatement(sqlItem);
            pstItem.setInt(1, id);
            pstItem.executeUpdate();

            String sqlVenda = "DELETE FROM venda WHERE idVenda=?";
            pstVenda = connection.prepareStatement(sqlVenda);
            pstVenda.setInt(1, id);
            pstVenda.executeUpdate();

            connection.commit();

        } catch (SQLException e) {
            try {
                if (connection != null) {
                    connection.rollback();
                }
            } catch (SQLException ex) {
                throw new ExceptionDAO("Erro: " + ex.getMessage());
            }
            throw new ExceptionDAO("Erro ao remover venda: " + e.getMessage());
        } finally {
            try {
                if (pstItem != null) pstItem.close();
                if (pstVenda != null) pstVenda.close();
                if (connection != null) {
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public ArrayList<Venda> listarVendas() throws ExceptionDAO {
        
        String sql = "SELECT v.idVenda, v.dataVenda, v.comissaoGerada, " +
                     "v.codigoVendedor, v.idCliente, " +
                     "vd.nome as nomeVendedor, " +
                     "c.nome as nomeCliente " +
                     "FROM venda v " +
                     "INNER JOIN vendedor vd ON v.codigoVendedor = vd.codigoVendedor " +
                     "INNER JOIN cliente c ON v.idCliente = c.idCliente " +
                     "ORDER BY v.idVenda DESC";
        
        Connection connection = null;
        Statement stmt = null;
        ResultSet rs = null;
        ArrayList<Venda> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                
                Vendedor vendedor = new Vendedor();
                vendedor.setCodigoVendedor(rs.getInt("codigoVendedor"));
                vendedor.setNome(rs.getString("nomeVendedor"));

                
                Venda venda = new Venda();
                venda.setIdVenda(rs.getInt("idVenda"));
                venda.setDataVenda(rs.getDate("dataVenda"));
                venda.setComissaoGerada(rs.getDouble("comissaoGerada"));
                venda.setVendedor(vendedor);
                venda.setIdCliente(rs.getInt("idCliente"));
                
                
                venda.setNomeCliente(rs.getString("nomeCliente"));

                
                venda.setItens(buscarItensVenda(venda.getIdVenda(), connection));

                lista.add(venda);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao listar vendas: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
        return lista;
    }

    private ArrayList<VendaProduto> buscarItensVenda(int idVenda, Connection connection) throws ExceptionDAO {
        String sql = "SELECT vp.idProduto, vp.precoUnitario, vp.quantidade, p.nome, p.codigoProduto, p.unidadeMedida " +
                     "FROM venda_produto vp INNER JOIN produto p ON vp.idProduto = p.idProduto WHERE vp.idVenda=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        ArrayList<VendaProduto> itens = new ArrayList<>();

        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idVenda);
            rs = pst.executeQuery();

            while (rs.next()) {
                Produto produto = new Produto();
                produto.setIdProduto(rs.getInt("idProduto"));
                produto.setNome(rs.getString("nome"));
                produto.setCodigoProduto(rs.getInt("codigoProduto"));
                produto.setUnidadeMedida(rs.getString("unidadeMedida"));

                VendaProduto item = new VendaProduto();
                item.setProduto(produto);
                item.setPrecoUnitario(rs.getDouble("precoUnitario"));
                item.setQuantidade(rs.getInt("quantidade"));
                itens.add(item);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao buscar itens da venda: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar recursos: " + e.getMessage());
            }
        }
        return itens;
    }
    
    
    
    public Venda buscarVendaPorId(int id) throws ExceptionDAO {
        String sql = "SELECT v.idVenda, v.dataVenda, v.comissaoGerada, " +
                     "v.codigoVendedor, v.idCliente, " +
                     "vd.nome as nomeVendedor, " +
                     "c.nome as nomeCliente " +
                     "FROM venda v " +
                     "INNER JOIN vendedor vd ON v.codigoVendedor = vd.codigoVendedor " +
                     "INNER JOIN cliente c ON v.idCliente = c.idCliente " +
                     "WHERE v.idVenda=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                Vendedor vendedor = new Vendedor();
                vendedor.setCodigoVendedor(rs.getInt("codigoVendedor"));
                vendedor.setNome(rs.getString("nomeVendedor"));

                Venda venda = new Venda();
                venda.setIdVenda(rs.getInt("idVenda"));
                venda.setDataVenda(rs.getDate("dataVenda"));
                venda.setComissaoGerada(rs.getDouble("comissaoGerada"));
                venda.setVendedor(vendedor);
                venda.setIdCliente(rs.getInt("idCliente"));
                venda.setNomeCliente(rs.getString("nomeCliente"));
                venda.setItens(buscarItensVenda(id, connection));

                return venda;
            }
            return null;

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao buscar venda: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}