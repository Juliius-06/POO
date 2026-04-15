package BloqueA;

public class Lampara {
    String marca;
    boolean encendida;

    // Métodos
    void encender() {
        encendida = true;
    }

    void apagar() {
        encendida = false;
    }

    void mostrarEstado() {
        String estado = encendida ? "encendida" : "apagada";
        System.out.println("La lámpara marca " + marca + " está " + estado);
    }
}
