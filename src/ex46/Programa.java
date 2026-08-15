package ex46;

public class Programa {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Maria Silva", 500.0);

        System.out.println("--- Dados da Conta ---");
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo inicial: R$ " + conta.getSaldo());
        System.out.println("----------------------\n");

        try {
            System.out.println("Tentando sacar R$ 200.00...");
            conta.sacar(200.0);
            System.out.println("Saldo restante: R$ " + conta.getSaldo());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro tratado: " + e.getMessage());
        }

        System.out.println("\n----------------------\n");

        try {
            System.out.println("Tentando sacar R$ 400.00...");
            conta.sacar(400.0); // O saldo atual é 300.0, então vai falhar!
            System.out.println("Esta linha não será executada se houver erro.");
        } catch (SaldoInsuficienteException e) {
            System.out.println("[ALERTA] " + e.getMessage());
        }

        System.out.println("\n----------------------");
        System.out.println("O programa continua rodando normalmente sem quebrar!");
    }
}
