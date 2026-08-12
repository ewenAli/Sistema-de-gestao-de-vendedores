package controller;


import dao.ExceptionDAO;
import model.VendaProduto;

public class VendaProdutoController {

    public boolean cadastrarVendaProduto(int idVenda, int idProduto, double precoUnitario, int quantidade) throws ExceptionDAO {
        if (idVenda > 0 && idProduto > 0 && precoUnitario > 0 && quantidade > 0) {
            VendaProduto vendaProduto = new VendaProduto();
            vendaProduto.setIdVenda(idVenda);
            vendaProduto.setIdProduto(idProduto);
            vendaProduto.setPrecoUnitario(precoUnitario);
            vendaProduto.setQuantidade(quantidade);
            vendaProduto.cadastrarVendaProduto(vendaProduto);
            return true;
        }
        return false;
    }
}