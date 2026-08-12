package model;

import java.util.ArrayList;
import java.util.Date;
import dao.VendaDAO;
import dao.ExceptionDAO;

public class Venda {
    private int idVenda;
    private Date dataVenda;
    private double comissaoGerada;
    private Vendedor vendedor;
    private int idCliente;
    private String nomeCliente;  // ← ADICIONAR
    private ArrayList<VendaProduto> itens;

    public Venda() {
        itens = new ArrayList<>();
    }

    public Venda(int idVenda, Date dataVenda, double comissaoGerada, 
                 Vendedor vendedor, int idCliente, ArrayList<VendaProduto> itens) {
        this.idVenda = idVenda;
        this.dataVenda = dataVenda;
        this.comissaoGerada = comissaoGerada;
        this.vendedor = vendedor;
        this.idCliente = idCliente;
        this.itens = itens != null ? itens : new ArrayList<>();
    }

    

    public int getIdVenda() {
		return idVenda;
	}

	public void setIdVenda(int idVenda) {
		this.idVenda = idVenda;
	}

	public Date getDataVenda() {
		return dataVenda;
	}

	public void setDataVenda(Date dataVenda) {
		this.dataVenda = dataVenda;
	}

	public double getComissaoGerada() {
		return comissaoGerada;
	}

	public void setComissaoGerada(double comissaoGerada) {
		this.comissaoGerada = comissaoGerada;
	}

	public Vendedor getVendedor() {
		return vendedor;
	}

	public void setVendedor(Vendedor vendedor) {
		this.vendedor = vendedor;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public ArrayList<VendaProduto> getItens() {
		return itens;
	}

	public void setItens(ArrayList<VendaProduto> itens) {
		this.itens = itens;
	}
	
	

	public void cadastrarVenda(Venda venda) throws ExceptionDAO {
        new VendaDAO().cadastrarVenda(venda);
    }

    public ArrayList<Venda> listarVendas() throws ExceptionDAO {
        return new VendaDAO().listarVendas();
    }

    public void removerVenda(int id) throws ExceptionDAO {
        new VendaDAO().removerVenda(id);
    }

    public double getTotal() {
        double total = 0;
        for (VendaProduto item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }
}