public class ContaEspecial extends Conta {
    private double chequeEspecial;

    public ContaEspecial(int numeroConta, String agencia, double saldoInicial, Cliente cliente, double chequeEspecial) {
        super(numeroConta, agencia, saldoInicial, cliente);
        this.chequeEspecial = chequeEspecial;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && (saldo + chequeEspecial) >= valor) {
            saldo = saldo - valor;
            return true;
        } else {
            return false;
        }
    }

    public double getChequeEspecial() {
        return chequeEspecial;
    }
}
