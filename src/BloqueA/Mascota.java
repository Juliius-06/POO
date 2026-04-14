package BloqueA;

public class Mascota {
    String nombre;
    String especie;
    int edad;

    void mostrarDatos() {
        System.out.println("Mascota: " + nombre + " | Especie: " + especie + " | Edad: " + edad + " años");
    }
    void cumplirAnios() {
        this.edad++;
        System.out.println("¡Feliz cumpleaños " + nombre + "! Ahora tienes " + edad + " años.");
    }
}
