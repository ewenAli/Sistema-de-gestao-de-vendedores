package controller;

import java.util.ArrayList;
import dao.FornecedorDAO;
import dao.ExceptionDAO;
import model.Fornecedor;

public class FornecedorController {

    
    public boolean cadastrarFornecedor(int idFornecedor, String nome, int codigoFornecedor, String contacto) throws ExceptionDAO {
        try {
			if ( nome != null && nome.length() > 0 && codigoFornecedor > 0 && contacto != null && contacto.length() > 0) {
			    Fornecedor fornecedor = new Fornecedor(idFornecedor, nome, codigoFornecedor, contacto);
			    fornecedor.cadastrarFornecedor(fornecedor);  
			    return true;
			}
		} catch (ExceptionDAO e) {
			
			e.printStackTrace();
		}
        return false;
    }

    
    public ArrayList<Fornecedor> listarFornecedores() throws ExceptionDAO {
        return new FornecedorDAO().listarFornecedores();
    }

    
    public boolean alterarFornecedor(int idFornecedor, String nome, int codigoFornecedor, String contacto) throws ExceptionDAO {
        if (idFornecedor > 0 && nome != null && nome.length() > 0 && codigoFornecedor > 0 && contacto != null && contacto.length() > 0) {
            Fornecedor fornecedor = new Fornecedor(idFornecedor, nome, codigoFornecedor, contacto);
            fornecedor.alterarFornecedor(fornecedor);  
            return true;
        }
        return false;
    }

    
    public boolean removerFornecedor(int idFornecedor) throws ExceptionDAO {
        if (idFornecedor > 0) {
            new FornecedorDAO().removerFornecedor(idFornecedor);
            return true;
        }
        return false;
    }

   
    public Fornecedor buscarFornecedorPorId(int id) throws ExceptionDAO {
        if (id > 0) {
            return new FornecedorDAO().buscarFornecedorPorId(id);
        }
        return null;
    }
}