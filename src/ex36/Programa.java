package ex36;


public class Programa {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.id = 1;
        p1.nome = "Joao";
        p1.saldo = 0;


        Pessoa p2 = new Pessoa(2, "Victor");


        p1.depositar(30);
        p2.depositar(50);
        p1.depositar(5);


        System.out.println(p1.nomePessoa());
        System.out.println(p2.nomePessoa());
    }
}
