package ex39;

public class Estoque {
    private String produto;
    private double preco;
    private int qntd_atual;

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQntd_atual() {
        return qntd_atual;
    }

    public void setQntd_atual(int qntd_atual) {
        this.qntd_atual = qntd_atual;
    }

    public Estoque(){

    }

    public Estoque(String produto, double preco, int qntd_atual){
        this.produto = produto;
        this.preco = preco;
        this.qntd_atual = 0;
    }

    public void entrada(int quantoEntrou){
        if (quantoEntrou > 0) {
            this.qntd_atual += quantoEntrou;
            System.out.println("Entrada realizada com sucesso!");
        }
        else {
            System.out.println("Erro: A quantidade deve ser positiva.");
        }
    }

    public void saida(int quantoSaiu) {
        if (quantoSaiu > 0 && quantoSaiu <= this.qntd_atual) {
            this.qntd_atual -= quantoSaiu;
            System.out.println("Saída realizada com sucesso!");
        } else {
            System.out.println("Erro: Saída de estoque inválida!");
        }
    }
}
