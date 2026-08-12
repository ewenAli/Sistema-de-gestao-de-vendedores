package dao;

import model.Produto;
import model.Fornecedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ProdutoDAO {

    public void cadastrarProduto(Produto produto) throws ExceptionDAO {
        String sql = "INSERT INTO produto (nome, codigoProduto, precoUnitario, unidadeMedida, idFornecedor) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, produto.getNome());
            pst.setInt(2, produto.getCodigoProduto());
            pst.setDouble(3, produto.getPrecoUnitario());
            pst.setString(4, produto.getUnidadeMedida());
            pst.setInt(5, produto.getFornecedor().getIdFornecedor());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                produto.setIdProduto(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar produto: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public void alterarProduto(Produto produto) throws ExceptionDAO {
        String sql = "UPDATE produto SET nome=?, codigoProduto=?, precoUnitario=?, unidadeMedida=?, idFornecedor=? WHERE idProduto=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setString(1, produto.getNome());
            pst.setInt(2, produto.getCodigoProduto());
            pst.setDouble(3, produto.getPrecoUnitario());
            pst.setString(4, produto.getUnidadeMedida());
            pst.setInt(5, produto.getFornecedor().getIdFornecedor());
            pst.setInt(6, produto.getIdProduto());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao alterar produto: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public void removerProduto(int id) throws ExceptionDAO {
        String sql = "DELETE FROM produto WHERE idProduto=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao remover produto: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public ArrayList<Produto> listarProdutos() throws ExceptionDAO {
        String sql = "SELECT p.idProduto, p.nome, p.codigoProduto, p.precoUnitario, p.unidadeMedida, " +
                     "f.idFornecedor, f.nome as nomeFornecedor, f.codigoFornecedor, f.contacto " +
                     "FROM produto p INNER JOIN fornecedor f ON p.idFornecedor = f.idFornecedor ORDER BY p.nome";
        Connection connection = null;
        Statement stmt = null;
        ResultSet rs = null;
        ArrayList<Produto> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Fornecedor fornecedor = new Fornecedor();
                fornecedor.setIdFornecedor(rs.getInt("idFornecedor"));
                fornecedor.setNome(rs.getString("nomeFornecedor"));
                fornecedor.setCodigoFornecedor(rs.getInt("codigoFornecedor"));
                fornecedor.setContacto(rs.getString("contacto"));

                Produto p = new Produto();
                p.setIdProduto(rs.getInt("idProduto"));
                p.setNome(rs.getString("nome"));
                p.setCodigoProduto(rs.getInt("codigoProduto"));
                p.setPrecoUnitario(rs.getDouble("precoUnitario"));
                p.setUnidadeMedida(rs.getString("unidadeMedida"));
                p.setFornecedor(fornecedor);
                lista.add(p);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao listar produtos: " + e.getMessage());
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

    public Produto buscarProdutoPorId(int id) throws ExceptionDAO {
        String sql = "SELECT p.idProduto, p.nome, p.codigoProduto, p.precoUnitario, p.unidadeMedida, " +
                     "f.idFornecedor, f.nome as nomeFornecedor, f.codigoFornecedor, f.contacto " +
                     "FROM produto p INNER JOIN fornecedor f ON p.idFornecedor = f.idFornecedor " +
                     "WHERE p.idProduto=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                Fornecedor fornecedor = new Fornecedor();
                fornecedor.setIdFornecedor(rs.getInt("idFornecedor"));
                fornecedor.setNome(rs.getString("nomeFornecedor"));
                fornecedor.setCodigoFornecedor(rs.getInt("codigoFornecedor"));
                fornecedor.setContacto(rs.getString("contacto"));

                Produto p = new Produto();
                p.setIdProduto(rs.getInt("idProduto"));
                p.setNome(rs.getString("nome"));
                p.setCodigoProduto(rs.getInt("codigoProduto"));
                p.setPrecoUnitario(rs.getDouble("precoUnitario"));
                p.setUnidadeMedida(rs.getString("unidadeMedida"));
                p.setFornecedor(fornecedor);
                return p;
            }
            return null;

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao buscar produto: " + e.getMessage());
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