package controller;

import java.util.ArrayList;
import dao.ExceptionDAO;
import dao.UtilizadorDAO;
import model.Utilizador;

public class UtilizadorController {

    public boolean cadastrarUtilizador(int idUser, String nome, String apelido, String senha, int idPerfil, String nomePerfil, String username) throws ExceptionDAO {
        if (nome != null && nome.length() > 0 && apelido != null && apelido.length() > 0 &&
            senha != null && senha.length() > 0 && idPerfil > 0 && nomePerfil != null && nomePerfil.length() > 0 &&
            username != null && username.length() > 0) {
            Utilizador utilizador = new Utilizador(idUser, nome, apelido, senha, idPerfil, nomePerfil, username);
            utilizador.cadastrarUtilizador(utilizador);
            return true;
        }
        return false;
    }

    public ArrayList<Utilizador> listarUtilizadores() throws ExceptionDAO {
        return new UtilizadorDAO().listarUtilizadores();
    }

    public boolean alterarUtilizador(int idUser, String nome, String apelido, String senha, int idPerfil, String nomePerfil, String username) throws ExceptionDAO {
        if (idUser > 0 && nome != null && nome.length() > 0 && apelido != null && apelido.length() > 0 &&
            senha != null && senha.length() > 0 && idPerfil > 0 && nomePerfil != null && nomePerfil.length() > 0 &&
            username != null && username.length() > 0) {
            Utilizador utilizador = new Utilizador(idUser, nome, apelido, senha, idPerfil, nomePerfil, username);
            utilizador.alterarUtilizador(utilizador);
            return true;
        }
        return false;
    }

    public boolean removerUtilizador(int idUser) throws ExceptionDAO {
        if (idUser > 0) {
            new UtilizadorDAO().removerUtilizador(idUser);
            return true;
        }
        return false;
    }

    public Utilizador autenticar(String username, String senha) throws ExceptionDAO {
        if (username != null && username.length() > 0 && senha != null && senha.length() > 0) {
            return new UtilizadorDAO().autenticar(username, senha);
        }
        return null;
    }

    public boolean alterarSenha(String username, String senhaAntiga, String senhaNova) throws ExceptionDAO {
        if (username != null && username.length() > 0 && senhaAntiga != null && senhaAntiga.length() > 0 &&
            senhaNova != null && senhaNova.length() > 0 && senhaNova.length() >= 4 && !senhaNova.equals(senhaAntiga)) {
            return new UtilizadorDAO().alterarSenha(username, senhaAntiga, senhaNova);
        }
        return false;
    }

    public boolean resetarSenha(String username) throws ExceptionDAO {
        if (username != null && username.length() > 0) {
            return new UtilizadorDAO().resetarSenha(username);
        }
        return false;
    }

    public boolean existeUtilizador(String username) throws ExceptionDAO {
        if (username != null && username.length() > 0) {
            return new UtilizadorDAO().existeUtilizador(username);
        }
        return false;
    }
}