package Prototype;

import Builder.Usuario;
import FactoryMethod.Libro;

import java.time.LocalDate;

public class Prestamo implements Cloneable {    // Implementamos Cloneable saber que este objeto puede ser clonado
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    // Constructor de prestamos, donde le pasamos un Libro, un Usuario y las fechas
    public Prestamo(Libro libro, Usuario usuario,  LocalDate fechaInicio, LocalDate fechaFin) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // Metodos get y set
    public Libro getLibro() {
        return libro; }
    public Usuario getUsuario() {
        return usuario; }
    public LocalDate getFechaInicio() {
        return fechaInicio; }
    public LocalDate getFechaFin() {
        return fechaFin; }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario; }
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio; }
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin; }



    // Implementacion del Patron Prototype
    @Override
    public Prestamo clone() {
        try{
            return(Prestamo) super.clone();         // Llamamos al metodo clon de la clase Object
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(" No se pudo clonar el prestamo en este momento ", e);  // Lanzamos una excepcion si el objeto no se puede clonar

        }
    }

    public String toString() {                    // Usamos toString para modificar como se ve la imprecion en pantalla
        return " Prestamo {" +
                " libro=' " + libro.getTitulo() + '\'' +
                ", usuario=' " + usuario.getNombre() + '\'' +
                ", inicio=" + fechaInicio +
                ", fin=" + fechaFin +
                '}';
    }

}
