package model;

import java.util.ArrayList;
import dao.FornecedorDAO;
import dao.ExceptionDAO;

public class Fornecedor {
    private int idFornecedor;
    private String nome;
    private int codigoFornecedor;
    private String contacto;
    private ArrayList<Produto> produtos;

    public Fornecedor() {
        produtos = new ArrayList<>();
    }

    public Fornecedor(int idFornecedor, String nome, int codigoFornecedor, String contacto) {
        this.idFornecedor = idFornecedor;
        this.nome = nome;
        this.codigoFornecedor = codigoFornecedor;
        this.contacto = contacto;
        produtos = new ArrayList<>();
    }

	public int getIdFornecedor() {
		return idFornecedor;
	}

	public void setIdFornecedor(int idFornecedor) {
		this.idFornecedor = idFornecedor;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCodigoFornecedor() {
		return codigoFornecedor;
	}

	public void setCodigoFornecedor(int codigoFornecedor) {
		this.codigoFornecedor = codigoFornecedor;
	}

	public String getContacto() {
		return contacto;
	}

	public void setContacto(String contacto) {
		this.contacto = contacto;
	}

	public ArrayList<Produto> getProdutos() {
		return produtos;
	}

	public void setProdutos(ArrayList<Produto> produtos) {
		this.produtos = produtos;
	}

	public void cadastrarFornecedor(Fornecedor fornecedor) throws ExceptionDAO {
        new FornecedorDAO().cadastrarFornecedor(fornecedor);
    }

    public ArrayList<Fornecedor> listarFornecedores() throws ExceptionDAO {
        return new FornecedorDAO().listarFornecedores();
    }

    public void alterarFornecedor(Fornecedor fornecedor) throws ExceptionDAO {
        new FornecedorDAO().alterarFornecedor(fornecedor);
    }

    public void removerFornecedor(int id) throws ExceptionDAO {
        new FornecedorDAO().removerFornecedor(id);
    }
    

    
    
    
    
    
    
}