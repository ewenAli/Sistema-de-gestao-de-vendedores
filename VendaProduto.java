package model;

import dao.VendaProdutoDAO;
import dao.ExceptionDAO;

public class VendaProduto {
    private int idVendaProduto;
    private int idVenda;
    private int idProduto;
    private double precoUnitario;
    private int quantidade;

   
    private Produto produto;  
    private Venda venda;     

    public VendaProduto() {}

    public VendaProduto(int idVenda, int idProduto, double precoUnitario, int quantidade) {
        this.idVenda = idVenda;
        this.idProduto = idProduto;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
    }

    
    public VendaProduto(Venda venda, Produto produto, double precoUnitario, int quantidade) {
        this.venda = venda;
        this.produto = produto;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
        if (venda != null) {
            this.idVenda = venda.getIdVenda();
        }
        if (produto != null) {
            this.idProduto = produto.getIdProduto();
        }
    }


    
    public int getIdVendaProduto() {
	return idVendaProduto;
}

public void setIdVendaProduto(int idVendaProduto) {
	this.idVendaProduto = idVendaProduto;
}

public int getIdVenda() {
	return idVenda;
}

public void setIdVenda(int idVenda) {
	this.idVenda = idVenda;
}

public int getIdProduto() {
	return idProduto;
}

public void setIdProduto(int idProduto) {
	this.idProduto = idProduto;
}

public double getPrecoUnitario() {
	return precoUnitario;
}

public void setPrecoUnitario(double precoUnitario) {
	this.precoUnitario = precoUnitario;
}

public int getQuantidade() {
	return quantidade;
}

public void setQuantidade(int quantidade) {
	this.quantidade = quantidade;
}


    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { 
        this.produto = produto; 
        if (produto != null) {
            this.idProduto = produto.getIdProduto();
        }
    }
    
    public Venda getVenda() { return venda; }
    public void setVenda(Venda venda) { 
        this.venda = venda; 
        if (venda != null) {
            this.idVenda = venda.getIdVenda();
        }
    }

    public void cadastrarVendaProduto(VendaProduto vendaProduto) throws ExceptionDAO {
        new VendaProdutoDAO().cadastrarVendaProduto(vendaProduto);
    }

    public double getSubtotal() {
        return precoUnitario * quantidade;
    }
}