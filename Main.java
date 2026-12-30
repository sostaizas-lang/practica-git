/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRÁCTICA: BIBLIOTECA Y LIBROS ===\n");
        
        // 1. Crear biblioteca
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Municipal");
        
        // 2. Crear 3 libros
        Libro l1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 450);
        Libro l2 = new Libro("El principito", "Antoine de Saint-Exupéry", 96);
        Libro l3 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 863);
        
        // 3. Agregar libros
        System.out.println("--- Agregando libros ---");
        miBiblioteca.agregarLibro(l1);
        miBiblioteca.agregarLibro(l2);
        miBiblioteca.agregarLibro(l3);
        System.out.println("Total de libros: " + miBiblioteca.contarLibros());
        
        // 4. Mostrar disponibles antes de prestar
        miBiblioteca.mostrarDisponibles();
        
        // 5. Prestar un libro
        System.out.println("\n--- Prestando un libro ---");
        l1.prestar();
        
        // 6. Mostrar disponibles después de prestar
        miBiblioteca.mostrarDisponibles();
        
        // 7. Intentar agregar null
        System.out.println("\n--- Intento de agregar null ---");
        int antes = miBiblioteca.contarLibros();
        miBiblioteca.agregarLibro(null);
        int despues = miBiblioteca.contarLibros();
        System.out.println("Cantidad antes: " + antes);
        System.out.println("Cantidad después: " + despues);
        System.out.println(antes == despues ? "CORRECTO: La cantidad no cambió" : " ERROR: La cantidad cambió");
        
        // 8. Intentar modificar la lista desde fuera
        System.out.println("\n--- Intento de modificar getLibros() ---");
        try {
            List<Libro> lista = miBiblioteca.getLibros();
            lista.add(new Libro("Libro falso", "Prueba", 100));
            System.out.println("No debería haber permitido agregar");
        } catch (UnsupportedOperationException e) {
            System.out.println(" CORRECTO: No se puede modificar la lista desde fuera");
        }
        
        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}
