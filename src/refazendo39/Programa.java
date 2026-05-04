package refazendo39;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args){

        int id = 0, opcao, id_produto, qntEntrou, qntSaiu, verdTudo;
        String nomeProduto;
        double precoProduto;

        Scanner teclado = new Scanner(System.in);

        Estoque[] estoque = new Estoque[20];

        while (true){

            System.out.println("===== Bem vindo ao Mercadinho! =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Entrada de produto");
            System.out.println("3 - Saída de produto");
            System.out.println("4 - Consultar relatório");
            System.out.println("5 - Sair");

            System.out.println("Digite a opção desejada: ");
            opcao = teclado.nextInt();

            if (opcao == 1){

                teclado.nextLine();

                System.out.println("Informe o nome do produto: ");
                nomeProduto = teclado.nextLine();

                System.out.println("Informe o preço do produto: ");
                precoProduto = teclado.nextDouble();

                if (precoProduto > 0){
                    System.out.println("Produto cadastrado!");

                    Estoque e = new Estoque(id, nomeProduto, precoProduto);
                    estoque[id] = e;
                    id++;
                }
                else {
                    System.out.println("Preço inválido!");
                }
            }

            else if (opcao == 2){
                System.out.println("Lista de Produtos");
                for (int i = 0; i < id; i++){
                    estoque[i].relatorio();
                }
                System.out.println("Informe o código do produto que você quer realizar entrada: ");
                id_produto = teclado.nextInt();

                System.out.println("Informe quanto entrou: ");
                qntEntrou = teclado.nextInt();

                estoque[id_produto].entrada(qntEntrou);
            }

            else if (opcao == 3){
                System.out.println("Lista de Produtos");
                for (int i = 0; i < id; i++){
                    estoque[i].relatorio();
                }
                System.out.println("Informe o código do produto que você quer realizar saída: ");
                id_produto = teclado.nextInt();

                System.out.println("Informe quanto saiu: ");
                qntSaiu = teclado.nextInt();

                estoque[id_produto].saida(qntSaiu);
            }

            else if (opcao == 4){
                System.out.println("Lista de produtos");

                for (int i = 0; i < id; i++){
                    estoque[i].relatorio();
                }
                System.out.println("Você quer ver algum produto em específico? (1 - sim / 2 - não)");
                verdTudo = teclado.nextInt();

                if (verdTudo == 1){
                    System.out.println("Informe o código do produto que você quer analisar: ");
                    id_produto = teclado.nextInt();

                    estoque[id_produto].relatorio();
                }
            }

            else{
                System.out.print("Encerrando o sistema...");

                break;
            }
        }
        teclado.close();
    }
}
