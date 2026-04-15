package BloqueA;

public class Celular {
    String marca;
    int bateria;
    boolean prendido;

    void encender() {
        prendido = true;
    }

    void apagar() {
        prendido = false;
    }

    void cargarBateria() {
        bateria = 100;
        System.out.println("Batería cargada al 100%");
    }
}
