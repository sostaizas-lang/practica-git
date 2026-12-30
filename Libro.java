/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */


public class Libro {
    // Atributos privados
    private String titulo;
    private String autor;
    private int numeroPaginas;
    private boolean disponible;
    
    // Constructor
    public Libro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.disponible = true; // Por defecto está disponible
    }
    
    // Getters
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getNumeroPaginas() {
        return numeroPaginas;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    
    // Métodos
    public void prestar() {
        if (disponible) {
            disponible = false;
            System.out.println("El libro \"" + titulo + "\" ha sido prestado");
        } else {
            System.out.println(" El libro \"" + titulo + "\" ya está prestado");
        }
    }
    
    public void devolver() {
        if (!disponible) {
            disponible = true;
            System.out.println(" El libro \"" + titulo + "\" ha sido devuelto");
        }
    }
}
