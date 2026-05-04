import java.util.Scanner;
public class ex20 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double numero;
        int j = 0, i = 0;

        System.out.println("Calculadora em java!");

        System.out.print("Digite seu número positivo: ");
        numero = teclado.nextDouble();


        while (numero <= 0){
            System.out.println("Seu número deve ser positivo e diferente de zero!");
            System.out.print("Digite seu número: ");
            numero = teclado.nextDouble();
        }

        System.out.println("\nExemplo usando For!\n");

        for (i = 0; i < 11; i++){
            double resultado = numero * i;
            System.out.println(numero +" X " + i + " = " + resultado);
        }

        System.out.println("\nExemplo usando While!\n");

        while (j < 11){
            double resultado = numero * j;
            System.out.println(numero +" X " + j + " = " + resultado);
            j++;
        }
        teclado.close();
    }
}