/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package holamundo;

public class Estudiante {
    String nombre;
    String apellido;
    String cedula;
    String carrera;

    Estudiante() {
    }

    Estudiante(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    Estudiante(String nombre, String apellido, String cedula, String carrera) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.carrera = carrera;
    }

    public void mostrarInformacion() {
        System.out.println("El nombre: " + nombre
                + " su apellido: " + apellido
                + " su cedula: " + cedula
                + " su carrera: " + carrera);
    }
}
