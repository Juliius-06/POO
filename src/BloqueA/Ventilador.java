package BloqueA;

public class Ventilador {
    String marca;
    int velocidad;
    boolean encendido;


    void encender() {
        encendido = true;
        velocidad = 1; // Inicia en velocidad mínima
    }

    void apagar() {
        encendido = false;
        velocidad = 0;
    }

    void subirVelocidad() {
        if (encendido) {
            velocidad++;
            System.out.println("Velocidad aumentada a: " + velocidad);
        }
    }
}
