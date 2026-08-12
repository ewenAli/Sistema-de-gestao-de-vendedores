package controller;

import java.util.ArrayList;
import dao.ExceptionDAO;
import dao.VendedorDAO;
import model.Vendedor;

public class VendedorController {

    public boolean cadastrarVendedor(int codigo, String nome, String contacto, String genero, String estadoCivil, int diasTrabalhados) throws ExceptionDAO {
        if (codigo > 0 && nome != null && nome.length() > 0 && contacto != null && contacto.length() > 0 &&
            genero != null && genero.length() > 0 && estadoCivil != null && estadoCivil.length() > 0 && diasTrabalhados > 0) {
            Vendedor vendedor = new Vendedor(codigo, nome, contacto, genero, estadoCivil, diasTrabalhados);
            vendedor.cadastrarVendedor(vendedor);
            return true;
        }
        return false;
    }

    public ArrayList<Vendedor> listarVendedor() throws ExceptionDAO {
        return new VendedorDAO().listarVendedores();
    }

    public boolean alterarVendedor(int codigo, String nome, String contacto, String genero, String estadoCivil, int diasTrabalhados) throws ExceptionDAO {
        if (codigo > 0 && nome != null && nome.length() > 0 && contacto != null && contacto.length() > 0 &&
            genero != null && genero.length() > 0 && estadoCivil != null && estadoCivil.length() > 0 && diasTrabalhados > 0) {
            Vendedor vendedor = new Vendedor(codigo, nome, contacto, genero, estadoCivil, diasTrabalhados);
            vendedor.setCodigoVendedor(codigo);
            vendedor.alterarVendedor(vendedor);
            return true;
        }
        return false;
    }

    public boolean removerVendedor(int codigo) throws ExceptionDAO {
        if (codigo > 0) {
            new VendedorDAO().removerVendedor(codigo);
            return true;
        }
        return false;
    }

    public Vendedor buscarVendedorPorCodigo(int codigo) throws ExceptionDAO {
        if (codigo > 0) {
            return new VendedorDAO().buscarVendedorPorCodigo(codigo);
        }
        return null;
    }

    public boolean existeVendedor(int codigo) throws ExceptionDAO {
        if (codigo > 0) {
            return new VendedorDAO().existeVendedor(codigo);
        }
        return false;
    }
}