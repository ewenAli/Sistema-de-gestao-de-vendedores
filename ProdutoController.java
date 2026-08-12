package controller;

import java.util.ArrayList;
import dao.ProdutoDAO;
import dao.ExceptionDAO;
import model.Produto;
import model.Fornecedor;

public class ProdutoController {

   
    public boolean cadastrarProduto(int idProduto, String nome, int codigoProduto, double precoUnitario, String unidadeMedida, Fornecedor fornecedor) throws ExceptionDAO {
        
        if (nome != null && nome.length() > 0 && codigoProduto > 0 && precoUnitario > 0 &&
            unidadeMedida != null && unidadeMedida.length() > 0 && fornecedor != null && fornecedor.getIdFornecedor() > 0) {
            Produto produto = new Produto(idProduto, nome, codigoProduto, precoUnitario, unidadeMedida, fornecedor);
            produto.cadastrarProduto(produto);
            return true;
        }
        return false;
    }

   
    public ArrayList<Produto> listarProdutos() throws ExceptionDAO {
        return new ProdutoDAO().listarProdutos();
    }

    
    public boolean alterarProduto(int idProduto, String nome, int codigoProduto, double precoUnitario, String unidadeMedida, Fornecedor fornecedor) throws ExceptionDAO {
        if (idProduto > 0 && nome != null && nome.length() > 0 && codigoProduto > 0 && precoUnitario > 0 &&
            unidadeMedida != null && unidadeMedida.length() > 0 && fornecedor != null && fornecedor.getIdFornecedor() > 0) {
            Produto produto = new Produto(idProduto, nome, codigoProduto, precoUnitario, unidadeMedida, fornecedor);
            produto.alterarProduto(produto);
            return true;
        }
        return false;
    }

    
    public boolean removerProduto(int idProduto) throws ExceptionDAO {
        if (idProduto > 0) {
            new ProdutoDAO().removerProduto(idProduto);
            return true;
        }
        return false;
    }
    
    public Produto buscarProdutoPorId(int id) throws ExceptionDAO {
        if (id > 0) {
            return new ProdutoDAO().buscarProdutoPorId(id);
        }
        return null;
    }
}