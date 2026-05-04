import java.util.Scanner;
public class ex04 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        double n1, n2, n3, n4;
        System.out.println("Calculadora de média aritimética!!");

        System.out.print("Informe o valor do primeiro número: ");
        n1 = teclado.nextDouble();

        System.out.print("Informe o valor do segundo número: ");
        n2 = teclado.nextDouble();

        System.out.print("Informe o valor do terceiro número: ");
        n3 = teclado.nextDouble();

        System.out.print("Informe o valor do quarto número: ");
        n4 = teclado.nextDouble();

        double media = (n1 + n2 + n3 + n4) / 4;

        System.out.print("A média dos números digitados é: " + media);

        teclado.close();
    }
}
