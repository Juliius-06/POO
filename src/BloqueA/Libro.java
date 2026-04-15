package BloqueA;

public class Libro { String titulo;
    String autor;
    int paginas;

    void mostrarInfo() {
        System.out.println("Libro: " + titulo + " | Autor: " + autor + " | Pág: " + paginas);
    }
    Libro() {
    }
    Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }
    public Libro(Libro otro) {
        this.titulo = otro.titulo;
        this.autor = otro.autor;
        this.paginas = otro.paginas;
    }
}
