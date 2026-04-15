package BloqueK;

public class Pedido {
    int idPedido;
    String cliente;
    double montoTotal;

    Pedido(int id, String cliente, double monto) {
        this.idPedido = id;
        this.cliente = cliente;
        this.montoTotal = monto;
    }

    void aplicarDescuento(double porcentaje) {
        montoTotal -= (montoTotal * porcentaje / 100);
    }
}
