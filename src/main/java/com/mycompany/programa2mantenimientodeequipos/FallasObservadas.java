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
public class FallasObservadas implements Serializable {
    private static final long serialVersionUID = 1L;
    private Fallas falla;           // Referencia a la falla del catálogo
    private String causas;          // Causas específicas de esta ocurrencia
    private String accionesTomadas; // Acciones realizadas para esta falla
    
    // Constructor completo
    public FallasObservadas(Fallas falla, String causas, String accionesTomadas) {
        this.falla = falla;
        this.causas = causas;
        this.accionesTomadas = accionesTomadas;
    }

    // Getters y Setters
    public Fallas getFalla() {
        return falla;
    }
    
    public void setFalla(Fallas falla) {
        this.falla = falla;
    }
    
    public String getCausas() {
        return causas;
    }
    
    public void setCausas(String causas) {
        this.causas = causas;
    }
    
    public String getAccionesTomadas() {
        return accionesTomadas;
    }
    
    public void setAccionesTomadas(String accionesTomadas) {
        this.accionesTomadas = accionesTomadas;
    }
    
    // Método toString para mostrar en listas
    public String toString() {
        return "Falla " + falla.getIdentFalla() + " - " + falla.getDescFalla();
    }
    
    
    
}
