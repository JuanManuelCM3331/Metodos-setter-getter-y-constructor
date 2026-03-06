public class CuentaBancaria {

    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {

        this.titular = titular;

        if (saldoInicial < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoInicial;
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
    public double getSaldo() {
        return saldo;
    }

    public void depositar(double cantidad) {

        // Validar que la cantidad sea mayor que 0
        if (cantidad > 0) {
            saldo = saldo + cantidad; // suma al saldo
        } else {
            System.out.println("Error: la cantidad a depositar debe ser mayor que 0.");
        }
    }

    public void retirar(double cantidad) {

        // Validar que la cantidad sea mayor que 0
        if (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que 0.");
        }
        // Validar que haya saldo suficiente
        else if (cantidad > saldo) {
            System.out.println("Error: fondos insuficientes.");
        }
        // Si pasa las validaciones, retirar dinero
        else {
            saldo = saldo - cantidad;
        }
    }

}