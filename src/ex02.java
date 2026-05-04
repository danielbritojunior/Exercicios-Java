import java.util.Scanner;
public class ex02 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o lado do quadrado: ");
        int lado = teclado.nextInt();

        int area = lado*lado;
        System.out.println("A área do quadrado é: " + area);

        teclado.close();
    }
}
