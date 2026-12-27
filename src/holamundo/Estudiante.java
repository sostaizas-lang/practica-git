/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package holamundo;

/**
 *
 * @author SOFIA OSTAIZA
 */
public class Estudiante {
    String nombre;
    String apellido;
    int cedula;
    Estudiante(){
    }
    Estudiante(String nombre,String apellido){
        this.nombre=nombre;
        this.apellido=apellido;
    }
    Estudiante(String nombre,String apellido,int cedula){
    }
    
    Estudiante(String nombre ,String apellido , int c)
        this.nombre=nombre;
        this.apellido=apellido;
        this.cedula= cedula;
    }
      
    public void imprimir(){
        System.out.println("El nombre:"+nombre+" su apellido:"+ apellido+" su cedula:"+cedula);
    }
    
}
