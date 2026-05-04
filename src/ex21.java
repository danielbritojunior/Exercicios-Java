import java.util.Scanner;
public class ex21 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int i;

        System.out.println("Informe o valor positivo para ser calculado: ");
        double numero = teclado.nextDouble();

        while (numero <= 0){
            System.out.println("O valor deve ser maior do que zero: ");
            System.out.println("Informe o valor para ser calculado: ");
            numero = teclado.nextDouble();
        }
        System.out.println("Informe o primeiro intervalo para ser calculado: ");
        int intervaloA = teclado.nextInt();
        System.out.println("Informe o segundo intervalo para ser calculado: ");
        int intervaloB = teclado.nextInt();

        while (intervaloB < intervaloA){
            System.out.println("Erro! O segundo intervalo deve ser maior que o primeiro!");
            System.out.println("Informe o segundo intervalo para ser calculado: ");
            intervaloB = teclado.nextInt();
        }
        for (i = intervaloB; intervaloB > intervaloA; i--){
            double resultado = numero * i;
            System.out.println(numero +" X " + i + " = " + resultado);
            intervaloA++;

        }
        teclado.close();
    }
}
