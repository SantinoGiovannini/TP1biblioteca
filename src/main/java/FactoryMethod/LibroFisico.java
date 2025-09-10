package FactoryMethod;

public class LibroFisico implements Libro {
    private String titulo;
    private String autor;

    // Constructor de LibrosFisicos
    public LibroFisico(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public String getTipo() {
        return "Libro Fisico";
    }
}
