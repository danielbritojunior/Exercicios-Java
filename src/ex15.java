import java.util.Scanner;
public class ex15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double aceleracao, v0, tempo, velocidade;

        System.out.print("Digite a aceleração (em m/s2):");
        aceleracao = teclado.nextDouble();

        System.out.print("Digite a velocidade inicial (em m/s): ");
        v0 = teclado.nextDouble();

        System.out.print("Digite o tempo de percurso (em segundos): ");
        tempo = teclado.nextDouble();

        velocidade = (v0 + aceleracao * tempo) * 3.6;

        if (velocidade <= 40){
            System.out.print("Veículo muito lento!");
        }
        else if (velocidade <= 60){
            System.out.print("Velocidade permitida!");
        }
        else if (velocidade <= 80) {
            System.out.print("Velocidade de cruzeiro!");
        }
        else if (velocidade <= 120) {
            System.out.print("Veículo rápido!");
        }
        else {
            System.out.print("Veículo muito rápido!");
        }

        teclado.close();
    }
}

