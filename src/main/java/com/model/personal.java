/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model;
import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author Medel
 */

/**
 * 
 * los atributos que asignemos aqui no tienen por que ser iguales a los de la base de datos, 
 * pero es recomendable que si lo sean, para evitar confusiones
 * 
 */

public class personal {
    private int idPersona;
    private String nombre;
    private String apellidos;
    private String correo;
    private String fecha;
    private String sexo;


    public personal() {
    }

    public personal(int idPersona, String nombre, String apellidos, String correo, String fecha, String sexo) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.fecha = fecha;
        this.sexo = sexo;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
    

    @Override
    public String toString() {
        return "personal{" + "idPersona=" + idPersona + ", nombre=" + nombre + 
        ", apellidos=" + apellidos + ", correo=" + correo + ", fecha=" + fecha + ", sexo=" + sexo + '}';
    }
    
      public int calcularEdad(){
        int edad = 0;
        LocalDate f_nacimiento = LocalDate.of(Integer.valueOf(fecha.substring(0, 4)),
                                              Integer.valueOf(fecha.substring(5, 7)),
                                              Integer.valueOf(fecha.substring(8, 10)));
        LocalDate f_actual = LocalDate.now();
        Period periodo = Period.between(f_nacimiento, f_actual);
        edad = periodo.getYears();
        return edad;
    }
}
