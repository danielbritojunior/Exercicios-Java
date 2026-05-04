public class ex23 {
    public static void main(String[] args) {

        int i = 0, numero = 1;

        System.out.println("Calculadora dos números de 1 a 100!");

        for (i = 2; i < 101; i++){
            int resultado = numero + i;
            System.out.println(numero +" + " + i + " = " + resultado);
            numero = resultado;
        }
        System.out.println("O resultado da soma é: " + numero);
    }
}
