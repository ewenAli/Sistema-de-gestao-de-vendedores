package dao;

import model.Log;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class LogDAO {

    public void cadastrarLog(Log log) throws ExceptionDAO {
        String sql = "INSERT INTO log (dataHora, acao, descricao, username, perfil) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setTimestamp(1, new java.sql.Timestamp(log.getDataHora().getTime()));
            pst.setString(2, log.getAcao());
            pst.setString(3, log.getDescricao());
            pst.setString(4, log.getUsername());
            pst.setString(5, log.getPerfil());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                log.setIdLog(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar log: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public ArrayList<Log> listarLogs() throws ExceptionDAO {
        String sql = "SELECT idLog, dataHora, acao, descricao, username, perfil FROM log ORDER BY dataHora DESC";
        Connection connection = null;
        Statement stmt = null;
        ResultSet rs = null;
        ArrayList<Log> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Log log = new Log();
                log.setIdLog(rs.getInt("idLog"));
                log.setDataHora(rs.getTimestamp("dataHora"));
                log.setAcao(rs.getString("acao"));
                log.setDescricao(rs.getString("descricao"));
                log.setUsername(rs.getString("username"));
                log.setPerfil(rs.getString("perfil"));
                lista.add(log);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao listar logs: " + e.getMessage());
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

    public ArrayList<Log> pesquisarLogs(String termo) throws ExceptionDAO {
        String sql = "SELECT idLog, dataHora, acao, descricao, username, perfil FROM log " +
                     "WHERE idLog LIKE ? OR acao LIKE ? OR descricao LIKE ? OR username LIKE ? OR perfil LIKE ? " +
                     "ORDER BY dataHora DESC";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;
        ArrayList<Log> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            String termoBusca = "%" + termo + "%";
            pst.setString(1, termoBusca);
            pst.setString(2, termoBusca);
            pst.setString(3, termoBusca);
            pst.setString(4, termoBusca);
            pst.setString(5, termoBusca);
            rs = pst.executeQuery();

            while (rs.next()) {
                Log log = new Log();
                log.setIdLog(rs.getInt("idLog"));
                log.setDataHora(rs.getTimestamp("dataHora"));
                log.setAcao(rs.getString("acao"));
                log.setDescricao(rs.getString("descricao"));
                log.setUsername(rs.getString("username"));
                log.setPerfil(rs.getString("perfil"));
                lista.add(log);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao pesquisar logs: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
        return lista;
    }
}