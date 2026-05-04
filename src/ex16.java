import java.util.Scanner;
public class ex16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double p1, p2, media;

        System.out.print("Digite a nota da prova 1: ");
        p1 = teclado.nextDouble();

        System.out.print("Digite a nota da prova 2: ");
        p2 = teclado.nextDouble();

        media =  (p1 + p2 * 2) / 3;

        if (media >= 5){
            System.out.print("Aprovado!");
        }
        else {
            System.out.println("Reprovado!");
        }

        teclado.close();
    }
}

