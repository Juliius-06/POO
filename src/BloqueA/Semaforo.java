package BloqueA;

public class Semaforo {
    String colorActual;

    void cambiarColor(String nuevoColor) {
        if (nuevoColor.equals("rojo") || nuevoColor.equals("amarillo") || nuevoColor.equals("verde")) {
            colorActual = nuevoColor;
        }
    }
}
