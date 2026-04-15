package BloqueK;

public class Cafetera {
    String marca;
    double capacidadAgua;
    boolean encendida;

    void encender() {
        encendida = true;
        System.out.println("La cafetera " + marca + " está lista.");
    }

    void prepararCafe() {
        if (encendida) {
            System.out.println("Preparando una taza de café...");
        } else {
            System.out.println("Error: La cafetera está apagada.");
        }
    }
}
