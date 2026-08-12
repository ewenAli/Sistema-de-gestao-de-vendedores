package model;

import dao.ExceptionDAO;
import dao.UtilizadorDAO;
import java.util.ArrayList;

public class Utilizador {
    private int idUser;
    private String nome;
    private String apelido;
    private String senha;
    private int idPerfil;
    private String nomePerfil;
    private String username;

    public Utilizador() {}

    public Utilizador(int idUser, String nome, String apelido, String senha, 
                      int idPerfil, String nomePerfil, String username) {
        this.idUser = idUser;
        this.nome = nome;
        this.apelido = apelido;
        this.senha = senha;
        this.idPerfil = idPerfil;
        this.nomePerfil = nomePerfil;
        this.username = username;
    }


    public int getIdUser() {
		return idUser;
	}

	public void setIdUser(int idUser) {
		this.idUser = idUser;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getApelido() {
		return apelido;
	}

	public void setApelido(String apelido) {
		this.apelido = apelido;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public int getIdPerfil() {
		return idPerfil;
	}

	public void setIdPerfil(int idPerfil) {
		this.idPerfil = idPerfil;
	}

	public String getNomePerfil() {
		return nomePerfil;
	}

	public void setNomePerfil(String nomePerfil) {
		this.nomePerfil = nomePerfil;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	
    public void cadastrarUtilizador(Utilizador utilizador) throws ExceptionDAO {
        new UtilizadorDAO().cadastrarUtilizador(utilizador);
    }

    public ArrayList<Utilizador> listarUtilizadores() throws ExceptionDAO {
        return new UtilizadorDAO().listarUtilizadores();
    }

    public void alterarUtilizador(Utilizador utilizador) throws ExceptionDAO {
        new UtilizadorDAO().alterarUtilizador(utilizador);
    }

    public void removerUtilizador(int id) throws ExceptionDAO {
        new UtilizadorDAO().removerUtilizador(id);
    }
}