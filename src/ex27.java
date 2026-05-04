import java.util.Scanner;
public class ex27 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n, i;
        double sequencia = 0, numerador = 0, denominador = 0;
        System.out.println("O valor deve ser entre 1 e 50!");
        System.out.print("Informe a quantidade de elementos que a sequência terá: ");
        n = teclado.nextInt();
        while (n < 1 || n > 50){
            System.out.println("O valor deve ser entre 1 e 50!");
            System.out.println("Informe a quantidade de elementos que a sequência terá: ");
            n = teclado.nextInt();
        }
        for (i = 1; i <= n; i++){
            numerador = i;
            denominador = (i + 1);
            System.out.printf("%.0f / %.0f\n", numerador, denominador);
            sequencia += (numerador / denominador);
        }
        System.out.printf("A soma dos valores é: %.2f", sequencia);

        teclado.close();
    }
}
