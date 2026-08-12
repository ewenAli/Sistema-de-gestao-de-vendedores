package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    public Connection getConnection() {
        Connection conn = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        try {
            
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gestao_vendedor?useSSL=false&allowPublicKeyRetrieval=true", 
                "root", 
                "ewenali10"
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return conn;
    }
}