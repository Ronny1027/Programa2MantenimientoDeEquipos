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
public class Fallas implements Serializable {
    private static final long serialVersionUID = 1L;
    private int identFalla;
    private String descFalla;
    
    public Fallas(){};
    
    public Fallas(int identFalla, String descFalla){
        this.identFalla = identFalla;
        this.descFalla = descFalla;
    }
    
    //Sección de setters y getters de cada elemento.
    // Identificación
    public int getIdentFalla() {
        return identFalla;
    }

    public void setIdentFalla(int identFalla) {
        this.identFalla = identFalla;
    }

    // Descripción
    public String getDescFalla() {
        return descFalla;
    }

    public void setDescFalla(String descFalla) {
        this.descFalla = descFalla;
    }
    public String toString() {
        return identFalla + " - " + descFalla;
    }
}
