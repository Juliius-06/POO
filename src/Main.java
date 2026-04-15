import BloqueA.*;
import BloqueK.Pedido;


public class Main {
    public static void main(String[] args) {

        Estudiante est1 = new Estudiante();

        est1.nombre = "Julian Robles";
        est1.codigo = "75024100";
        est1.semestre = 2;

        est1.mostrarInfo();

        Estudiante e1 = new Estudiante();

        Estudiante e2 = new Estudiante("Julian Robles");

        Estudiante e3 = new Estudiante("Maria Lopez", "75024100", 2);

        e1.mostrarInfo();
        e2.mostrarInfo();
        e3.mostrarInfo();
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

    // Creación de tres objetos de la misma clase
    Vehiculo v1 = new Vehiculo();
    v1.marca = "Toyota";
    v1.modelo = "Corolla";
    v1.velocidadActual = 0;

    Vehiculo v2 = new Vehiculo();
    v2.marca = "Mazda";
    v2.modelo = "CX-5";
    v2.velocidadActual = 80;

    Vehiculo v3 = new Vehiculo();
    v3.marca = "Tesla";
    v3.modelo = "Model 3";
    v3.velocidadActual = 120;

    // EXPLICACIÓN (Ejercicio 20):
    // Comparten: La estructura y el comportamiento (todos tienen marca, modelo y velocidad).
    // Se diferencian: En su ESTADO (los valores específicos de sus atributos) y su IDENTIDAD (v1, v2 y v3 ocupan espacios de memoria distintos)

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
    Producto p1 = Producto.crearProductoBasico("Teclado", 50.0);
    Producto p2 = Producto.crearProductoBasico("Mouse", 25.0);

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

    CuentaBancaria c1 = new CuentaBancaria("001", "Julian Robles", 500.0);
    CuentaBancaria c2 = new CuentaBancaria("002", "Maria Lopez", 1200.0);
    CuentaBancaria c3 = new CuentaBancaria("003", "Pedro Perez", 300.0);

c1.mostrarCuenta();
c2.mostrarCuenta();
c3.mostrarCuenta();

//Libro
Libro L1 = new Libro(); L1.titulo = "Rayuela"; L1.autor = "Julio Cortázar"; L1.paginas = 600;
    Libro L2 = new Libro(); L2.titulo = "Cien Años de Soledad"; L2.autor = "Gabo"; L2.paginas = 496;
    Libro L3 = new Libro(); L3.titulo = "Clean Code"; L3.autor = "Robert Martin"; L3.paginas = 464;
    Libro L4 = new Libro(); L4.titulo = "Don Quijote"; L4.autor = "Cervantes"; L4.paginas = 1032;

        L1.mostrarInfo();
        L2.mostrarInfo();
        L3.mostrarInfo();
        L4.mostrarInfo();
    Libro libroVacio = new Libro();
    libroVacio.titulo = "Rayuela";

    Libro libroConDatos = new Libro("Cien Años de Soledad", "Gabo", 496);

        libroVacio.mostrarInfo();
        libroConDatos.mostrarInfo();
    Libro original = new Libro("Rayuela", "Julio Cortázar", 600);

    // Creación de la copia usando el constructor copia
    Libro copia = new Libro(original);

original.mostrarInfo();
copia.mostrarInfo();
   // Curso
    Curso curso1 = new Curso();
    curso1.nombreCurso = "Programación OO";
    curso1.cupos = 30;

    Curso curso2 = new Curso();
    curso2.nombreCurso = "Bases de Datos";
    curso2.cupos = 25;
    //Pedido
    Pedido p1 = new Pedido(101, "Ana García", 50000);
    Pedido p2 = new Pedido(102, "Luis Pérez", 120000);
    Pedido p3 = new Pedido(103, "Marta Ruiz", 75000);

        p2.aplicarDescuento(10);

        //Objetos: p1, p2 y p3.
        //Atributos: Identificadores únicos (101, 102, 103), nombres de clientes y montos económicos.
        //Comportamiento: El objeto p2 modificó su estado interno al ejecutar aplicarDescuento, reduciendo su monto a 108,000, mientras los otros objetos permanecieron intactos.
}


