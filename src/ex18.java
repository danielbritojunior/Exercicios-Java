import java.util.Scanner;
public class ex18 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double numero;

        System.out.print("Digite seu número positivo: ");
        numero = teclado.nextDouble();

        while (numero < 0){
            System.out.println("Seu número deve ser positivo!");
            System.out.print("Digite seu número: ");
            numero = teclado.nextDouble();
        }
        System.out.print("Obrigado!");

        teclado.close();
    }
}