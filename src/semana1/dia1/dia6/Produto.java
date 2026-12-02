package semana1.dia1.dia6;

public class Produto {

    private String nome;
    private int estoque;

    public Produto(String nome, int estoque) {
        this.nome = nome;
        this.estoque = estoque;
    }

    void repor (int quantidade) {
        estoque+= quantidade;
    }
    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }
}
