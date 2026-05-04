import java.util.Scanner;
public class ex28 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double numeros = 0, soma = 0, maior = 0, media;
        int contador = 0;
        while (contador < 10){
            System.out.print("Digite o " + (contador + 1) + "° número positivo: ");
            numeros = teclado.nextDouble();
            if (numeros <= 0){
                System.out.println("Erro, o número é negativo!");
            }
            else {
                soma += numeros;
                if (numeros > maior){
                    maior = numeros;
                }
                contador++;
            }
        }
        media = soma / contador;
        System.out.println("O maior valor foi o: " + maior);
        System.out.println("A soma dos valores: " + soma);
        System.out.println("A média dos valores: " + media);

        teclado.close();
    }
}