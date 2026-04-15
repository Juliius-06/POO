package BloqueA;

public class InventarioItem {
     String nombre;
    int cantidad;
    double precioUnitario;

    double calcularValorTotal() {
        return cantidad * precioUnitario;
    }
}
