package ex45;

import java.util.ArrayList;

public class Programa {
    public static void main(String[] args){
        ArrayList<Cliente> listaClientes = new ArrayList<>();
        ArrayList<Produto> listaProduto = new ArrayList<>();

        String baseDados = "CJose dos Santos,42,Sao Paulo;CSandra Silva,36,Sao Jose do Rio Preto;CAugusto Soares,22,Sao Paulo;CVanderlei Azevedo,45,Santos;CVanessa Ferreira,27,Sao Paulo;PMouse,1,9.90;PTeclado,3,19.90;PMonitor,2,349.90;PHD SSD,2,199.90;PProcessador,1,350.00";

        String[] clientesFormatado = baseDados.split(";");
        for (String a : clientesFormatado){
            String[] informacao = a.split(",");
            if (a.startsWith("C")){
                Cliente c = new Cliente();
                c.setNome(informacao[0].substring(1));
                c.setIdade(Integer.parseInt(informacao[1]));
                c.setCidade(informacao[2]);

                listaClientes.add(c);
            }
        }

        for (Cliente clientes : listaClientes){
            System.out.println("Nome: " + clientes.getNome());
            System.out.println("Idade: " + clientes.getIdade());
            System.out.println("Cidade: " + clientes.getCidade());
        }

        for (String a : clientesFormatado){
            String[] informacao = a.split(",");
            if (a.startsWith("P")){
                Produto p = new Produto();
                p.setNome(informacao[0].substring(1));
                p.setQtdEstoque(Integer.parseInt(informacao[1]));
                p.setPreco(Double.parseDouble(informacao[2]));

                listaProduto.add(p);
            }
        }

        for (Produto produtos : listaProduto){
            System.out.println("Nome: " + produtos.getNome());
            System.out.println("Quantidade em estoque: " + produtos.getQtdEstoque());
            System.out.println("Preço: " + produtos.getPreco());
        }
    }
}
