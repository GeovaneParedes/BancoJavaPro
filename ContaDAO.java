import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Classe responsável pelo acesso a dados (DAO) da entidade Conta.
 * Realiza operações de CRUD (Create, Read, Update, Delete) no banco MySQL.
 * @author DevGege
 * @version 1.0
 */
public class ContaDAO {

    /**
     * Construtor padrão para inicializar o DAO.
     */
    public ContaDAO() {
    }

    /**
     * Salva uma nova conta no banco de dados.
     * @param conta Objeto do tipo Conta contendo login, senha e saldo inicial.
     * @throws RuntimeException caso ocorra erro de conexão ou SQL.
     */
    public void salvar(Conta conta) {
        String sql = "INSERT INTO contas (titular, senha, saldo) VALUES (?, ?, ?)";
        
        try (Connection conn = ConexaoFactory.recuperarConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, conta.getTitular());
            stmt.setString(2, conta.getSenha());
            stmt.setDouble(3, conta.getSaldo());
            
            stmt.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar conta: " + e.getMessage());
        }
    }

    /**
     * Busca uma conta pelo login do usuário.
     * @param login A string identificadora do usuário (unique).
     * @return Um objeto Conta se encontrar, ou null se não existir.
     */
    public Conta buscarPorLogin(String login) {
        String sql = "SELECT * FROM contas WHERE titular = ?";
        
        try (Connection conn = ConexaoFactory.recuperarConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, login);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Mapeia o resultado do banco para um Objeto Java
                return new Conta(
                    rs.getString("titular"),
                    rs.getString("senha"),
                    rs.getDouble("saldo")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar conta: " + e.getMessage());
        }
        return null; // Não achou
    }

    /**
     * Atualiza o saldo de uma conta existente no banco.
     * @param conta O objeto conta já com o saldo modificado na memória.
     */
    public void atualizarSaldo(Conta conta) {
        String sql = "UPDATE contas SET saldo = ? WHERE titular = ?";
        
        try (Connection conn = ConexaoFactory.recuperarConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDouble(1, conta.getSaldo());
            stmt.setString(2, conta.getTitular());
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar saldo: " + e.getMessage());
        }
    }
}
