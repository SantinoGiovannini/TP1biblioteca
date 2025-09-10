package FactoryMethod;

public class LogisticaLibro {
    public static Libro crearLibro(String tipo, String titulo, String autor) {
            if(tipo.equalsIgnoreCase("Fisico")){
                return new LibroFisico(titulo,autor);
            } else if (tipo.equalsIgnoreCase("Digital")){
                return new LibroDigital(titulo,autor);
            }else {
                throw new IllegalArgumentException("Tipo de libro invalido:");
            }


    }
}

// En esta clase lo que hacemos es gestinar la creacion de objetos libros
// ya sean digitales o fisicos, declaramos el metodo crearLibro static
// para usarlo sin necesidad de instanciar la clase

// Tipo indica si el libro es Fisico o Digital
// Retorna un ibjeto libro que puede ser digital o fisico.

// Si "tipo" no coincide con Fisico o Digital, el sistema tira una excepcion
// sirve para evitar crear libros desconocidos


