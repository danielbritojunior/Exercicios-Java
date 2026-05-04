import java.util.Scanner;
public class ex03 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a base do triângulo: ");
        int base = teclado.nextInt();

        System.out.print("Digite a altura do triângulo: ");
        int altura = teclado.nextInt();

        double area = (base*altura)/2d;
        System.out.println("A área do triângulo é: " + area);

        teclado.close();
    }
}