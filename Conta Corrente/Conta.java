public class Conta {
    private int numeroConta;
    private String agencia;
    protected double saldo;
    private Cliente cliente;

    public Conta(int numeroConta, String agencia, double saldoInicial, Cliente cliente) {
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldoInicial;
        this.cliente = cliente;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo = saldo - valor;
            return true;
        } else {
            return false;
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
        }
    }

    public boolean transferir(Conta contaDestino, double valor) {
        if (sacar(valor)) {
            contaDestino.depositar(valor);
            return true;
        } else {
            return false;
        }
    }

    public void exibirExtrato() {
        System.out.println("\n--- Extrato da Conta ---");
        System.out.println("Numero da Conta: " + numeroConta);
        System.out.println("Agencia: " + agencia);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("------------------------\n");
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
