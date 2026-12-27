/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package holamundo;

public class HOLAMUNDO {

    public static void main(String[] args) {
        System.out.println("hola mundo");

        Estudiante a1 = new Estudiante();
        a1.nombre = "Mario";
        a1.apellido = "Palma";
        a1.cedula = "11111";
        a1.carrera = "Sistemas";

        a1.mostrarInformacion();

        Estudiante a2 = new Estudiante();
        a2.nombre = "Sofia";
        a2.apellido = "Ostaiza";
        a2.cedula = "22222";
        a2.carrera = "Tecnologías de la información";

        a2.mostrarInformacion();

        Estudiante a3 = new Estudiante();
        a3.nombre = "Gabriela";
        a3.apellido = "Ostaiza";
        a3.cedula = "22222";
        a3.carrera = "Telemática";

        a3.mostrarInformacion();

        Maestro m1 = new Maestro();
        m1.nombre = "Alicia";
        m1.telefono = "09999999";

        m1.imprimirnombre();
        m1.imprimir();
    }
}