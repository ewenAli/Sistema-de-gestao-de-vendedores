package controller;

import java.util.ArrayList;
import java.util.Date;
import dao.VendaDAO;
import dao.ExceptionDAO;
import model.Venda;
import model.VendaProduto;
import model.Vendedor;

public class VendaController {

    public boolean cadastrarVenda(int idVenda, Date dataVenda, double comissaoGerada, 
                                  Vendedor vendedor, int idCliente, ArrayList<VendaProduto> itens) throws ExceptionDAO {
        if (dataVenda != null && comissaoGerada >= 0 && 
            vendedor != null && idCliente > 0 && itens != null && !itens.isEmpty()) {
            
            Venda venda = new Venda(idVenda, dataVenda, comissaoGerada, vendedor, idCliente, itens);
            venda.cadastrarVenda(venda);
            return true;
        }
        return false;
    }

    public ArrayList<Venda> listarVendas() throws ExceptionDAO {
        return new VendaDAO().listarVendas();
    }

    public boolean removerVenda(int idVenda) throws ExceptionDAO {
        if (idVenda > 0) {
            new VendaDAO().removerVenda(idVenda);
            return true;
        }
        return false;
    }

    public Venda buscarVendaPorId(int id) throws ExceptionDAO {
        if (id > 0) {
            return new VendaDAO().buscarVendaPorId(id);
        }
        return null;
    }
}