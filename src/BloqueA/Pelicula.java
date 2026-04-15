package BloqueA;

public class Pelicula {
    // Atributos
    String nombre;
    String genero;
    int minutos;

    // Métodos
    void mostrarFicha() {
        System.out.println("Película: " + nombre);
        System.out.println("Género: " + genero);
        System.out.println("Duración: " + minutos + " minutos");
    }
}
