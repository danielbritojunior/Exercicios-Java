package ex52;

import java.util.Scanner;
import java.util.HashMap;

public class Programa {
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        HashMap<Integer, Produto> listaDeProdutos = new HashMap<Integer, Produto>();

        int id_produto = 0, id_categoria = 0;

        while (true){
            System.out.println("=== Cadasstro de Produtos ===");
            System.out.println("1 - Incluir produto");
            System.out.println("2 - Excluir produto");
            System.out.println("3 - Atualizar produto");
            System.out.println("4 - Exibir lista de produtos");
            System.out.println("5 - Sair");
            System.out.println("Informe sua opção: ");
            int opcao = teclado.nextInt();

            if(opcao == 1){
                Produto p = new Produto();
                id_produto++;
                p.setId(id_produto);
                System.out.println("Informe o nome do produto: ");
                p.setNome(teclado.next());

                System.out.println("Informe a quantidade que você quer cadastrar: ");
                p.setQuantidade(teclado.nextInt());

                System.out.println("Informe o preço do produto: ");
                p.setPreco(teclado.nextDouble());

                System.out.println("Informe se este produto tem categoria (S/N): ");
                String possui = teclado.next();
                if (possui.equals("S")){
                    Categoria c = new Categoria();
                    id_categoria++;
                    c.setId(id_categoria);
                    System.out.println("Informe o nome da categoria: ");
                    c.setNome(teclado.next());
                    p.setCategoria(c);
                }
                else{
                    p.setCategoria(null);
                }
                listaDeProdutos.put(id_produto, p);
                System.out.println("Produto cadastrado!");
            }

            if (opcao == 2){
                listaDeProdutos.forEach((chave, valor) -> {
                    System.out.println("ID: " + chave + " --- " + valor.exibirNomePreco());
                });
                System.out.println("Informe o ID do produto a ser excluido: ");
                id_produto = teclado.nextInt();
                if (listaDeProdutos.containsKey(id_produto)){
                    listaDeProdutos.remove(id_produto);
                }
                else{
                    System.out.println("Produto não encontrado");

                }
            }

            if (opcao == 3){
                listaDeProdutos.forEach((chave, valor) -> {
                    System.out.println("ID: " + chave + " --- " + valor.exibirNomePreco());
                });
                System.out.println("Informe o ID do produto a ser atualizado: ");
                id_produto = teclado.nextInt();
                if (listaDeProdutos.containsKey(id_produto)){
                    Produto p_att = listaDeProdutos.get(id_produto);
                    System.out.println("Informe o novo nome do produto: ");
                    p_att.setNome(teclado.next());

                    System.out.println("Informe a nova quantidade: ");
                    p_att.setQuantidade(teclado.nextInt());

                    System.out.println("Informe o novo preço do produto: ");
                    p_att.setPreco(teclado.nextDouble());

                    System.out.println("Produto atualizado com sucesso!");
                }
                else{
                    System.out.println("Produto não encontrado!");
                }
            }


            if (opcao == 4){
                listaDeProdutos.forEach((chave, valor) -> {
                    System.out.println("ID: " + chave + " --- " + valor.exibirNomePreco());
                    if (valor.getCategoria() != null){
                        System.out.println(valor.exibirProdutoCategoria());
                    }
                });
            }

            if (opcao == 5){
                System.out.println("Encerrando...");
                break;
            }
        }
    }
}
