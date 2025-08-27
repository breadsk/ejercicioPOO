/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author nikom
 */
public class Alumno {

    private String rut = "";
    private String nombres = "";
    private String apellidos = "";
    private int edad = 0;
    private Boolean activo = false;
    
    public Alumno(){}
    
    public Alumno(String rut,String nombres,String apellidos,int edad){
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
            throw new IllegalArgumentException("Nombres no pueden ir vacios");
        }
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Apellidos no pueden ir vacios");
        }
        this.apellidos = apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad < 18) {
           throw new IllegalArgumentException("La edad debe ser mayor o igual a 18 años");            
        }
        if (edad > 120) {
           throw new IllegalArgumentException("La edad debe ser un valor razonable (máximo 120 años)");
        }
        this.edad = edad;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
    
    public void activar(){
        this.activo = !activo;
    }
    
    @Override
    public String toString(){
        return "Alumno: { rut: " + getRut() + ", nombres: "+ getNombres() + 
                ", apellidos: " + getApellidos() + ", edad: "+ getEdad() +
                ", activo: " + getActivo() + "}";
    }
}
