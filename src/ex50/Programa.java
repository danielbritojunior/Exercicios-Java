package ex50;

import java.util.Scanner;
import java.util.HashMap;

public class Programa {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        HashMap<Integer, Cliente> clientes = new HashMap<>();
        int id = 0;
        System.out.println("=== Cadastro de clientes ====");

        while (true) {
            Cliente c = new Cliente();
            id++;
            c.setId(id);

            System.out.println("Informe o seu nome: ");
            String nome = teclado.next();
            c.setNome(nome);

            System.out.println("Informe a sua idade: ");
            int idade = teclado.nextInt();
            c.setIdade(idade);

            System.out.println("Informe seu email: ");
            String email = teclado.next();
            c.setEmail(email);

            clientes.put(id, c);
            System.out.println("Deseja cadastrar mais clientes? (Sim/Nao)");
            String continuar = teclado.next().toLowerCase();
            if(continuar.equals("nao")){
                System.out.println("Encerrando...");
                break;
            }
        }
        clientes.forEach((chave, valor) -> {
            System.out.print("Cliente " + chave + "\nNome: " + valor.getNome() + "\nIdade: " + valor.getIdade() + "\nE-mail: " + valor.getEmail() + "\n");

        });

    }
}
