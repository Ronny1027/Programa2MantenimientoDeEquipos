/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programa2mantenimientodeequipos;
import java.io.Serializable;

/**
 *
 * @author ronni
 */
public class Tareas implements Serializable {
    private static final long serialVersionUID = 1L;
    private int numTare;
    private String descripcion;
    
    
    public Tareas(){};
    
    public Tareas(int numTare, String descripcion){
        this.numTare = numTare;
        this.descripcion = descripcion;
    }
    
    //Sección de setters y getters de cada elemento.
    // Identificación
    public int getNumTare() {
        return numTare;
    }

    public void setNumTare(int numTare) {
        this.numTare = numTare;
    }

    // Descripción
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String toString() {
        return numTare + " - " + descripcion;
    }
}
