package BloqueA;

public class Avion {
    String aerolinea;
    String destino;
    int pasajeros;


    void abordar(int cantidad) {
        pasajeros += cantidad;
        System.out.println("Han abordado " + cantidad + " pasajeros. Total actual: " + pasajeros);
    }
}
