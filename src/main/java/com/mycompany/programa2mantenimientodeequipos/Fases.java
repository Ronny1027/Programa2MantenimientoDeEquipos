/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programa2mantenimientodeequipos;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ronni
 */
public class Fases implements Serializable {
    private static final long serialVersionUID = 1L;
    private Equipos equipo;
    private int numFase;
    private String tipoFrecuencia;
    private int medidor;
    private int ciclos;
    private List<Tareas> tareas;
    private String partes;
    private String herramientas;
    private String personal;
    private float horasMante;
    
    //Constructor para las tareas.
    public Fases() {
        this.tareas = new ArrayList<>();
    }

    //Constructor para las fases.
    public Fases(Equipos equipo,int numFase, String tipoFrecuencia, int medidor, int ciclos, 
                 List<Tareas> tareas, String partes, String herramientas, 
                 String personal, float horasMante) {
        this.equipo = equipo;
        this.numFase = numFase;
        this.tipoFrecuencia = tipoFrecuencia;
        this.medidor = medidor;
        this.ciclos = ciclos;
        this.tareas = tareas != null ? tareas : new ArrayList<>();
        this.partes = partes;
        this.herramientas = herramientas;
        this.personal = personal;
        this.horasMante = horasMante;
    }
    
    // Equipo
    public Equipos getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipos equipo) {
        this.equipo = equipo;
    }
    //Número de fase
    public int getNumFase(){
        return numFase;
    }
    
    public void setNumFase(){
        this.numFase = numFase;
    }
    
    // Tipo de frecuencia
    public String getTipoFrecuencia() {
        return tipoFrecuencia;
    }

    public void setTipoFrecuencia(String tipoFrecuencia) {
        this.tipoFrecuencia = tipoFrecuencia;
    }

    // Medidor
    public int getMedidor() {
        return medidor;
    }

    public void setMedidor(int medidor) {
        this.medidor = medidor;
    }

    // Ciclos
    public int getCiclos() {
        return ciclos;
    }

    public void setCiclos(int ciclos) {
        this.ciclos = ciclos;
    }

    // Tareas
    public List<Tareas> getTareas() {
        return tareas;
    }

    public void setTareas(List<Tareas> tareas) {
        this.tareas = tareas;
    }

    // Partes
    public String getPartes() {
        return partes;
    }

    public void setPartes(String partes) {
        this.partes = partes;
    }

    // Herramientas
    public String getHerramientas() {
        return herramientas;
    }

    public void setHerramientas(String herramientas) {
        this.herramientas = herramientas;
    }

    // Personal
    public String getPersonal() {
        return personal;
    }

    public void setPersonal(String personal) {
        this.personal = personal;
    }

    // Horas de mantenimiento
    public float getHorasMante() {
        return horasMante;
    }

    public void setHorasMante(float horasMante) {
        this.horasMante = horasMante;
    }
    
    // Método toString para mostrar la fase
    public String toString() {
        return "Fase " + numFase + " - " + tipoFrecuencia + " cada " + medidor + " - Ciclos: " + ciclos;
    }
    
    //Sección de validaciones
    //Unicamente se hacen validaciones simples.
    //Se hacen solamente las validaciones necesarias y las que se pueden hacer desde aqui.
    // Partes
    public String validarPartes() {
        if (partes == null || partes.trim().isEmpty()) {
            return "Por favor digite partes válidas";
        }
        String partesLimpia = partes.trim();

        // Validar longitud mínima
        if (partesLimpia.length() < 2) {
            return "Por favor digite partes válidas";
        }

        // Validar que no sea solo números
        if (partesLimpia.matches("^[0-9]+$")) {
            return "Por favor digite partes válidas";
        }

        // Validar que no sea solo espacios
        if (partesLimpia.matches("^\\s+$")) {
            return "Por favor digite partes válidas";
        }
        return null;
    }

    // Herramientas
    public String validarHerramientas() {
        if (herramientas == null || herramientas.trim().isEmpty()) {
            return "Por favor digite herramientas válidas";
        }
        String herramientasLimpia = herramientas.trim();

        // Validar longitud mínima
        if (herramientasLimpia.length() < 2) {
            return "Por favor digite herramientas válidas";
        }

        // Validar que no sea solo números
        if (herramientasLimpia.matches("^[0-9]+$")) {
            return "Por favor digite herramientas válidas";
        }

        // Validar que no sea solo espacios
        if (herramientasLimpia.matches("^\\s+$")) {
            return "Por favor digite herramientas válidas";
        }
        return null;
    }

    // Personal
    public String validarPersonal() {
        if (personal == null || personal.trim().isEmpty()) {
            return "Por favor digite personal válido";
        }
        String personalLimpio = personal.trim();

        // Validar longitud mínima
        if (personalLimpio.length() < 2) {
            return "Por favor digite personal válido";
        }

        // Validar que no sea solo números
        if (personalLimpio.matches("^[0-9]+$")) {
            return "Por favor digite personal válido";
        }

        // Validar que no sea solo espacios
        if (personalLimpio.matches("^\\s+$")) {
            return "Por favor digite personal válido";
        }
        return null;
    }
    
    // Horas de mantenimiento
    public String validarHoras() {
        if (horasMante <= 0) {
            return "Las horas estimadas deben ser mayores a 0";
        }
        return null;
    }
    
    // Validación completa de la fase
    public List<String> validarFaseCompleta() {
        List<String> errores = new ArrayList<>();
        
        agregarError(errores, validarPartes());
        agregarError(errores, validarHerramientas());
        agregarError(errores, validarPersonal());
        agregarError(errores, validarHoras());
        return errores;
    }
    
    private void agregarError(List<String> errores, String error) {
        if (error != null) {
            errores.add(error);
        }
    }
    
}
