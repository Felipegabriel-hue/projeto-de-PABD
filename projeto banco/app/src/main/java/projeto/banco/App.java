package projeto.banco;

import projeto.banco.factory.ConnectionFactory;
import java.sql.Connection;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        System.out.println("Tentando conectar o Java ao MySQL...");
        
        try (Connection conn = ConnectionFactory.createConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("\n=============================================");
                System.out.println(" 🎉 CONEXÃO REALIZADA COM SUCESSO!");
                System.out.println(" O Java agora consegue comunicar com o SQL!");
                System.out.println("=============================================\n");
            }
        } catch (SQLException e) {
            System.err.println("\n❌ Erro de conexão no Java: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
