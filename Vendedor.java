package model;

import java.util.ArrayList;
import dao.ExceptionDAO;
import dao.VendedorDAO;

public class Vendedor {
    private int codigoVendedor;
    private String nome;
    private String contacto;
    private String genero;
    private String estadoCivil;
    private int diasTrabalhados;
    private ArrayList<Venda> vendas= new ArrayList<Venda>();

    public Vendedor() {
        
    }

    public Vendedor(int codigoVendedor, String nome, String contacto, String genero, 
                    String estadoCivil, int diasTrabalhados) {
        this.codigoVendedor = codigoVendedor;
        this.nome = nome;
        this.contacto = contacto;
        this.genero = genero;
        this.estadoCivil = estadoCivil;
        this.diasTrabalhados = diasTrabalhados;
        
    }

    

    public int getCodigoVendedor() {
		return codigoVendedor;
	}

	public void setCodigoVendedor(int codigoVendedor) {
		this.codigoVendedor = codigoVendedor;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getContacto() {
		return contacto;
	}

	public void setContacto(String contacto) {
		this.contacto = contacto;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getEstadoCivil() {
		return estadoCivil;
	}

	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	public int getDiasTrabalhados() {
		return diasTrabalhados;
	}

	public void setDiasTrabalhados(int diasTrabalhados) {
		this.diasTrabalhados = diasTrabalhados;
	}

	public ArrayList<Venda> getVendas() {
		return vendas;
	}

	public void setVendas(ArrayList<Venda> vendas) {
		this.vendas = vendas;
	}

	
    public void cadastrarVendedor(Vendedor vendedor) throws ExceptionDAO {
        new VendedorDAO().cadastrarVendedor(vendedor);
    }

    public ArrayList<Vendedor> listarVendedores() throws ExceptionDAO {
        return new VendedorDAO().listarVendedores();
    }

    public void alterarVendedor(Vendedor vendedor) throws ExceptionDAO {
        new VendedorDAO().alterarVendedor(vendedor);
    }

    public void removerVendedor(int codigo) throws ExceptionDAO {
        new VendedorDAO().removerVendedor(codigo);
    }
}