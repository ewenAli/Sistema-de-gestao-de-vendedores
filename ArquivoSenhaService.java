package service;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class ArquivoSenhaService {
    
    private static final String PASTA = "senhas_usuarios/";
    
    public ArquivoSenhaService() {
        criarPasta();
    }
    
    private void criarPasta() {
        File pasta = new File(PASTA);
        if (!pasta.exists()) {
            pasta.mkdirs();
        }
    }
    
    public void salvarSenha(String nome, String username, String senha, String perfil) {
        try {
            String nomeArquivo = PASTA + username.toLowerCase() + ".txt";
            FileWriter fw = new FileWriter(nomeArquivo);
            PrintWriter pw = new PrintWriter(fw);
          
            pw.println("Nome: " + nome);
            pw.println("Username: " + username.toLowerCase());
            pw.println("Senha: " + senha);
            pw.println("Perfil: " + perfil);
            
            
            
            pw.close();
            fw.close();
            
        } catch (Exception e) {
            System.out.println("Erro ao salvar senha: " + e.getMessage());
        }
    }
}