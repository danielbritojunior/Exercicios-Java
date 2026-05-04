package ex39;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Estoque[] estoque = new Estoque[20];

        int opcao, id=0, quantidade_produto, id_produto, qnt_entrou, qnt_saiu;
        String nome_produto;
        double preco_produto;

        while(true) {
            System.out.println("=== Menu Estoque ===");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Entrada de Produto");
            System.out.println("3 - Saída de Produto");
            System.out.println("4 - Consulta de Estoque");
            System.out.println("5 - Sair");


            System.out.print("Digite a opção desejada: ");
            opcao = sc.nextInt();


            if (opcao == 1) {
                System.out.print("Digite o nome do produto: ");
                nome_produto = sc.next();

                System.out.print("Digite o preço do produto: ");
                preco_produto = sc.nextDouble();

                System.out.print("Digite a quantidade desse produto: ");
                quantidade_produto = sc.nextInt();

                Estoque e = new Estoque(nome_produto, preco_produto, quantidade_produto);

                estoque[id] = e;
                id++;

                System.out.println("Produto cadastrado com sucesso!");
            }

            if (opcao == 2){
                System.out.println("Lista de Produtos em Estoque!");
                for (int i = 0; i < id; i++) {
                    System.out.println("ID: " + i + " Produto: " + estoque[i].getProduto() + " | Preço: " + estoque[i].getPreco() + " | Quantidade: " + estoque[i].getQntd_atual());
                }

                System.out.println("Informe o id do produto que você quer registrar entrada: ");
                id_produto = sc.nextInt();

                System.out.println("Informe quanto entrou: ");
                qnt_entrou = sc.nextInt();

                estoque[id_produto].entrada(qnt_entrou);
            }

            if (opcao == 3){
                System.out.println("Lista de Produtos em Estoque!");
                for (int i = 0; i < id; i++) {
                    System.out.println("ID: " + i + " Produto: " + estoque[i].getProduto() + " | Preço: " + estoque[i].getPreco() + " | Quantidade: " + estoque[i].getQntd_atual());
                }

                System.out.println("Informe o id do produto que você quer registrar saída: ");
                id_produto = sc.nextInt();

                System.out.println("Informe quanto saiu: ");
                qnt_saiu = sc.nextInt();

                estoque[id_produto].saida(qnt_saiu);

            }

            if (opcao == 4) {
                System.out.println("Lista de Produtos em Estoque!");
                for (int i = 0; i < id; i++) {
                    System.out.println("ID: " + i + " Produto: " + estoque[i].getProduto() + " | Preço: " + estoque[i].getPreco() + " | Quantidade: " + estoque[i].getQntd_atual());
                }
            }
            if (opcao == 5) {
                System.out.println("Encerrando o sistema...");
                break;
            }
            else {
                break;
            }
        }
    }
}
