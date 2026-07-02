package model;
public class Produto {
    private String nome;
    private Double preco;
    private TipoProduto tipo;
    

    public Produto(String nome, Double preco, TipoProduto tipo) {
        this.nome = nome;
        this.preco = preco;
        this.tipo = tipo;
    }

    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Double getPreco() {
        return preco;
    }
    public void setPreco(Double preco) {
        this.preco = preco;
    }
    public TipoProduto getTipo() {
        return tipo;
    }
    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo;
    }

}
