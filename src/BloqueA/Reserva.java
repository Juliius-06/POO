package BloqueA;

public class Reserva {
    String nombreCliente;
    String fecha;
    boolean activa;

    void confirmar() {
        activa = true;
        System.out.println("Reserva confirmada.");
    }

    void cancelar() {
        activa = false;
        System.out.println("Reserva cancelada.");
    }
}
