import java.util.Scanner;
public class ex05 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Tranforme Celsius em Fahrenheit!!");
        System.out.print("Informe a temperatura em graus Celsius: ");
        double celsius = teclado.nextDouble();

        double fahrenheit = 1.8 * celsius + 32;
        System.out.print(celsius + " graus celsius equivale a: " + fahrenheit + " graus fahrenheit");

        teclado.close();
    }
}
