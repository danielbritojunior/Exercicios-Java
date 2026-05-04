package estudandocp;

import java.util.Scanner;

public class Programa {
    public static void  main(String[] args){
        Scanner teclado = new Scanner(System.in);

        Cliente[] cliente = new Cliente[20];

        int opcao, id = 0, idCliente, idClienteDestino;
        String agencia_cliente, conta_cliente, nome_cliente;
        double valorDeposito, valorSaque, valorTranferecnia;

        while (true){
            System.out.println("==== Banco Java ===");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Emitir saldo");
            System.out.println("5 - Realizar tranferência");
            System.out.println("6 - Emitir histórico");
            System.out.println("7 - Sair");

            System.out.println("Informe sua opção desejada: ");
            opcao = teclado.nextInt();

            if (opcao == 1){
                System.out.println("Informe a agência: ");
                agencia_cliente = teclado.next();

                System.out.println("Informe a conta: ");
                conta_cliente = teclado.next();

                System.out.println("Informe o nome do cliente: ");
                nome_cliente = teclado.next();

                Cliente c = new Cliente(agencia_cliente, conta_cliente, 0 ,nome_cliente, 50);
                cliente[id] = c;
                id++;

                System.out.println("Cliente cadastrado com sucesso!");
            }

            else if (opcao == 2){
                System.out.println("Lista de clientes");
                for (int i = 0; i < id; i++){
                    System.out.println("ID: " + i + " | Agência: " + cliente[i].getAgencia() + " | Conta: " + cliente[i].getConta() + " | Nome do CLiente: " + cliente[i].getNome() + " | Saldo: " + cliente[i].getSaldo());
                }
                System.out.println("Informe o id: ");
                idCliente = teclado.nextInt();

                System.out.println("Informe o valor a ser depositado: ");
                valorDeposito = teclado.nextDouble();

                cliente[idCliente].depositar(valorDeposito);

            }

            else if (opcao == 3){
                System.out.println("Lista de clientes");
                for (int i = 0; i < id; i++){
                    System.out.println("ID: " + i + " | Agência: " + cliente[i].getAgencia() + " | Conta: " + cliente[i].getConta() + " | Nome do CLiente: " + cliente[i].getNome() + " | Saldo: " + cliente[i].getSaldo());
                }
                System.out.println("Informe o ID: ");
                idCliente = teclado.nextInt();

                System.out.println("Informe o valor do saque: ");
                valorSaque = teclado.nextDouble();

                cliente[idCliente].sacar(valorSaque);
            }

            else if (opcao == 4) {
                System.out.println("Lista de clientes");
                for (int i = 0; i < id; i++) {
                    System.out.println("ID: " + i + " | Agência: " + cliente[i].getAgencia() + " | Conta: " + cliente[i].getConta() + " | Nome do CLiente: " + cliente[i].getNome() + " | Saldo: " + cliente[i].getSaldo());
                }
                System.out.println("Informe o ID: ");
                idCliente = teclado.nextInt();

                System.out.println("O saldo do cliente é de R$" + cliente[idCliente].emitirSaldo());
            }

            else if (opcao == 5){
                System.out.println("Lista de clientes");
                for (int i = 0; i < id; i++) {
                    System.out.println("ID: " + i + " | Agência: " + cliente[i].getAgencia() + " | Conta: " + cliente[i].getConta() + " | Nome do CLiente: " + cliente[i].getNome() + " | Saldo: " + cliente[i].getSaldo());
                }
                System.out.println("Informe o ID que vai tranferir: ");
                idCliente = teclado.nextInt();

                System.out.println("Informe o ID que vai receber: ");
                idClienteDestino = teclado.nextInt();

                System.out.println("Informe o valor da tranferência: ");
                valorTranferecnia = teclado.nextDouble();

                cliente[idCliente].tranferir(cliente[idClienteDestino], valorTranferecnia);
            }

            else if (opcao == 6){
                System.out.println("Lista de clientes");
                for (int i = 0; i < id; i++) {
                    System.out.println("ID: " + i + " | Agência: " + cliente[i].getAgencia() + " | Conta: " + cliente[i].getConta() + " | Nome do CLiente: " + cliente[i].getNome() + " | Saldo: " + cliente[i].getSaldo());
                }
                System.out.println("Informe o ID: ");
                idCliente = teclado.nextInt();

                System.out.println(cliente[idCliente].getHistorico());
                System.out.println("Saldo atual: R$" + cliente[idCliente].emitirSaldo());

            }

            else {
                System.out.println("Encerrando sistema...");
                break;
            }
        }
        teclado.close();
    }
}
