package BloqueA;

public class Estudiante {
    public String nombre;
    int codigo;
    int semestre;

    void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " | Código: " + codigo + " | Semestre: " + semestre);
    }
    void cambiarSemestre(int nuevoSemestre) {
        if (nuevoSemestre >= 1 && nuevoSemestre <= 10) { // Validación lógica
            this.semestre = nuevoSemestre;
            System.out.println(nombre + " ahora está en el semestre: " + semestre);
        }
    }
    public Estudiante() {
    }

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public Estudiante(String nombre, String codigo, int semestre) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.semestre = semestre;
    }
}
