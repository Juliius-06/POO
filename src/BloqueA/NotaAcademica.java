package BloqueA;

public class NotaAcademica {
    String asignatura;
    double nota1;
    double nota2;
    double nota3;

    double calcularDefinitiva() {
        return (nota1 + nota2 + nota3) / 3;
    }
}
