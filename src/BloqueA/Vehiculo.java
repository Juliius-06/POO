package BloqueA;

public class Vehiculo {
    String marca;
    String modelo;
    int velocidadActual;

    void mostrarEstado() {
        System.out.println("Vehículo: " + marca + " " + modelo + " | Velocidad: " + velocidadActual + " km/h");
    }
}
