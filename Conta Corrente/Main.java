import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<Conta>();
        int opcao;

        do {
            System.out.println("\n=== MENU BANCO ===");
            System.out.println("1 - Criar Conta Corrente (Pessoa Fisica)");
            System.out.println("2 - Criar Conta Especial (Pessoa Fisica)");
            System.out.println("3 - Criar Conta Poupanca (Pessoa Fisica)");
            System.out.println("4 - Criar Conta Empresarial (Pessoa Juridica)");
            System.out.println("5 - Exibir extrato");
            System.out.println("6 - Sacar");
            System.out.println("7 - Depositar");
            System.out.println("8 - Transferir");
            System.out.println("9 - Aplicar rendimento (Poupanca)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao == 1) {
                PessoaFisica cliente = lerPessoaFisica(entrada);
                System.out.print("Numero da conta: ");
                int numero = entrada.nextInt();
                entrada.nextLine();
                System.out.print("Agencia: ");
                String agencia = entrada.nextLine();
                System.out.print("Saldo inicial: R$ ");
                double saldo = entrada.nextDouble();
                entrada.nextLine();
                contas.add(new ContaCorrente(numero, agencia, saldo, cliente));
                System.out.println("Conta Corrente criada com sucesso!");

            } else if (opcao == 2) {
                PessoaFisica cliente = lerPessoaFisica(entrada);
                System.out.print("Numero da conta: ");
                int numero = entrada.nextInt();
                entrada.nextLine();
                System.out.print("Agencia: ");
                String agencia = entrada.nextLine();
                System.out.print("Saldo inicial: R$ ");
                double saldo = entrada.nextDouble();
                System.out.print("Valor do cheque especial: R$ ");
                double cheque = entrada.nextDouble();
                entrada.nextLine();
                contas.add(new ContaEspecial(numero, agencia, saldo, cliente, cheque));
                System.out.println("Conta Especial criada com sucesso!");

            } else if (opcao == 3) {
                PessoaFisica cliente = lerPessoaFisica(entrada);
                System.out.print("Numero da conta: ");
                int numero = entrada.nextInt();
                entrada.nextLine();
                System.out.print("Agencia: ");
                String agencia = entrada.nextLine();
                System.out.print("Saldo inicial: R$ ");
                double saldo = entrada.nextDouble();
                entrada.nextLine();
                contas.add(new ContaPoupanca(numero, agencia, saldo, cliente));
                System.out.println("Conta Poupanca criada com sucesso!");

            } else if (opcao == 4) {
                PessoaJuridica cliente = lerPessoaJuridica(entrada);
                System.out.print("Numero da conta: ");
                int numero = entrada.nextInt();
                entrada.nextLine();
                System.out.print("Agencia: ");
                String agencia = entrada.nextLine();
                System.out.print("Saldo inicial: R$ ");
                double saldo = entrada.nextDouble();
                System.out.print("Valor do cheque especial: R$ ");
                double cheque = entrada.nextDouble();
                entrada.nextLine();
                contas.add(new ContaEmpresarial(numero, agencia, saldo, cliente, cheque));
                System.out.println("Conta Empresarial criada com sucesso!");

            } else if (opcao == 5) {
                System.out.print("\nNumero da conta: ");
                int numero = entrada.nextInt();
                Conta conta = buscarConta(contas, numero);
                if (conta != null) {
                    conta.exibirExtrato();
                } else {
                    System.out.println("Conta nao encontrada.");
                }

            } else if (opcao == 6) {
                System.out.print("\nNumero da conta: ");
                int numero = entrada.nextInt();
                System.out.print("Valor do saque: R$ ");
                double valor = entrada.nextDouble();
                Conta conta = buscarConta(contas, numero);
                if (conta != null) {
                    if (conta.sacar(valor)) {
                        System.out.println("Saque efetuado com sucesso!");
                    } else {
                        System.out.println("Saque nao efetuado. Saldo insuficiente.");
                    }
                } else {
                    System.out.println("Conta nao encontrada.");
                }

            } else if (opcao == 7) {
                System.out.print("\nNumero da conta: ");
                int numero = entrada.nextInt();
                System.out.print("Valor do deposito: R$ ");
                double valor = entrada.nextDouble();
                Conta conta = buscarConta(contas, numero);
                if (conta != null) {
                    conta.depositar(valor);
                    System.out.println("Deposito realizado com sucesso!");
                } else {
                    System.out.println("Conta nao encontrada.");
                }

            } else if (opcao == 8) {
                System.out.print("\nNumero da conta de origem: ");
                int numeroOrigem = entrada.nextInt();
                System.out.print("Valor da transferencia: R$ ");
                double valor = entrada.nextDouble();
                System.out.print("Numero da conta de destino: ");
                int numeroDestino = entrada.nextInt();
                Conta origem = buscarConta(contas, numeroOrigem);
                Conta destino = buscarConta(contas, numeroDestino);
                if (origem != null && destino != null) {
                    if (origem.transferir(destino, valor)) {
                        System.out.println("Transferencia efetuada com sucesso!");
                    } else {
                        System.out.println("Transferencia nao efetuada. Saldo insuficiente.");
                    }
                } else {
                    System.out.println("Conta nao encontrada.");
                }

            } else if (opcao == 9) {
                System.out.print("\nNumero da conta poupanca: ");
                int numero = entrada.nextInt();
                Conta conta = buscarConta(contas, numero);
                if (conta instanceof ContaPoupanca) {
                    ContaPoupanca poupanca = (ContaPoupanca) conta;
                    poupanca.rendimento();
                } else {
                    System.out.println("Conta nao encontrada ou nao e uma Conta Poupanca.");
                }

            } else if (opcao == 0) {
                System.out.println("Encerrando sistema...");
            } else {
                System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        entrada.close();
    }

    private static PessoaFisica lerPessoaFisica(Scanner entrada) {
        System.out.println("Dados do Cliente (Pessoa Fisica):");
        System.out.print("Nome: ");
        String nome = entrada.nextLine();
        System.out.print("Telefone: ");
        String telefone = entrada.nextLine();
        System.out.print("Endereco: ");
        String endereco = entrada.nextLine();
        System.out.print("CPF: ");
        String cpf = entrada.nextLine();
        return new PessoaFisica(nome, telefone, endereco, cpf);
    }

    private static PessoaJuridica lerPessoaJuridica(Scanner entrada) {
        System.out.println("Dados do Cliente (Pessoa Juridica):");
        System.out.print("Nome: ");
        String nome = entrada.nextLine();
        System.out.print("Telefone: ");
        String telefone = entrada.nextLine();
        System.out.print("Endereco: ");
        String endereco = entrada.nextLine();
        System.out.print("CNPJ: ");
        String cnpj = entrada.nextLine();
        return new PessoaJuridica(nome, telefone, endereco, cnpj);
    }

    private static Conta buscarConta(ArrayList<Conta> contas, int numeroConta) {
        for (int i = 0; i < contas.size(); i++) {
            if (contas.get(i).getNumeroConta() == numeroConta) {
                return contas.get(i);
            }
        }
        return null;
    }
}
