package model;

import java.util.ArrayList;
import dao.ProdutoDAO;
import dao.ExceptionDAO;

public class Produto {
    private int idProduto;
    private String nome;
    private int codigoProduto;
    private double precoUnitario;
    private String unidadeMedida;
    private Fornecedor fornecedor;
    private ArrayList<VendaProduto> linhas;

    public Produto() {
        linhas = new ArrayList<>();
    }

    public Produto(int idProduto, String nome, int codigoProduto, double precoUnitario, 
                   String unidadeMedida, Fornecedor fornecedor) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.codigoProduto = codigoProduto;
        this.precoUnitario = precoUnitario;
        this.unidadeMedida = unidadeMedida;
        this.fornecedor = fornecedor;
        linhas = new ArrayList<>();
    }

    public int getIdProduto() {
		return idProduto;
	}

	public void setIdProduto(int idProduto) {
		this.idProduto = idProduto;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCodigoProduto() {
		return codigoProduto;
	}

	public void setCodigoProduto(int codigoProduto) {
		this.codigoProduto = codigoProduto;
	}

	public double getPrecoUnitario() {
		return precoUnitario;
	}

	public void setPrecoUnitario(double precoUnitario) {
		this.precoUnitario = precoUnitario;
	}

	public String getUnidadeMedida() {
		return unidadeMedida;
	}

	public void setUnidadeMedida(String unidadeMedida) {
		this.unidadeMedida = unidadeMedida;
	}

	public Fornecedor getFornecedor() {
		return fornecedor;
	}

	public void setFornecedor(Fornecedor fornecedor) {
		this.fornecedor = fornecedor;
	}

	public ArrayList<VendaProduto> getLinhas() {
		return linhas;
	}

	public void setLinhas(ArrayList<VendaProduto> linhas) {
		this.linhas = linhas;
	}

	
    public void cadastrarProduto(Produto produto) throws ExceptionDAO {
        new ProdutoDAO().cadastrarProduto(produto);
    }

    public ArrayList<Produto> listarProdutos() throws ExceptionDAO {
        return new ProdutoDAO().listarProdutos();
    }

    public void alterarProduto(Produto produto) throws ExceptionDAO {
        new ProdutoDAO().alterarProduto(produto);
    }

    public void removerProduto(int id) throws ExceptionDAO {
        new ProdutoDAO().removerProduto(id);
    }
}