package BloqueA;

public class Vehiculo {
    String marca;
    String modelo;
    int velocidadActual;

    void mostrarEstado() {
        System.out.println("Vehículo: " + marca + " " + modelo + " | Velocidad: " + velocidadActual + " km/h");
    }
    // Ejercicio 11
    void acelerar() {
        this.velocidadActual += 10;
        System.out.println("Acelerando... Nueva velocidad: " + velocidadActual);
    }

    // Ejercicio 12
    void frenar() {
        if (this.velocidadActual >= 10) {
            this.velocidadActual -= 10;
        } else {
            this.velocidadActual = 0;
        }
        System.out.println("Frenando... Nueva velocidad: " + velocidadActual);
    }
}
