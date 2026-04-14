import BloqueA.*;


public class Main {
    public static void main(String[] args) {

        Estudiante est1 = new Estudiante();

        est1.nombre = "Julian Robles";
       est1.codigo = "75024100";
        est1.semestre = 2;

        est1.mostrarInfo();
    }
    //VEHICULO
    Vehiculo auto1 = new Vehiculo();
    auto1.marca = "Mazda";
    auto1.modelo = "3";
    auto1.velocidadActual = 0;

    Vehiculo auto2 = new Vehiculo();
    auto2.marca = "Toyota";
    auto2.modelo = "Corolla";
    auto2.velocidadActual = 80;

auto1.mostrarEstado();
auto2.mostrarEstado();

//PRODUCTO
    //Proucto #1
Producto prod1 = new Producto();
    prod1.nombre = "Laptop Gamer";
    prod1.precio = 1200.50;
    prod1.stock = 5;

    //Producto #2
    Producto prod2 = new Producto();
    prod2.nombre = "Mouse Óptico";
    prod2.precio = 25.00;
    prod2.stock = 50;

    //Producto #3
    Producto prod3 = new Producto();
    prod3.nombre = "Teclado Mecánico";
    prod3.precio = 80.00;
    prod3.stock = 15;

    //MostrarProd
        prod1.mostrarProducto();
        prod2.mostrarProducto();
        prod3.mostrarProducto();

 //Mascota
 Mascota miPerro = new Mascota();
    miPerro.nombre = "Lucas";
    miPerro.edad = 2; // Estado inicial
miPerro.mostrarMascota();

    miPerro.edad = 3; // Primer cambio de estado
miPerro.mostrarMascota();

    miPerro.edad = 5; // Segundo cambio de estado
miPerro.mostrarMascota();

//CuentaBancaria
CuentaBancaria cuentaA = new CuentaBancaria();
    cuentaA.numero = "001-234";
    cuentaA.titular = "Julian Robles";
    cuentaA.saldo = 500.0;

    CuentaBancaria cuentaB = new CuentaBancaria();
    cuentaB.numero = "002-567";
    cuentaB.titular = "Maria Lopez";
    cuentaB.saldo = 1200.0;

cuentaA.mostrarCuenta();
cuentaB.mostrarCuenta();

}

