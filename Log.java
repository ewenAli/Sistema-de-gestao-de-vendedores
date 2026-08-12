package model;

import java.util.Date;
import java.util.ArrayList;
import dao.LogDAO;
import dao.ExceptionDAO;

public class Log {
    private int idLog;
    private Date dataHora;
    private String acao;
    private String descricao;
    private String username;
    private String perfil;

    public Log() {}

    public Log(String acao, String descricao, String username, String perfil) {
        this.acao = acao;
        this.descricao = descricao;
        this.username = username;
        this.perfil = perfil;
        this.dataHora = new Date();
    }

    public Log(int idLog, Date dataHora, String acao, String descricao, String username, String perfil) {
        this.idLog = idLog;
        this.dataHora = dataHora;
        this.acao = acao;
        this.descricao = descricao;
        this.username = username;
        this.perfil = perfil;
    }

    

    public int getIdLog() {
		return idLog;
	}

	public void setIdLog(int idLog) {
		this.idLog = idLog;
	}

	public Date getDataHora() {
		return dataHora;
	}

	public void setDataHora(Date dataHora) {
		this.dataHora = dataHora;
	}

	public String getAcao() {
		return acao;
	}

	public void setAcao(String acao) {
		this.acao = acao;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPerfil() {
		return perfil;
	}

	public void setPerfil(String perfil) {
		this.perfil = perfil;
	}

	
	
    public void cadastrarLog(Log log) throws ExceptionDAO {
        new LogDAO().cadastrarLog(log);
    }

    public ArrayList<Log> listarLogs() throws ExceptionDAO {
        return new LogDAO().listarLogs();
    }

    public ArrayList<Log> pesquisarLogs(String termo) throws ExceptionDAO {
        return new LogDAO().pesquisarLogs(termo);
    }
}