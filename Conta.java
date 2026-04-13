public class Conta {
    private double saldo;

    public Conta() {
        this.saldo = 0;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void mostrarSaldo() {
        System.out.println("Saldo: R$ " + saldo);
    }
}