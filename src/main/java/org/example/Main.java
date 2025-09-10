package org.example;

import java.time.LocalDate;
import java.util.*;

import AbstractFactory.AbstractFactory;
import AbstractFactory.AdminFactory;
import AbstractFactory.InterfazUI;
import AbstractFactory.MetodoEnvio;
import Builder.Usuario;
import FactoryMethod.Libro;
import FactoryMethod.LogisticaLibro;
import Prototype.Prestamo;
import Singleton.DataBase;
import AbstractFactory.UsuarioFactory;

public class Main {
    public static void main(String[] args) {
        // Prime llamado a la base de datos
        DataBase db = DataBase.getInstance();

        // Segundo llamado a la base de datos.
        //DataBase db2 = DataBase.getInstance();

        // Tercer llamado a la base de datos.
        //DataBase db3 = DataBase.getInstance();

        // Comprobacion para ver si las 2 bases de datos son iguales
        // System.out.println(" db1 == db2 " + (db1 == db2));
        // System.out.println(" db2 == db3 " + (db2 == db3));

        // Creamos Libros con Factory Method.
        Libro libro1 = LogisticaLibro.crearLibro("fisico", "1984", "George Orwell");
        Libro libro2 = LogisticaLibro.crearLibro("Digital", "El Quijote", "Cervantes");
        Libro libro3 = LogisticaLibro.crearLibro("Digital", "Como Programar", "Santino Giovannini");

        // Agregamos los libros a la Base de Datos.
        db.agregarLibro(libro1);
        db.agregarLibro(libro2);
        db.agregarLibro(libro3);

        // Mostramos los Libros en consola
        System.out.println(" Libro Disponibles en la base de datos ");
        for (Libro libro : db.listarLibros()) {
            System.out.println(libro.getTitulo() + " - " + libro.getAutor() + " - " + libro.getTipo());
        }
        System.out.println("-----------------------------------------------------------------------");

        // Supongamos que el usuario que entra es un ADMIN
        AbstractFactory factoryAdmin = new AdminFactory();
        InterfazUI uiAdmin = factoryAdmin.crearUI();
        MetodoEnvio envioAdmin = factoryAdmin.crearEnvio();

        uiAdmin.mostrarMenu();
        envioAdmin.enviar(" 1984 de George Orwell ");

        System.out.println("-----------------------------------------------------------------------");

        // Supongamos que ahora entra un USUARIO común
        AbstractFactory factoryUsuario = new UsuarioFactory();
        InterfazUI uiUsuario = factoryUsuario.crearUI();
        MetodoEnvio envioUsuario = factoryUsuario.crearEnvio();

        uiUsuario.mostrarMenu();
        envioUsuario.enviar(" El Quijote de Cervantes ");

        // Crear usuario con todos los datos (Patrpn BUILDER)
        Usuario usuario1 = new Usuario.Builder()
                .setNombre("Santino Giovannini")
                .setEmail("santinogiovannini11@gmail.com")
                .setFechaDeNacimiento("25/03/2002")
                .setDireccion("Chaco 3010")
                .setTelefono(123456789)
                .build();

        Usuario usuario2 = new Usuario.Builder()
                .setNombre(" Moron Nicolas ")
                .setEmail(" nicolasmoron@gmail.com ")
                .setFechaDeNacimiento(" 25/03/2002 ")
                .setDireccion(" Chaco 3010 ")
                .setTelefono(123456789)
                .build();

        Usuario usuario3 = new Usuario.Builder()
                .setNombre("Carlos Diaz")
                .setEmail("carlos@email.com")
                .setFechaDeNacimiento(" 25/03/2002 ")
                .setDireccion(" Chaco 3010 ")
                .setTelefono(123456789)
                .build();

        // Mostrar datos del usuario1 en pantalla
        System.out.println(" ----------------------------------------------------------------------------------- ");
        System.out.println(" Usuario Disponibles en la base de datos ");
        System.out.println("Nombre: " + usuario1.getNombre());
        System.out.println("Email: " + usuario1.getEmail());
        System.out.println("Fecha de Nacimiento: " + usuario1.getFechaNacimiento());
        System.out.println("Direccion: " + usuario1.getDireccion());
        System.out.println("Telefono: " + usuario1.getTelefono());
        System.out.println(" ----------------------------------------------------------------------------------- ");

        // Mostrar datos del usuario2 en pantalla
        System.out.println(" Usuario Disponibles en la base de datos ");
        System.out.println("Nombre: " + usuario2.getNombre());
        System.out.println("Email: " + usuario2.getEmail());
        System.out.println("Fecha de Nacimiento: " + usuario2.getFechaNacimiento());
        System.out.println("Direccion: " + usuario2.getDireccion());
        System.out.println("Telefono: " + usuario2.getTelefono());
        System.out.println(" ----------------------------------------------------------------------------------- ");

        // Mostrar datos del usuario3 en pantalla
        System.out.println(" Usuario Disponibles en la base de datos ");
        System.out.println("Nombre: " + usuario3.getNombre());
        System.out.println("Email: " + usuario3.getEmail());
        System.out.println("Fecha de Nacimiento: " + usuario3.getFechaNacimiento());
        System.out.println("Direccion: " + usuario3.getDireccion());
        System.out.println("Telefono: " + usuario3.getTelefono());
        System.out.println(" ----------------------------------------------------------------------------------- ");

        Prestamo prestamo1 = new Prestamo(libro1, usuario1, LocalDate.now(), LocalDate.now().plusDays(15));

        // Clonamos el prestamos para el mismo usuario (1 Clone)
        Prestamo prestamo2 = prestamo1.clone();
        prestamo2.setFechaInicio(LocalDate.now().plusDays(1));
        prestamo2.setFechaFin(LocalDate.now().plusDays(16));

        // Clon 2: Pero con un usuario diferente.
        Prestamo prestamoClon2 = prestamo1.clone();
        prestamoClon2.setUsuario(usuario2);
        prestamoClon2.setFechaInicio(LocalDate.now().plusDays(1));
        prestamoClon2.setFechaFin(LocalDate.now().plusDays(10));

        //Clon 3: Cambiamos de usuario una ves mas
        Prestamo prestamoClon3 = prestamo1.clone();
        prestamoClon3.setUsuario(usuario3);
        prestamoClon3.setFechaInicio(LocalDate.now().plusDays(1));
        prestamoClon3.setFechaFin(LocalDate.now().plusDays(10));

        // Mostramos los préstamos
        System.out.println(prestamo1);
        System.out.println(prestamo2);
        System.out.println(" Clon 2: " + prestamoClon2);
        System.out.println(" Clon 3: " + prestamoClon3);
    }
}