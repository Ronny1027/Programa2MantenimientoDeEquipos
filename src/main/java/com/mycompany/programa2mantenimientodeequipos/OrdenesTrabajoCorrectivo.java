package com.mycompany.programa2mantenimientodeequipos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una orden de trabajo para mantenimiento correctivo.
 * Se genera cuando un equipo presenta una falla o avería.
 */
public class OrdenesTrabajoCorrectivo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Atributos principales
    private int idOrden;
    private Equipos equipo;
    private LocalDate fechaOrden;
    private LocalDate fechaEjecucion;
    private String observaciones;
    private List<FallasObservadas> listaFallas; // Fallas reportadas inicialmente
    
    // Estado de la orden
    private String estado; // PENDIENTE, EN_PROCESO, TERMINADA, CANCELADA
    
    // Datos cuando inicia
    private LocalDate fechaInicio;
    
    // Datos cuando termina
    private LocalDate fechaFinalizacion;
    private float horasTrabajo;
    private int costoManoObra;
    private int costoMateriales;
    private String observacionesFinales;
    private List<FallasObservadas> fallasEncontradas; // Fallas encontradas durante el trabajo
    
    // Datos cuando se cancela
    private LocalDate fechaCancelacion;
    private String motivoCancelacion;
    
    /**
     * Constructor para crear una nueva orden de trabajo correctivo
     */
    public OrdenesTrabajoCorrectivo(int idOrden, Equipos equipo, LocalDate fechaOrden,
                                     LocalDate fechaEjecucion, String observaciones,
                                     List<FallasObservadas> listaFallas) {
        this.idOrden = idOrden;
        this.equipo = equipo;
        this.fechaOrden = fechaOrden;
        this.fechaEjecucion = fechaEjecucion;
        this.observaciones = observaciones;
        this.listaFallas = listaFallas != null ? listaFallas : new ArrayList<>();
        this.estado = "PENDIENTE";
        this.fallasEncontradas = new ArrayList<>();
    }
    
    /**
     * Inicia la orden de trabajo correctivo
     */
    public void iniciarOrden() {
        if ("PENDIENTE".equals(this.estado)) {
            this.fechaInicio = LocalDate.now();
            this.estado = "EN_PROCESO";
        }
    }
    
    /**
     * Finaliza la orden de trabajo correctivo
     */
    public void finalizarOrden(LocalDate fechaFin, float horas, int costoMano, 
                               int costoMat, String obsFinales,
                               List<FallasObservadas> fallasReportadas,
                               List<FallasObservadas> fallasEncontradas) {
        if ("EN_PROCESO".equals(this.estado)) {
            this.fechaFinalizacion = fechaFin;
            this.horasTrabajo = horas;
            this.costoManoObra = costoMano;
            this.costoMateriales = costoMat;
            this.observacionesFinales = obsFinales;
            
            // Actualizar causas y acciones de las fallas reportadas
            if (fallasReportadas != null) {
                this.listaFallas = fallasReportadas;
            }
            
            // Agregar fallas encontradas durante el trabajo
            if (fallasEncontradas != null) {
                this.fallasEncontradas = fallasEncontradas;
            }
            
            this.estado = "TERMINADA";
        }
    }
    
    /**
     * Cancela la orden de trabajo correctivo
     */
    public void cancelarOrden(String motivo) {
        if ("PENDIENTE".equals(this.estado) || "EN_PROCESO".equals(this.estado)) {
            this.fechaCancelacion = LocalDate.now();
            this.motivoCancelacion = motivo;
            this.estado = "CANCELADA";
        }
    }
    
    // Getters y Setters
    public int getIdOrden() {
        return idOrden;
    }
    
    public Equipos getEquipo() {
        return equipo;
    }
    
    public LocalDate getFechaOrden() {
        return fechaOrden;
    }
    
    public LocalDate getFechaEjecucion() {
        return fechaEjecucion;
    }
    
    public void setFechaEjecucion(LocalDate fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public List<FallasObservadas> getListaFallas() {
        return listaFallas;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }
    
    public LocalDate getFechaFinalizacion() {
        return fechaFinalizacion;
    }
    
    public float getHorasTrabajo() {
        return horasTrabajo;
    }
    
    public int getCostoManoObra() {
        return costoManoObra;
    }
    
    public int getCostoMateriales() {
        return costoMateriales;
    }
    
    public String getObservacionesFinales() {
        return observacionesFinales;
    }
    
    public List<FallasObservadas> getFallasEncontradas() {
        return fallasEncontradas;
    }
    
    public LocalDate getFechaCancelacion() {
        return fechaCancelacion;
    }
    
    public String getMotivoCancelacion() {
        return motivoCancelacion;
    }
    
    @Override
    public String toString() {
        return "Orden #" + idOrden + " - " + equipo.getDescripcion() + 
               " - Estado: " + estado + " - Fecha: " + fechaOrden;
    }
}
