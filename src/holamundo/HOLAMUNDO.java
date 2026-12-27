/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package holamundo;

/**
 *
 * @author USER
 */
public class HOLAMUNDO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       // Mi primer proyecto
       
       Estudiante a1= new Estudiante();
        a1.nombre="Mario";
        a1.apellido="Palma";
        a1.cedula=11111;
        
        a1.imprimir();
        
        Estudiante a2= new Estudiante();
        a2.nombre="Sofia";
        a2.apellido="Ostaiza";
        a2.cedula=22222;
        
        a2.imprimir();
        
        Estudiante a3= new Estudiante();
        a3.nombre="Gabriela";
        a3.apellido="Ostaiza";
        a3.cedula=22222;
          
        
        a3.imprimir();
        
        Maestro m1=new Maestro();
        m1.nombre="Alicia";
        m1.telefono="09999999";
        
        m1.imprimirnombre();
        m1.imprimir();
        
        
        
       
    }
    
}
