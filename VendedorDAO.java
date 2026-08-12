package dao;

import model.Vendedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class VendedorDAO {

    
    public void cadastrarVendedor(Vendedor vendedor) throws ExceptionDAO {
        String sql = "INSERT INTO vendedor (codigoVendedor, nome, contacto, genero, estadoCivil, diasTrabalhados) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, vendedor.getCodigoVendedor());
            pst.setString(2, vendedor.getNome());
            pst.setString(3, vendedor.getContacto());
            pst.setString(4, vendedor.getGenero());
            pst.setString(5, vendedor.getEstadoCivil());
            pst.setInt(6, vendedor.getDiasTrabalhados());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar vendedor: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    
    public void alterarVendedor(Vendedor vendedor) throws ExceptionDAO {
        String sql = "UPDATE vendedor SET nome=?, contacto=?, genero=?, estadoCivil=?, diasTrabalhados=? WHERE codigoVendedor=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setString(1, vendedor.getNome());
            pst.setString(2, vendedor.getContacto());
            pst.setString(3, vendedor.getGenero());
            pst.setString(4, vendedor.getEstadoCivil());
            pst.setInt(5, vendedor.getDiasTrabalhados());
            pst.setInt(6, vendedor.getCodigoVendedor());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao alterar vendedor: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    
    public void removerVendedor(int codigo) throws ExceptionDAO {
        String sql = "DELETE FROM vendedor WHERE codigoVendedor=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, codigo);
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao remover vendedor: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

   
    public ArrayList<Vendedor> listarVendedores() throws ExceptionDAO {
        String sql = "SELECT codigoVendedor, nome, contacto, genero, estadoCivil, diasTrabalhados FROM vendedor ORDER BY nome";
        Connection connection = null;
        Statement stmt = null;
        ResultSet rs = null;
        ArrayList<Vendedor> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Vendedor v = new Vendedor();
                v.setCodigoVendedor(rs.getInt("codigoVendedor"));
                v.setNome(rs.getString("nome"));
                v.setContacto(rs.getString("contacto"));
                v.setGenero(rs.getString("genero"));
                v.setEstadoCivil(rs.getString("estadoCivil"));
                v.setDiasTrabalhados(rs.getInt("diasTrabalhados"));
                lista.add(v);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao listar vendedores: " + e.getMessage());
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

    
    public Vendedor buscarVendedorPorCodigo(int codigo) throws ExceptionDAO {
        String sql = "SELECT codigoVendedor, nome, contacto, genero, estadoCivil, diasTrabalhados FROM vendedor WHERE codigoVendedor=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs = pst.executeQuery();

            if (rs.next()) {
                Vendedor v = new Vendedor();
                v.setCodigoVendedor(rs.getInt("codigoVendedor"));
                v.setNome(rs.getString("nome"));
                v.setContacto(rs.getString("contacto"));
                v.setGenero(rs.getString("genero"));
                v.setEstadoCivil(rs.getString("estadoCivil"));
                v.setDiasTrabalhados(rs.getInt("diasTrabalhados"));
                return v;
            }
            return null;

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao buscar vendedor: " + e.getMessage());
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

    
    public boolean existeVendedor(int codigo) throws ExceptionDAO {
        String sql = "SELECT * FROM vendedor WHERE codigoVendedor=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, codigo);
            rs = pst.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao verificar vendedor: " + e.getMessage());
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