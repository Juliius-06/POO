package BloqueA;

public class Cancion {
    String titulo;
    String artista;
    double duracion; // en minutos

    // Métodos
    void mostrarInfo() {
        System.out.println("Canción: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Duración: " + duracion + " min");
    }
}
