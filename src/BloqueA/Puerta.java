package BloqueA;

public class Puerta {
    String material;
    boolean abierta;

    public Puerta(String material) {
        this.material = material;
        this.abierta = false;
    }

    public void abrir() {
        if (!abierta) {
            abierta = true;
            System.out.println("Puerta de " + material + " abierta con éxito.");
        } else {
            System.out.println("La puerta ya se encuentra abierta.");
        }
    }

    public void cerrar() {
        if (abierta) {
            abierta = false;
            System.out.println("Puerta de " + material + " cerrada con éxito.");
        } else {
            System.out.println("La puerta ya se encuentra cerrada.");
        }
    }
}
