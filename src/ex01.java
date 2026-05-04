import java.util.Scanner;
public class ex01 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a base do retângulo: ");
        int base = teclado.nextInt();

        System.out.print("Digite a altura do retângulo: ");
        int altura = teclado.nextInt();

        int area = base*altura;
        System.out.println("A área do retângulo é: " + area);

        teclado.close();
    }
}