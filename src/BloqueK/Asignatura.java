package BloqueK;

public class Asignatura {
    String nombre;
    String codigo;
    int creditos;

    Asignatura(String nombre, String codigo, int creditos) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
    }

    void mostrarDetalles() {
        System.out.println("Asignatura: " + nombre + " [" + codigo + "] - Créditos: " + creditos);
    }
    //72
    public static Asignatura crearElectiva(String nombre) {
        return new Asignatura(nombre, "ELEC-01", 2);
    }
    //71
    public Asignatura(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }
    //73
    public Asignatura(Asignatura otra) {
        this.nombre = otra.nombre;
        this.codigo = otra.codigo;
        this.creditos = otra.creditos;
    }
}
