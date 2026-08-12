package controller;

import java.util.ArrayList;
import java.util.Date;
import dao.LogDAO;
import dao.ExceptionDAO;
import model.Log;
import model.Sessao;
import model.Utilizador;

public class LogController {

    public boolean cadastrarLog(int idLog, String acao, String descricao, String username, String perfil, Date dataHora) throws ExceptionDAO {
        if (idLog > 0 && acao != null && acao.length() > 0 && descricao != null && descricao.length() > 0 &&
            username != null && username.length() > 0 && perfil != null && perfil.length() > 0 && dataHora != null) {
            Log log = new Log(idLog, dataHora, acao, descricao, username, perfil);
            log.cadastrarLog(log);
            return true;
        }
        return false;
    }

    public ArrayList<Log> listarLogs() throws ExceptionDAO {
        return new LogDAO().listarLogs();
    }

    public ArrayList<Log> pesquisarLogs(String termo) throws ExceptionDAO {
        if (termo != null && !termo.trim().isEmpty()) {
            return new LogDAO().pesquisarLogs(termo);
        }
        return listarLogs();
    }

    public void registarLog(String acao, String descricao) {
        try {
            Utilizador user = Sessao.getUtilizadorLogado();
            String username = user != null ? user.getUsername() : "SISTEMA";
            String perfil = user != null ? user.getNomePerfil() : "SISTEMA";
            Log log = new Log(acao, descricao, username, perfil);
            log.cadastrarLog(log);
        } catch (ExceptionDAO e) {
            System.out.println("Erro ao registar log: " + e.getMessage());
        }
    }

    public void registarLog(String acao, String descricao, String username, String perfil) {
        try {
            Log log = new Log(acao, descricao, username, perfil);
            log.cadastrarLog(log);
        } catch (ExceptionDAO e) {
            System.out.println("Erro ao registar log: " + e.getMessage());
        }
    }
}