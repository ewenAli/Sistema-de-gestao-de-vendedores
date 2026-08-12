package dao;

import model.Fornecedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class FornecedorDAO {

    public void cadastrarFornecedor(Fornecedor fornecedor) throws ExceptionDAO {
        String sql = "INSERT INTO fornecedor (nome, codigoFornecedor, contacto) VALUES (?, ?, ?)";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, fornecedor.getNome());
            pst.setInt(2, fornecedor.getCodigoFornecedor());
            pst.setString(3, fornecedor.getContacto());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                fornecedor.setIdFornecedor(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar fornecedor: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public void alterarFornecedor(Fornecedor fornecedor) throws ExceptionDAO {
        String sql = "UPDATE fornecedor SET nome=?, codigoFornecedor=?, contacto=? WHERE idFornecedor=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setString(1, fornecedor.getNome());
            pst.setInt(2, fornecedor.getCodigoFornecedor());
            pst.setString(3, fornecedor.getContacto());
            pst.setInt(4, fornecedor.getIdFornecedor());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao alterar fornecedor: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public void removerFornecedor(int id) throws ExceptionDAO {
        String sql = "DELETE FROM fornecedor WHERE idFornecedor=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao remover fornecedor: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public ArrayList<Fornecedor> listarFornecedores() throws ExceptionDAO {
        String sql = "SELECT idFornecedor, nome, codigoFornecedor, contacto FROM fornecedor ORDER BY nome";
        Connection connection = null;
        Statement stmt = null;
        ResultSet rs = null;
        ArrayList<Fornecedor> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("idFornecedor"));
                f.setNome(rs.getString("nome"));
                f.setCodigoFornecedor(rs.getInt("codigoFornecedor"));
                f.setContacto(rs.getString("contacto"));
                lista.add(f);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao listar fornecedores: " + e.getMessage());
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

    public Fornecedor buscarFornecedorPorId(int id) throws ExceptionDAO {
        String sql = "SELECT idFornecedor, nome, codigoFornecedor, contacto FROM fornecedor WHERE idFornecedor=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                Fornecedor f = new Fornecedor();
                f.setIdFornecedor(rs.getInt("idFornecedor"));
                f.setNome(rs.getString("nome"));
                f.setCodigoFornecedor(rs.getInt("codigoFornecedor"));
                f.setContacto(rs.getString("contacto"));
                return f;
            }
            return null;

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao buscar fornecedor: " + e.getMessage());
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