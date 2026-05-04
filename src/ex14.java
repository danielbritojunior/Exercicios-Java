
import java.util.Scanner;
public class ex14 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double peso, altura, imc;
        String sexo;

        System.out.print("Digite o seu peso em kg: ");
        peso = teclado.nextDouble();

        System.out.print("Digite a sua altura em m: ");
        altura = teclado.nextDouble();

        System.out.print("Digite seu sexo (masculino ou feminino): ");
        sexo = teclado.next();

        imc = peso / (Math.pow(altura, 2));

        if (sexo.equals("masculino")){
            System.out.printf("Seu imc é: %.1f\n", imc);
            if (imc < 20){
                System.out.print("Abaixo do peso!");
            }
            else if (imc < 25){
                System.out.print("Peso ideal!");
            }
            else {
                System.out.print("Acima do peso!");
            }
        }

        else if (sexo.equals("feminino")){
            System.out.printf("Seu imc é: %.1f\n", imc);
            if (imc < 19){
                System.out.print("Abaixo do peso!");
            }
            else if (imc < 24){
                System.out.print("Peso ideal!");
            }
            else {
                System.out.print("Acima do peso!");
            }
        }
        else {
            System.out.print("Sexo inválido!");
        }
        teclado.close();
    }
}
