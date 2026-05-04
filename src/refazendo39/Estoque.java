package refazendo39;

public class Estoque {
    private String nome;
    private int codigo;
    private double preco;
    private int quantidadeEstoque;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public Estoque(){

    }

    public Estoque(int codigo, String nome, double preco){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = 0;
    }

    public void entrada(int quantoEntrou){
        if (quantoEntrou > 0){
            this.quantidadeEstoque += quantoEntrou;
            System.out.println("Entrada realizada com sucesso!");
        }
        else {
            System.out.println("Erro: Quantidade inválida!");
        }
    }

    public void saida(int quantoSaiu){
        if (this.quantidadeEstoque >= quantoSaiu && quantoSaiu > 0){
            quantidadeEstoque -= quantoSaiu;
            System.out.println("Saída realizada com sucesso");
        }
        else {
            System.out.println("Erro: Quantidade inválida!");
        }
    }

    public void relatorio(){
        System.out.println("Código: " + this.codigo + " | Nome: " + this.nome + " | Preço: " + this.preco + " | Quantidade em estoque: " + this.quantidadeEstoque);
    }
}
