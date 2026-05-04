import java.util.Scanner;
public class ex19 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double numero1, numero2;

        System.out.println("O segundo número deve ser maior que o primeiro!");

        System.out.print("Digite seu primeiro número: ");
        numero1 = teclado.nextDouble();
        System.out.print("Digite seu segundo número: ");
        numero2 = teclado.nextDouble();

        while (numero2 <= numero1){
            System.out.println("Seu segundo número deve ser o maior!");
            System.out.print("Digite seu segundo número: ");
            numero2 = teclado.nextDouble();
        }
        System.out.print("Obrigado!");

        teclado.close();
    }
}