/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author nikom
 */
public class Persona {

    protected String rut;
    protected String nombres;
    protected String apellidos;
    protected int edad;
    
    public Persona(){}
    
    public Persona(String rut, String nombres, String apellidos, int edad) {
        this.setRut(rut);
        this.setNombres(nombres);
        this.setApellidos(apellidos);
        this.setEdad(edad);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío");
        }
        this.rut = rut;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        if (nombres == null || nombres.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombres no pueden ir vacíos");
        }
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Apellidos no pueden ir vacíos");
        }
        this.apellidos = apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad < 0) {
           throw new IllegalArgumentException("La edad debe ser mayor o igual a 0 años");            
        }
        if (edad > 120) {
           throw new IllegalArgumentException("La edad debe ser un valor razonable (máximo 120 años)");
        }
        this.edad = edad;
    }
    
    @Override
    public String toString() {
        return "Persona{" +
               "rut='" + rut + '\'' +
               ", nombres='" + nombres + '\'' +
               ", apellidos='" + apellidos + '\'' +
               ", edad=" + edad +
               '}';
    }
    
}
