// ============================================================================
// CLASSE: Main
// ----------------------------------------------------------------------------
// Esta é a classe principal do programa.
//
// É aqui que o programa começa a executar.
//
// Vamos criar objetos das classes:
//
// ✔ ContaCorrente
// ✔ ContaPoupanca
//
// Depois vamos testar todos os métodos.
// ============================================================================

public class Main {

    // ========================================================================
    // MÉTODO MAIN
    // ------------------------------------------------------------------------
    // Todo programa Java começa por aqui.
    // ========================================================================

    public static void main(String[] args) {

        // ====================================================================
        // CRIANDO UMA CONTA CORRENTE
        // ====================================================================

        ContaCorrente contaCorrente =
                new ContaCorrente(
                        1001,
                        "Fabiane",
                        500);

        System.out.println("========================================");
        System.out.println("CRIANDO CONTA CORRENTE");
        System.out.println("========================================");

        // Deposita dinheiro
        contaCorrente.depositar(1000);

        // Consulta saldo
        contaCorrente.consultarSaldo();

        // Saque utilizando saldo + cheque especial
        contaCorrente.sacar(1200);

        // Consulta saldo novamente
        contaCorrente.consultarSaldo();

        // Exibe todos os dados da conta
        System.out.println(contaCorrente);

        // ====================================================================
        // CRIANDO UMA CONTA POUPANÇA
        // ====================================================================

        ContaPoupanca contaPoupanca =
                new ContaPoupanca(
                        2001,
                        "Maria",
                        0.01);

        System.out.println("\n========================================");
        System.out.println("CRIANDO CONTA POUPANÇA");
        System.out.println("========================================");

        // Deposita dinheiro
        contaPoupanca.depositar(2000);

        // Consulta saldo
        contaPoupanca.consultarSaldo();

        // Aplica rendimento
        contaPoupanca.aplicarRendimento();

        // Consulta saldo novamente
        contaPoupanca.consultarSaldo();

        // Exibe os dados completos
        System.out.println(contaPoupanca);

        // ====================================================================
        // FIM DO PROGRAMA
        // ====================================================================

        System.out.println("\n========================================");
        System.out.println("PROGRAMA FINALIZADO");
        System.out.println("========================================");

    }

}