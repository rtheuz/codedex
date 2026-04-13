public class Banco {
    private double saldo;

    public Banco() {
        saldo = 0;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo: R$ " + saldo);
    }
}