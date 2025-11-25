import java.io.Console;
import java.util.Scanner;
import java.util.Locale;

/**
 * Classe principal da aplicação (View).
 * Gerencia a interação com o usuário via terminal e controla o fluxo do programa.
 * @author DevGege
 */

public class App {
    private static Scanner scanner = new Scanner(System.in);
    private static ContaDAO dao = new ContaDAO();
    private static Conta contaLogada = null;

    /**
     * Construtor padrão da aplicação.
     */
    public App() {}

    /**
     * Ponto de entrada do programa.
     * @param args Argumentos de linha de comando (não utilizados).
     */

    public static void main(String[] args) {
        scanner.useLocale(Locale.US);
        
        while (true) {
            System.out.println("\n=== BANCO JAVA PRO ===");
            if (contaLogada == null) {
                System.out.println("1. Criar Conta");
                System.out.println("2. Login");
                System.out.println("3. Sair");
            } else {
                System.out.println("4. Ver Saldo");
                System.out.println("5. Depositar");
                System.out.println("6. Sacar");
                System.out.println("7. Logout");
            }
            System.out.print("Opção: ");
            int op = lerOpcao();

            if (op == 3) break;
            processarOpcao(op);
        }
    }

    private static int lerOpcao() {
        try {
            int op = Integer.parseInt(scanner.nextLine());
            return op;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static void processarOpcao(int op) {
        switch (op) {
            case 1: criarConta(); break;
            case 2: logar(); break;
            case 4: 
                if (verificarLogado()) System.out.printf("Saldo: R$ %.2f%n", contaLogada.getSaldo()); 
                break;
            case 5: 
                if (verificarLogado()) realizarTransacao("DEPOSITO"); 
                break;
            case 6: 
                if (verificarLogado()) realizarTransacao("SAQUE"); 
                break;
            case 7: 
                contaLogada = null; 
                System.out.println("Deslogado."); 
                break;
        }
    }

    private static void criarConta() {
        System.out.print("Login desejado: ");
        String login = scanner.nextLine();
        String senha = lerSenhaSegura("Crie sua senha: ");
        
        Conta nova = new Conta(login, senha, 0.0);
        dao.salvar(nova);
        System.out.println("Conta criada! Faça login para continuar.");
    }

    private static void logar() {
        System.out.print("Login: ");
        String login = scanner.nextLine();
        String senha = lerSenhaSegura("Senha: ");

        Conta conta = dao.buscarPorLogin(login);
        
        if (conta != null && conta.getSenha().equals(senha)) {
            contaLogada = conta;
            System.out.println("Bem-vindo, " + conta.getTitular());
        } else {
            System.out.println("Login inválido.");
        }
    }

    private static void realizarTransacao(String tipo) {
        System.out.print("Valor: ");
        try {
            double valor = Double.parseDouble(scanner.nextLine());
            
            if (tipo.equals("DEPOSITO")) {
                contaLogada.setSaldo(contaLogada.getSaldo() + valor);
            } else if (tipo.equals("SAQUE")) {
                if (contaLogada.getSaldo() >= valor) {
                    contaLogada.setSaldo(contaLogada.getSaldo() - valor);
                } else {
                    System.out.println("Saldo insuficiente.");
                    return;
                }
            }
            dao.atualizarSaldo(contaLogada);
            System.out.println("Sucesso! Novo saldo: " + contaLogada.getSaldo());

        } catch (NumberFormatException e) {
            System.out.println("Valor inválido.");
        }
    }
    
    // Método para ler senha sem mostrar na tela (Estilo Linux)
    private static String lerSenhaSegura(String mensagem) {
        Console console = System.console();
        if (console == null) {
            // Fallback para IDEs que não suportam console oculto
            System.out.print(mensagem + "(Visível): ");
            return scanner.nextLine();
        }
        System.out.print(mensagem);
        char[] senhaArray = console.readPassword();
        return new String(senhaArray);
    }

    private static boolean verificarLogado() {
        if (contaLogada == null) {
            System.out.println("Você precisa estar logado!");
            return false;
        }
        return true;
    }
}
