/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;

import java.util.Scanner;

/**
 *
 * @author nikom
 */
public class Ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingrese su rut: ");
        String rut = scanner.nextLine();
        
        System.out.println("Ingrese sus nombres: ");
        String nombres = scanner.nextLine();
        
        System.out.println("Ingrese sus apellidos: ");
        String apellidos = scanner.nextLine();
        
        System.out.println("Ingrese su edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        
        Alumno alumno = new Alumno(rut,nombres,apellidos,edad);
        System.out.println("Alumno agregado con exito");
        
        alumno.activar();
        System.out.println(alumno.toString());
        
    }
    
}
