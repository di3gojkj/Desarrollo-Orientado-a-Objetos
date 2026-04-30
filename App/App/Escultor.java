/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author diego
 */
public class Escultor {
    private String rut;
    private int numero;
    private String nombre;
    private String fechaIngreso;
    private Galeria galeria;

    public Escultor() {
    }
    
    

    public Escultor(String rut, int numero, String nombre, String fechaIngreso, Galeria galeria) {
        this.rut = rut;
        this.numero = numero;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.galeria = galeria;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Galeria getGaleria() {
        return galeria;
    }

    public void setGaleria(Galeria galeria) {
        this.galeria = galeria;
    }
}


