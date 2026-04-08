public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numeroConta, String agencia, double saldoInicial, PessoaFisica cliente) {
        super(numeroConta, agencia, saldoInicial, cliente);
    }

    public void rendimento() {
        saldo = saldo + (saldo * 0.005);
        System.out.println("Rendimento aplicado! Novo saldo: R$ " + saldo);
    }
}
