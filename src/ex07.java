import java.util.Scanner;
public class ex07 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        double v1, v2, v3, v4, v5, valorPago, troco, trocoInvalido, soma;

        System.out.println("Bem vindo a lojinha!!");

        System.out.print("Informe o valor do primeiro produto: ");
        v1 = teclado.nextDouble();

        System.out.print("Informe o valor do segundo produto: ");
        v2 = teclado.nextDouble();

        System.out.print("Informe o valor do terceiro produto: ");
        v3 = teclado.nextDouble();

        System.out.print("Informe o valor do quarto produto: ");
        v4 = teclado.nextDouble();

        System.out.print("Informe o valor do quinto produto: ");
        v5 = teclado.nextDouble();

        System.out.print("Informe o valor pago: ");
        valorPago = teclado.nextDouble();

        soma = v1 + v2 + v3 + v4 + v5;
        troco = valorPago - soma;

        if (valorPago < soma){
            trocoInvalido = soma - valorPago;
            System.out.print("Ainda falta pagar: " + trocoInvalido + " reais");
        }else{
            System.out.print("O troco será de: " + troco + " reais");
        }
        teclado.close();
    }
}
