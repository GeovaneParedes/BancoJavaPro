import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Fábrica de Conexões (Factory Pattern).
 * Centraliza a lógica de conectar ao banco de dados MySQL.
 * @author DevGege
 */

public class ConexaoFactory {
    private static final String URL = "jdbc:mysql://localhost:3306/banco_java";
    private static final String USER = "dev";
    private static final String PASS = "1234";

    /**
     * Construtor privado para evitar instâncias.
     */

    private ConexaoFactory() {}

    /**
     * Abre uma nova conexão com o banco de dados.
     * @return Uma instância de {@link java.sql.Connection}.
     * @throws SQLException caso o banco esteja indisponível ou credenciais erradas.
     */
    public static Connection recuperarConexao() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
