package dao;

import model.Utilizador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class UtilizadorDAO {

    public void cadastrarUtilizador(Utilizador utilizador) throws ExceptionDAO {
        String sql = "INSERT INTO utilizador (nome, apelido, senha, idPerfil, username) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, utilizador.getNome());
            pst.setString(2, utilizador.getApelido());
            pst.setString(3, utilizador.getSenha());
            pst.setInt(4, utilizador.getIdPerfil());
            pst.setString(5, utilizador.getUsername());
            pst.executeUpdate();

            ResultSet rs = pst.getGeneratedKeys();
            if (rs.next()) {
                utilizador.setIdUser(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar utilizador: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public void alterarUtilizador(Utilizador utilizador) throws ExceptionDAO {
        String sql = "UPDATE utilizador SET nome=?, apelido=?, senha=?, idPerfil=?, username=? WHERE idUser=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setString(1, utilizador.getNome());
            pst.setString(2, utilizador.getApelido());
            pst.setString(3, utilizador.getSenha());
            pst.setInt(4, utilizador.getIdPerfil());
            pst.setString(5, utilizador.getUsername());
            pst.setInt(6, utilizador.getIdUser());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao alterar utilizador: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public void removerUtilizador(int id) throws ExceptionDAO {
        String sql = "DELETE FROM utilizador WHERE idUser=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao remover utilizador: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public ArrayList<Utilizador> listarUtilizadores() throws ExceptionDAO {
        String sql = "SELECT u.idUser, u.nome, u.apelido, u.senha, u.idPerfil, p.nomePerfil, u.username " +
                     "FROM utilizador u LEFT JOIN perfil p ON u.idPerfil = p.idPerfil ORDER BY u.nome";
        Connection connection = null;
        Statement stmt = null;
        ResultSet rs = null;
        ArrayList<Utilizador> lista = new ArrayList<>();

        try {
            connection = new Conexao().getConnection();
            stmt = connection.createStatement();
            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Utilizador u = new Utilizador();
                u.setIdUser(rs.getInt("idUser"));
                u.setNome(rs.getString("nome"));
                u.setApelido(rs.getString("apelido"));
                u.setSenha(rs.getString("senha"));
                u.setIdPerfil(rs.getInt("idPerfil"));
                u.setNomePerfil(rs.getString("nomePerfil"));
                u.setUsername(rs.getString("username"));
                lista.add(u);
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao listar utilizadores: " + e.getMessage());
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

    public Utilizador autenticar(String username, String senha) throws ExceptionDAO {
        String sql = "SELECT u.idUser, u.nome, u.apelido, u.senha, u.idPerfil, p.nomePerfil, u.username " +
                     "FROM utilizador u LEFT JOIN perfil p ON u.idPerfil = p.idPerfil " +
                     "WHERE u.username=? AND u.senha=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, senha);
            rs = pst.executeQuery();

            if (rs.next()) {
                Utilizador u = new Utilizador();
                u.setIdUser(rs.getInt("idUser"));
                u.setNome(rs.getString("nome"));
                u.setApelido(rs.getString("apelido"));
                u.setSenha(rs.getString("senha"));
                u.setIdPerfil(rs.getInt("idPerfil"));
                u.setNomePerfil(rs.getString("nomePerfil"));
                u.setUsername(rs.getString("username"));
                return u;
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao autenticar: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
        return null;
    }

    public boolean alterarSenha(String username, String senhaAntiga, String senhaNova) throws ExceptionDAO {
        String sqlVerifica = "SELECT * FROM utilizador WHERE username=? AND senha=?";
        PreparedStatement pstVerifica = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pstVerifica = connection.prepareStatement(sqlVerifica);
            pstVerifica.setString(1, username);
            pstVerifica.setString(2, senhaAntiga);
            rs = pstVerifica.executeQuery();

            if (rs.next()) {
                String sqlUpdate = "UPDATE utilizador SET senha=? WHERE username=?";
                PreparedStatement pstUpdate = connection.prepareStatement(sqlUpdate);
                pstUpdate.setString(1, senhaNova);
                pstUpdate.setString(2, username);
                pstUpdate.executeUpdate();
                pstUpdate.close();
                return true;
            }

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao alterar senha: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstVerifica != null) pstVerifica.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean resetarSenha(String username) throws ExceptionDAO {
        String novaSenha = username.substring(0, 1).toUpperCase() + "321";
        String sql = "UPDATE utilizador SET senha=? WHERE username=?";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setString(1, novaSenha);
            pst.setString(2, username);
            pst.executeUpdate();
            return true;

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao resetar senha: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public boolean existeUtilizador(String username) throws ExceptionDAO {
        String sql = "SELECT * FROM utilizador WHERE username=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setString(1, username);
            rs = pst.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao verificar utilizador: " + e.getMessage());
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