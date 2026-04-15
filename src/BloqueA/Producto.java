package BloqueA;

public class Producto {
    String nombre;
    double precio;
    int stock;

    void mostrarProducto() {
        System.out.println("Producto: " + nombre + " | Precio: $" + precio + " | Stock: " + stock);
    }
    // Ejercicio 15
    void vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            System.out.println("Venta realizada: " + cantidad + " unidades de " + nombre);
        } else {
            System.out.println("No hay suficiente stock para vender " + cantidad + " unidades.");
        }
    }
    void reabastecer(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
            System.out.println("Stock actualizado. Nuevo stock de " + nombre + ": " + stock);
        }
    }
    Producto() {}

    Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    public static Producto crearProductoBasico(String nombre, double precio) {
        // Crea un producto con un stock inicial predeterminado de 0
        return new Producto(nombre, precio, 0);
    }
}
