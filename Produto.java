public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public void mostrarPreco() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
    }
}