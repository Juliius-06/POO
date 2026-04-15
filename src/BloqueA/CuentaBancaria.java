package BloqueA;

public class CuentaBancaria {
    String numero;
    String titular;
    double saldo;

    void mostrarCuenta() {
        System.out.println("Cuenta: " + numero + " | Titular: " + titular + " | Saldo: $" + saldo);
    }
    // Ejercicio 13
    void consignar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Consignación exitosa de $" + valor);
        }
    }

    // Ejercicio 14:
    void retirar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Retiro exitoso de $" + valor);
        } else {
            System.out.println("Error: Saldo insuficiente o valor no válido.");
        }
    }
    CuentaBancaria(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }
}
