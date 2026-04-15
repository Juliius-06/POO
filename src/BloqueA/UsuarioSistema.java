package BloqueA;

public class UsuarioSistema {
    String nombreUsuario;
    String clave;
    boolean activo;

    void activar() {
        activo = true;
        System.out.println("El usuario ha sido activado.");
    }

    void desactivar() {
        activo = false;
        System.out.println("El usuario ha sido desactivado.");
    }
}
