package projeto.banco.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    // Caminho direto para o banco 'hotel_db' que criamos
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    
    // O usuário felipe e a senha hotel123 que configuramos
    private static final String USER = "felipe"; 
    private static final String PASSWORD = "hotel123"; 

    public static Connection createConnection() throws SQLException {
        try {
            // Garante que o driver que o Gradle baixou seja carregado
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver do MySQL não encontrado pelo Gradle!", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}