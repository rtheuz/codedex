public class Carro {
    private String marca;
    private int velocidade;

    public Carro(String marca) {
        this.marca = marca;
        this.velocidade = 0;
    }

    public void acelerar() {
        velocidade += 10;
        System.out.println("Velocidade atual: " + velocidade + " km/h");
    }
}