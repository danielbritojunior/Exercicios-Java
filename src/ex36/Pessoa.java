package ex36;

public class Pessoa {
    public int id;
    public String nome;
    public double saldo;


    // Construtor Padrão
    public Pessoa() {
    }


    // Construtor Não Padrão
    public Pessoa(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.saldo = 0;
    }

    // Método que Não retorna valor
    public void depositar(double valor) {
        this.saldo += valor;
    }

    // Método que retorna valor
    public String nomePessoa(){
        return this.id + " - " + this.nome;
    }
}