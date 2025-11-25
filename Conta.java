/**
 * Representa uma conta bancária no sistema.
 * <p>
 * Esta classe é um POJO (Plain Old Java Object) que armazena
 * os dados de titular, senha e saldo.
 * </p>
 * @author DevGege
 * @version 1.0
 */

public class Conta {
    /** Nome do titular da conta (Login). */
    private String titular;
    /** Senha do usuário para autenticação. */
    private String senha;
    /** Saldo atual da conta em reais. */
    private double saldo;

    /**
     * Construtor padrão.
     */

    public Conta() {}

    /**
     * Construtor completo para inicializar a conta.
     * @param titular O login/nome do usuário.
     * @param senha A senha de acesso.
     * @param saldo O valor inicial da conta.
     */

    public Conta(String titular, String senha, double saldo) {
        this.titular = titular;
        this.senha = senha;
        this.saldo = saldo;
    }

    /**
     * Obtém o nome do titular.
     * @return String contendo o login.
     */

    public String getTitular() { return titular; }

    /**
     * Define o nome do titular.
     * @param titular O novo login.
     */

    public void setTitular(String titular) { this.titular = titular; }

    /**
     * Obtém a senha atual.
     * @return A senha.
     */
    
    public String getSenha() { return senha; }

    /**
     * Define a senha da conta.
     * @param senha A nova senha.
     */

    public void setSenha(String senha) { this.senha = senha; }

    /**
     * Obtém o saldo atual.
     * @return O valor do saldo em double.
     */

    public double getSaldo() { return saldo; }

    /**
     * Define o saldo da conta.
     * @param saldo O novo valor do saldo.
     */
    
    public void setSaldo(double saldo) { this.saldo = saldo; }
}
