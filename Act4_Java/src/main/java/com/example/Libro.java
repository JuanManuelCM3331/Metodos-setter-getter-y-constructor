public class Libro {

    private String titulo;
    private String autor;
    private int paginas;

    public Libro() {
        // Inicializa los valores por defecto
        titulo = "Desconocido";
        autor = "Anónimo";
        paginas = 0;
    }

    public Libro(String titulo, String autor) {
        // Asigna los valores recibidos
        this.titulo = titulo;
        this.autor = autor;

        // Inicializa paginas en 0 como pide el ejercicio
        this.paginas = 0;
    }

    public Libro(String titulo, String autor, int paginas) {
        // Asigna todos los valores recibidos
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public void mostrarDetalles() {

        System.out.println("Libro: " + titulo +
                " | Autor: " + autor +
                " | Páginas: " + paginas);
    }

}