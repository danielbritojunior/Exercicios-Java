package estudandocp;

public class Cliente {
    private String agencia;
    private String conta;
    private double saldo;
    private String nome;
    private double limite;
    private String historico;

    public String getHistorico() {
        return historico;
    }

    public void setHistorico(String historico) {
        this.historico = historico;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Cliente(){
        this.saldo = 0;
        this.limite = 50;
        this.historico = "";
    }

    public Cliente(String agencia, String conta, double saldo, String nome, double limite){
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = 0;
        this.nome = nome;
        this.limite = 50;
        this.historico = "";
    }

    public void depositar(double qntDepositou){
        if (qntDepositou > 0){
            this.saldo += qntDepositou;
            this.historico += "Depósito de: R$" + qntDepositou + "\n";
        }
        else {
            System.out.println("Erro: O valor de depósito deve ser positivo!");
        }
    }

    public void sacar(double qntSacou){
        if (this.saldo + this.limite > qntSacou){
            this.saldo -= qntSacou;
            System.out.println("Saque de R$" + qntSacou + " realizado com sucesso!");
            this.historico += "Saque de: R$" + qntSacou + "\n";

        }
        else {
            System.out.println("Erro: Saldo indisponível");
        }
    }
    public double emitirSaldo(){
        return this.saldo;
    }

    public void tranferir(Cliente clienteDestino,double qntTranfere){
        if (this.saldo + this.limite > qntTranfere){
            this.sacar(qntTranfere);
            clienteDestino.depositar(qntTranfere);
            System.out.println("Tranferência de R$" + qntTranfere + " realizada!");
        }
        else{
            System.out.println("Erro: Saldo indisponível");
        }
    }
}
