public class ProdutoAumento {
    private String nome;
    private double preco;

    public ProdutoAumento(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public void aumentarPreco(double percentual) {
        preco += preco * (percentual / 100);
    }

    public void mostrarDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
    }
}