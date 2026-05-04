import java.util.Scanner;
public class ex26 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n, i, valor = 0, sequencia = 0;
        System.out.println("O valor deve ser positivo e menor que cem!");
        System.out.print("Informe a quantidade de elementos que a sequência terá: ");
        n = teclado.nextInt();
        while (n <= 0 || n > 100){
            System.out.println("O valor deve ser positivo e menor que cem!");
            System.out.println("Informe a quantidade de elementos que a sequência terá: ");
            n = teclado.nextInt();
        }
        for (i = 1; i <= n; i++){
            valor = (i * i) + 1;
            sequencia += valor;
            System.out.println(valor);
        }
        System.out.println("A soma dos valores é: " + sequencia);

        teclado.close();


    }
}
