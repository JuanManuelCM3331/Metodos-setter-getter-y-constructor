public class Estudiante {

    // ===== ATRIBUTOS PRIVADOS =====
    private String nombre;
    private int edad;
    private double promedio;

    // ===== CONSTRUCTOR VACÍO =====
    public Estudiante() {

        // valores por defecto
        nombre = "Sin nombre";
        edad = 0;
        promedio = 0.0;
    }

    // ===== CONSTRUCTOR COMPLETO =====
    public Estudiante(String nombre, int edad, double promedio) {

        // asignar valores recibidos
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    // ===== GETTERS =====

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPromedio() {
        return promedio;
    }

    // ===== SETTERS =====

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {

        // Validación: la edad debe ser mayor que 0
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Error: la edad debe ser mayor que 0");
        }
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    // ===== MÉTODO PARA SABER SI APROBÓ =====
    public boolean haAprobado() {

        // retorna true si el promedio es mayor o igual a 3.0
        if (promedio >= 3.0) {
            return true;
        } else {
            return false;
        }
    }

    // ===== MÉTODO PARA MOSTRAR INFORMACIÓN =====
    public void mostrarInfo() {

        // mostrar datos básicos
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + promedio);

        // usar el método haAprobado()
        if (haAprobado()) {
            System.out.println("Estado: APROBADO");
        } else {
            System.out.println("Estado: REPROBADO");
        }
    }
}