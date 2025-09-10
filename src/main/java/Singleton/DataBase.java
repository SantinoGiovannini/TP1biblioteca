package Singleton;

import FactoryMethod.Libro;

import java.util.ArrayList;
import java.util.List;

public class DataBase {
    private static DataBase instance;    //Declaro Instancia la cual guarda la unica instancia de DataBase

    private List<Libro> libros;          //Almacenamiento en memoria de Libros

    //Constructor privado
    private DataBase(){
        libros = new ArrayList<>();     //Inicializo la lista de libros vacia.
    }

    //Metodo que verifica la Var.Instancia, para tener una unica instancia.
    public static DataBase getInstance(){
        if(instance == null){               // Si aun no existe la instancia
            instance = new DataBase();      // Creo la intancia
        }
        return instance;
    }

    //Metodos de Gestion para Agregar y listar los libros.
    public void agregarLibro(Libro libro){         // Aqui pasamos como parametro un objeto Libro y lo agrego a la list de "libro"
        libros.add(libro);                         // Aqui lo estoy agregando al final de la list
    }

    public List<Libro> listarLibros(){
        return libros;                             //Devuelve la lista de libros almacenados
    }

}
