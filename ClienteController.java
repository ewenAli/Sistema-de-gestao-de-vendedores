package controller;

import dao.ClienteDAO;
import dao.ExceptionDAO;
import model.Cliente;
import java.util.ArrayList;

public class ClienteController {

    public ArrayList<Cliente> listarClientes() throws ExceptionDAO {
        return new ClienteDAO().listarClientes();
    }

    
    public int criarOuBuscarCliente(String nome) throws ExceptionDAO {
        
        ArrayList<Cliente> clientes = listarClientes();
        for (Cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome.trim())) {
                return c.getIdCliente();  
            }
        }

        
        Cliente novoCliente = new Cliente();
        novoCliente.setNome(nome.trim());
        
        ClienteDAO dao = new ClienteDAO();
        dao.cadastrarCliente(novoCliente);
        
        return novoCliente.getIdCliente();  
    }
}