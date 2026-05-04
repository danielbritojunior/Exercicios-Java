import java.util.Scanner;
public class ex06 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        double valorDolar, dolar;
        System.out.println("Tranforme dólar em real!!");

        System.out.print("Informe o valor do dólar: ");
        valorDolar = teclado.nextDouble();

        System.out.print("Informe a quantidade de dólar que você quer converter: ");
        dolar = teclado.nextDouble();

        double real = valorDolar * dolar;
        System.out.print(dolar + " dólares valem: " + real + " reais");

        teclado.close();
    }
}
