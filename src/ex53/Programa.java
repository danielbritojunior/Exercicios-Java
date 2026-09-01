package ex53;

import java.util.Scanner;
import java.util.ArrayList;

public class Programa {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();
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

            clientes.add(c);
            System.out.println("Deseja cadastrar mais clientes? (Sim/Nao)");
            String continuar = teclado.next().toLowerCase();
            if(continuar.equals("nao")){
                System.out.println("Encerrando...");
                break;
            }
        }
        clientes.forEach((valor) -> {
            System.out.print("Nome: " + valor.getNome() + "\nIdade: " + valor.getIdade() + "\nE-mail: " + valor.getEmail() + "\n");

        });

    }
}
