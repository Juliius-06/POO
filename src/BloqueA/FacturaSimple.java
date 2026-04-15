package BloqueA;

public class FacturaSimple {
    int numero;
    String cliente;
    double valor;

    void aplicarDescuento() {
        valor = valor * 0.90; // Aplica descuento del 10%
    }
}
