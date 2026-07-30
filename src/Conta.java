// ============================================================================
// CLASSE: Conta
// ----------------------------------------------------------------------------
// Esta é a SUPERCLASSE (classe mãe) do sistema bancário.
//
// Ela representa uma conta bancária genérica.
//
// As classes ContaCorrente e ContaPoupanca irão HERDAR tudo desta classe.
//
// Conceitos aprendidos:
// ✔ Classe
// ✔ Objeto
// ✔ Atributos
// ✔ Métodos
// ✔ Construtor
// ✔ Encapsulamento
// ============================================================================

public class Conta {

    // ========================================================================
    // ATRIBUTOS
    // ------------------------------------------------------------------------
    // Os atributos armazenam as informações da conta.
    //
    // private = Encapsulamento
    // Somente esta classe pode acessar diretamente esses atributos.
    // ========================================================================

    private int numero;          // Número da conta
    private String titular;      // Nome do titular da conta
    private double saldo;        // Saldo disponível

    // ========================================================================
    // CONSTRUTOR
    // ------------------------------------------------------------------------
    // O construtor é executado automaticamente quando criamos um objeto.
    //
    // Exemplo:
    //
    // Conta conta = new Conta(1001, "Fabiane");
    //
    // Resultado:
    // numero = 1001
    // titular = "Fabiane"
    // saldo = 0
    // ========================================================================

    public Conta(int numero, String titular) {

        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;

    }

    // ========================================================================
    // MÉTODO DEPOSITAR
    // ------------------------------------------------------------------------
    // Adiciona dinheiro ao saldo da conta.
    //
    // Só permite valores maiores que zero.
    // ========================================================================

    public void depositar(double valor) {

        if (valor > 0) {

            saldo += valor;

            System.out.println("==================================");
            System.out.println("Depósito realizado com sucesso!");
            System.out.println("Valor depositado: R$ " + valor);
            System.out.println("Saldo atual: R$ " + saldo);
            System.out.println("==================================");

        } else {

            System.out.println("Valor inválido para depósito.");

        }

    }

    // ========================================================================
    // MÉTODO SACAR
    // ------------------------------------------------------------------------
    // Verifica se existe saldo suficiente.
    //
    // Se existir:
    //     diminui o saldo
    //
    // Caso contrário:
    //     informa saldo insuficiente.
    //
    // O método retorna:
    //
    // true  -> saque realizado
    // false -> saque não realizado
    // ========================================================================

    public boolean sacar(double valor) {

        if (valor <= saldo) {

            saldo -= valor;

            System.out.println("==================================");
            System.out.println("Saque realizado com sucesso!");
            System.out.println("Valor sacado: R$ " + valor);
            System.out.println("Saldo restante: R$ " + saldo);
            System.out.println("==================================");

            return true;

        } else {

            System.out.println("==================================");
            System.out.println("Saldo insuficiente!");
            System.out.println("Saldo disponível: R$ " + saldo);
            System.out.println("==================================");

            return false;

        }

    }

    // ========================================================================
    // CONSULTAR SALDO
    // ------------------------------------------------------------------------
    // Apenas mostra o saldo da conta.
    // ========================================================================

    public void consultarSaldo() {

        System.out.println("==================================");
        System.out.println("Saldo da conta");
        System.out.println("R$ " + saldo);
        System.out.println("==================================");

    }

    // ========================================================================
    // GETTERS
    // ------------------------------------------------------------------------
    // Os Getters permitem acessar atributos privados.
    //
    // Eles são usados pelas classes filhas e pela classe Main.
    // ========================================================================

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // ========================================================================
    // SETTER
    // ------------------------------------------------------------------------
    // Permite alterar o saldo.
    //
    // Será utilizado pelas classes filhas.
    // ========================================================================

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // ========================================================================
    // TOSTRING()
    // ------------------------------------------------------------------------
    // Sobrescreve o método padrão da classe Object.
    //
    // Quando usamos:
    //
    // System.out.println(conta);
    //
    // este método será chamado automaticamente.
    // ========================================================================

    @Override
    public String toString() {

        return "Conta{" +
                "numero=" + numero +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                '}';

    }

}