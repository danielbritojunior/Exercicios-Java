import java.util.Scanner;
public class ex22 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int i, numero = 1;

        System.out.println("Bem vindo a calculadora automática!");

        while (numero < 21){
            System.out.print("Digite uma tecla para continuar: ");
            teclado.nextLine();
            for (i = 1; i < 11; i++){
                int resultado = numero * i;
                System.out.println(numero +" X " + i + " = " + resultado);
            }
            numero++;
        }
        System.out.print("Finalizado!");

        teclado.close();
    }
}