# BancoJavaPro ☕ 🏦

Sistema bancário desenvolvido em Java 21 puro (sem frameworks), utilizando arquitetura **MVC** e padrão **DAO** com persistência em **MySQL**.

Este projeto demonstra a aplicação de boas práticas de Engenharia de Software e DevOps, incluindo encapsulamento, tratamento de exceções, JavaDoc e CI/CD.

## 🚀 Tecnologias
- **Linguagem:** Java 21 (OpenJDK)
- **Banco de Dados:** MySQL 8
- **Driver:** JDBC (MySQL Connector 8.3.0)
- **Automação:** GitHub Actions (CI Gatekeeper)

## ⚙️ Arquitetura
O projeto foi refatorado de um script monolítico para uma arquitetura em camadas:
- **Model:** Entidade `Conta` (POJO).
- **View:** Interação via terminal na classe `App`.
- **Controller/DAO:** Regras de negócio e acesso ao banco em `ContaDAO`.
- **Infra:** Configuração de conexão Singleton em `ConexaoFactory`.

## 📦 Como Rodar Localmente

### Pré-requisitos
1. MySQL rodando com o banco `banco_java`.
2. JDK 21 instalado.

### Passo a Passo
1. Clone o repositório.
2. Configure o banco de dados (script SQL disponível no CI).
3. Compile e execute:

```bash
# Compilar (incluindo dependências na pasta lib)
javac -cp .:lib/mysql-connector-j-8.3.0.jar *.java

# Executar
java -cp .:lib/mysql-connector-j-8.3.0.jar App
