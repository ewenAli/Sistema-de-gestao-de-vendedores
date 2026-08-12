package dao;

import model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ClienteDAO {

    
    public ArrayList<Cliente> listarClientes() throws ExceptionDAO {
        String sql = "SELECT idCliente, nome FROM cliente ORDER BY nome";
        Connection connection = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        ArrayList<Cliente> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("idCliente"));
                cliente.setNome(rs.getString("nome"));
                lista.add(cliente);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao listar clientes: " + e.getMessage());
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

    
    public void cadastrarCliente(Cliente cliente) throws ExceptionDAO {
        String sql = "INSERT INTO cliente (nome) VALUES (?)";
        PreparedStatement pst = null;
        Connection connection = null;
        ResultSet rs = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, cliente.getNome());
            pst.executeUpdate();

            rs = pst.getGeneratedKeys();
            if (rs.next()) {
                cliente.setIdCliente(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar cliente: " + e.getMessage());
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