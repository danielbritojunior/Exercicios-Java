import java.util.Scanner;
public class ex17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double p1, qntFalta;

        System.out.print("Digite a nota da prova 1: ");
        p1 = teclado.nextDouble();

        qntFalta = (15 - p1) / 2;
        System.out.println("Faltam: " + qntFalta + " pontos para a aprovação!");

        teclado.close();
    }
}
