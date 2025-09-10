package FactoryMethod;

public class LibroDigital implements Libro {
    private String titulo;
    private String autor;

    public LibroDigital(String titulo, String autor) {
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
        return " Libro Digital";
    }
}
