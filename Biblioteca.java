/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Biblioteca {
    // Atributos privados
    private String nombre;
    private List<Libro> libros;
    
    // Constructor
    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }
    
    // Agregar libro: NO permite null
    public void agregarLibro(Libro libro) {
        if (libro == null) {
            System.out.println("No se puede agregar un valor nulo");
            return;
        }
        libros.add(libro);
        System.out.println("Libro \"" + libro.getTitulo() + "\" agregado");
    }
    
    // Contar libros
    public int contarLibros() {
        return libros.size();
    }
    
    // Mostrar disponibles
    public void mostrarDisponibles() {
        System.out.println("\n Libros disponibles en \"" + nombre + "\":");
        boolean hayDisponibles = false;
        for (Libro l : libros) {
            if (l.isDisponible()) {
                System.out.println("  - " + l.getTitulo() + " de " + l.getAutor());
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("  No hay libros disponibles");
        }
    }
    
    // Devolver vista que NO se pueda modificar
    public List<Libro> getLibros() {
        return Collections.unmodifiableList(libros);
    }
    
    public String getNombre() {
        return nombre;
    }
}
