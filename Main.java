public class Main {
    public static void main(String[] args) {

        Pessoa p = new Pessoa("João", 25);
        p.mostrarDados();

        Carro c = new Carro("Toyota");
        c.acelerar();

        Produto prod = new Produto("Notebook", 3500);
        prod.mostrarPreco();

        Conta conta = new Conta();
        conta.depositar(1000);
        conta.mostrarSaldo();

        Triangulo t = new Triangulo(3, 4, 5);
        System.out.println("Perímetro: " + t.calcularPerimetro());

        Calculadora calc = new Calculadora();
        System.out.println(calc.somar(5, 3));

        Banco banco = new Banco();
        banco.depositar(500);
        banco.sacar(200);
        banco.mostrarSaldo();

        Temperatura temp = new Temperatura(25);
        System.out.println("Fahrenheit: " + temp.converter());

        ProdutoAumento pa = new ProdutoAumento("Celular", 2000);
        pa.aumentarPreco(10);
        pa.mostrarDados();
    }
}