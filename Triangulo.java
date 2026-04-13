public class Triangulo {
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double l1, double l2, double l3) {
        this.lado1 = l1;
        this.lado2 = l2;
        this.lado3 = l3;
    }

    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}