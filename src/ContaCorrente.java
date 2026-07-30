// ============================================================================
// CLASSE: ContaCorrente
// ----------------------------------------------------------------------------
// Esta é uma CLASSE FILHA da classe Conta.
//
// Ela herda:
// ✔ número
// ✔ titular
// ✔ saldo
// ✔ depositar()
// ✔ consultarSaldo()
// ✔ getters e setters
//
// Além disso, possui uma característica própria:
// ✔ cheque especial
//
// Conceitos utilizados:
// ✔ Herança (extends)
// ✔ super()
// ✔ @Override
// ============================================================================

public class ContaCorrente extends Conta {

    // ========================================================================
    // ATRIBUTO
    // ------------------------------------------------------------------------
    // Valor disponível no cheque especial.
    // ========================================================================

    private double limiteChequeEspecial;

    // ========================================================================
    // CONSTRUTOR
    // ------------------------------------------------------------------------
    // O construtor da classe filha precisa chamar o construtor da classe mãe.
    //
    // Isso é feito utilizando:
    //
    // super(...)
    //
    // Depois inicializamos o atributo da própria classe.
    // ========================================================================

    public ContaCorrente(int numero, String titular, double limiteChequeEspecial) {

        // Chama o construtor da classe Conta
        super(numero, titular);

        // Inicializa o limite do cheque especial
        this.limiteChequeEspecial = limiteChequeEspecial;

    }

    // ========================================================================
    // GETTER
    // ------------------------------------------------------------------------
    // Retorna o valor disponível do cheque especial.
    // ========================================================================

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    // ========================================================================
    // SETTER
    // ------------------------------------------------------------------------
    // Permite alterar o limite do cheque especial.
    // ========================================================================

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    // ========================================================================
    // SACAR
    // ------------------------------------------------------------------------
    // Estamos SOBRESCREVENDO o método da classe Conta.
    //
    // A conta corrente pode utilizar o cheque especial.
    //
    // Exemplo:
    //
    // Saldo = R$1000
    // Cheque especial = R$500
    //
    // Total disponível = R$1500
    // ========================================================================

    @Override
    public boolean sacar(double valor) {

        // Soma o saldo com o cheque especial
        double totalDisponivel = getSaldo() + limiteChequeEspecial;

        // Verifica se há dinheiro suficiente
        if (valor <= totalDisponivel) {

            // Caso o saldo seja suficiente
            if (valor <= getSaldo()) {

                setSaldo(getSaldo() - valor);

            } else {

                // Usa todo o saldo da conta
                double restante = valor - getSaldo();

                setSaldo(0);

                // Desconta o restante do cheque especial
                limiteChequeEspecial -= restante;

            }

            System.out.println("\n==============================");
            System.out.println("SAQUE - CONTA CORRENTE");
            System.out.println("==============================");
            System.out.println("Titular: " + getTitular());
            System.out.println("Valor sacado: R$ " + valor);
            System.out.println("Saldo atual: R$ " + getSaldo());
            System.out.println("Cheque especial restante: R$ " + limiteChequeEspecial);

            return true;

        } else {

            System.out.println("\n==============================");
            System.out.println("ERRO");
            System.out.println("==============================");
            System.out.println("Saldo + cheque especial insuficientes.");

            return false;

        }

    }

    // ========================================================================
    // toString()
    // ------------------------------------------------------------------------
    // Mostra todas as informações da conta corrente.
    // ========================================================================

    @Override
    public String toString() {

        return "\n========== CONTA CORRENTE ==========" +
                "\nNúmero...............: " + getNumero() +
                "\nTitular..............: " + getTitular() +
                "\nSaldo................: R$ " + getSaldo() +
                "\nCheque Especial......: R$ " + limiteChequeEspecial;

    }

}