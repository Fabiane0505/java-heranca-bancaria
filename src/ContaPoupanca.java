// ============================================================================
// CLASSE: ContaPoupanca
// ----------------------------------------------------------------------------
// Esta é uma CLASSE FILHA da classe Conta.
//
// Ela herda:
// ✔ número
// ✔ titular
// ✔ saldo
// ✔ depositar()
// ✔ sacar()
// ✔ consultarSaldo()
// ✔ getters e setters
//
// A Conta Poupança possui uma característica própria:
// ✔ Taxa de rendimento
//
// Conceitos utilizados:
// ✔ Herança (extends)
// ✔ super()
// ✔ Método próprio
// ✔ @Override
// ============================================================================

public class ContaPoupanca extends Conta {

    // ========================================================================
    // ATRIBUTO
    // ------------------------------------------------------------------------
    // Guarda a taxa de rendimento da poupança.
    //
    // Exemplo:
    // 0.01 = 1%
    // 0.05 = 5%
    // ========================================================================

    private double taxaRendimento;

    // ========================================================================
    // CONSTRUTOR
    // ------------------------------------------------------------------------
    // Chama o construtor da classe mãe (Conta)
    // e inicializa a taxa de rendimento.
    // ========================================================================

    public ContaPoupanca(int numero, String titular, double taxaRendimento) {

        // Chama o construtor da classe Conta
        super(numero, titular);

        // Inicializa a taxa de rendimento
        this.taxaRendimento = taxaRendimento;

    }

    // ========================================================================
    // GETTER
    // ------------------------------------------------------------------------
    // Retorna a taxa de rendimento.
    // ========================================================================

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    // ========================================================================
    // SETTER
    // ------------------------------------------------------------------------
    // Permite alterar a taxa de rendimento.
    // ========================================================================

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    // ========================================================================
    // APLICAR RENDIMENTO
    // ------------------------------------------------------------------------
    // Calcula o rendimento da poupança.
    //
    // Fórmula:
    //
    // rendimento = saldo × taxa
    //
    // Exemplo:
    //
    // Saldo = R$1000
    // Taxa = 0.01
    //
    // Rendimento = R$10
    //
    // Novo saldo = R$1010
    // ========================================================================

    public void aplicarRendimento() {

        // Calcula o rendimento
        double rendimento = getSaldo() * taxaRendimento;

        // Soma o rendimento ao saldo
        setSaldo(getSaldo() + rendimento);

        System.out.println("\n==============================");
        System.out.println("RENDIMENTO DA POUPANÇA");
        System.out.println("==============================");
        System.out.println("Titular: " + getTitular());
        System.out.println("Taxa de rendimento: " + (taxaRendimento * 100) + "%");
        System.out.println("Rendimento obtido: R$ " + rendimento);
        System.out.println("Novo saldo: R$ " + getSaldo());

    }

    // ========================================================================
    // toString()
    // ------------------------------------------------------------------------
    // Exibe todas as informações da conta poupança.
    // ========================================================================

    @Override
    public String toString() {

        return "\n========== CONTA POUPANÇA ==========" +
                "\nNúmero...............: " + getNumero() +
                "\nTitular..............: " + getTitular() +
                "\nSaldo................: R$ " + getSaldo() +
                "\nTaxa de rendimento...: " + (taxaRendimento * 100) + "%";

    }

}