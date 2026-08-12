package dao;

import model.VendaProduto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VendaProdutoDAO {

    public void cadastrarVendaProduto(VendaProduto vendaProduto) throws ExceptionDAO {
        String sql = "INSERT INTO venda_produto (idVenda, idProduto, precoUnitario, quantidade) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = null;
        Connection connection = null;

        try {
            connection = new Conexao().getConnection();
            pst = connection.prepareStatement(sql);
            pst.setInt(1, vendaProduto.getIdVenda());
            pst.setInt(2, vendaProduto.getIdProduto());
            pst.setDouble(3, vendaProduto.getPrecoUnitario());
            pst.setInt(4, vendaProduto.getQuantidade());
            pst.executeUpdate();

        } catch (SQLException e) {
            throw new ExceptionDAO("Erro ao cadastrar item da venda: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new ExceptionDAO("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}