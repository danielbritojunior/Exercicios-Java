package ex46;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        }
    }
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > this.saldo) {
            // Lança a exceção com uma mensagem amigável
            throw new SaldoInsuficienteException(
                    String.format("Saldo insuficiente! Tentativa de saque: R$ %.2f | Saldo disponível: R$ %.2f", valor, this.saldo)
            );
        }
        this.saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
    }
}
