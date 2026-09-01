package ex51;

import java.util.Scanner;
import java.util.HashMap;
import java.io.IOException;

public class Programa {
    public static void main(String[] args) throws IOException {

        Scanner teclado = new Scanner(System.in);
        HashMap<Integer, Cliente> listaDeCliente = new HashMap<Integer, Cliente>();

        int opcao, id = 0;
        while (true) {
            System.out.println("=== Cadasstro de cleinte ===");
            System.out.println("1 - Incluir cliente");
            System.out.println("2 - Excluir cliente");
            System.out.println("3 - Atualizar cliente");
            System.out.println("4 - Exibir lista de clientes");
            System.out.println("5 - Sair");
            System.out.println("Informe sua opção: ");
            opcao = teclado.nextInt();

            if(opcao == 1) {
                Cliente c = new Cliente();
                id++;
                c.setId(id);
                System.out.println("Informe seu nome: ");
                c.setNome(teclado.next());
                System.out.println("Informe sua idade: ");
                c.setIdade(teclado.nextInt());
                System.out.println("Informe seu email: ");
                c.setEmail(teclado.next());
                System.out.println("Você tem conta bancária? (S/N): ");
                String temConta = teclado.next();
                if (temConta.contains("S")) {
                    ContaBancaria contaB = new ContaBancaria();
                    System.out.println("Informe o seu número de agência: ");
                    contaB.setAgencia(teclado.next());
                    System.out.println("Informe seu número de agência: ");
                    contaB.setNumero(teclado.next());
                    double saldo = 0;
                    contaB.setSaldo(saldo);

                    c.setConta(contaB);
                } else {
                    c.setConta(null);
                }
                listaDeCliente.put(id, c);
                System.out.printf("Cliente incluído com sucesso!");
                System.in.read();
            }

            if (opcao == 2){

                listaDeCliente.forEach((chave, valor) -> {
                    System.out.println("ID: " + chave + " --- " + valor.exibirNomeIdade());
                });
                System.out.println("Infomre o ID do cliente a ser excluido: ");
                id = teclado.nextInt();
                if (listaDeCliente.containsKey(id)){
                    listaDeCliente.remove(id);
                    System.out.println("Cliente excluido com sucesso");
                }
                else{
                    System.out.println("Cliente não encontrado");
                }
                System.in.read();
            }

            if (opcao == 3){
                listaDeCliente.forEach((chave, valor) ->{
                    System.out.println("ID: " + chave + "---" + valor.exibirNomeIdade() );
                });
                System.out.println("Informe o id do cliente para ser atualizado: ");
                id = teclado.nextInt();
                if (listaDeCliente.containsKey(id)){
                    Cliente cliAtt = listaDeCliente.get(id);
                    System.out.println("Informe o novo nome: ");
                    cliAtt.setNome(teclado.next());
                    System.out.println("Informe a nova idade: ");
                    cliAtt.setIdade(teclado.nextInt());
                    System.out.println("Informe o novo email: ");
                    cliAtt.setEmail(teclado.next());

                    System.out.printf("Cliente atualizado com sucesso!");
                    System.in.read();
                }
                else{
                    System.out.println("Cliente não encontrado");
                }
            }
            if (opcao == 4){
                System.out.println("=== Nossos clientes cadastrados ===");
                listaDeCliente.forEach((chave, valor) ->{
                    System.out.println("ID: " + chave + "---" + valor.exibirNomeIdade());
                    if (valor.getConta() != null){
                        System.out.println(valor.dadosConta());
                    }
                });
            }

            if(opcao == 5){
                System.out.println("Encerrando...");
                break;
            }
        }
    }
}
