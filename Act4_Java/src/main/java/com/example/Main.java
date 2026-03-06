public class Main {

    public static void main(String[] args) {

        // Crear libro usando el constructor vacío
        Libro l1 = new Libro();
        l1.mostrarDetalles(); // muestra valores por defecto

        // Crear libro usando constructor con titulo y autor
        Libro l2 = new Libro("Harry Potter", "J.K. Rowling");
        l2.mostrarDetalles(); // paginas se inicializa en 0

        // Crear libro usando constructor completo
        Libro l3 = new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1200);
        l3.mostrarDetalles();

        // Crear cuenta con titular y saldo inicial
        CuentaBancaria cuenta = new CuentaBancaria("Maria", 500);

        // Depositar dinero
        cuenta.depositar(200);

        // Mostrar saldo actual
        System.out.println("Saldo actual: " + cuenta.getSaldo());

        // Intentar retirar más dinero del disponible
        cuenta.retirar(1000);

        // Crear estudiante con nombre, edad y promedio
        Estudiante e = new Estudiante("Pedro", 21, 2.5);

        // Mostrar información del estudiante
        e.mostrarInfo();

    }
}
