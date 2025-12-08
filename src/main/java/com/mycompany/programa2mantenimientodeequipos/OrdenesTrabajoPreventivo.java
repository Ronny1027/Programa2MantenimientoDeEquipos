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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class OrdenesTrabajoPreventivo implements Serializable {
    private static final long serialVersionUID = 1L;
    private int idOrden;
    private Equipos equipo;
    private Fases fase;
    private LocalDate fechaProgramada;
    private LocalDate fechaInicio;
    private LocalDate fechaFinalizacion;
    private LocalDate fechaCancelacion;
    private String motivoCancelacion;
    private float horasTrabajo;
    private int costoManoObra;
    private int costoMateriales;
    private String observaciones;
    private List<FallasObservadas> fallasObservadas;
    private String estado; // PENDIENTE, EN_PROCESO, TERMINADA, CANCELADA
    
    // Constructor para orden recién creada (automática)
    public OrdenesTrabajoPreventivo(int idOrden, Equipos equipo, Fases fase) {
        this.idOrden = idOrden;
        this.equipo = equipo;
        this.fase = fase;
        this.fechaProgramada = calcularFechaProgramada();
        this.estado = "PENDIENTE";
        this.fallasObservadas = new ArrayList<>();
    }
    
    private LocalDate calcularFechaProgramada() {
    
    Date fechaServiDate = equipo.getFechaServi();
    
    // Si no hay fecha de puesta en servicio, no generar orden
    if (fechaServiDate == null) {
        return null;
    }
    
    // Convertir java.util.Date a LocalDate
    LocalDate fechaBase = fechaServiDate.toInstant()
                          .atZone(ZoneId.systemDefault())
                          .toLocalDate();
    
    // Cálculo basado en el tipo de frecuencia y medidor
    switch (fase.getTipoFrecuencia()) {
        case "1. DÍA":
            return fechaBase.plusDays(fase.getMedidor());
        case "2. SEMANA":
            return fechaBase.plusWeeks(fase.getMedidor());
        case "3. MES":
            return fechaBase.plusMonths(fase.getMedidor());
        case "4. AÑO":
            return fechaBase.plusYears(fase.getMedidor());
        default:
            return fechaBase.plusMonths(1);
    }
}
    
    // Getters y Setters 
    //ID de la orden
    public int getIdOrden() { 
        return idOrden; 
    }
    public void setIdOrden(int idOrden){
        this.idOrden = idOrden;
    }
    //Equipo de la orden
    public Equipos getEquipo() { 
        return equipo; 
    }
    public void setEquipo(Equipos equipos){
        this.equipo = equipo;
    }
    //Fase de la orden
    public Fases getFase() { 
        return fase; 
    }
    public void setFase(Fases fase){
        this.fase = fase;
    }
    //Fecha Programada de la orden
    public LocalDate getFechaProgramada() {
        return fechaProgramada; 
    }
    public void setFechaProgramada(LocalDate fechaProgramada) {
        this.fechaProgramada = fechaProgramada ; 
    }
    //Fecha de inicio de la orden
    public LocalDate getFechaInicio() { 
        return fechaInicio; 
    }
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio; 
    }
    //Fecha de finalización de la orden
    public LocalDate getFechaFinalizacion() { 
        return fechaFinalizacion; 
    }
    public void setFechaFinalizacion(LocalDate fechaFinalizacion) { 
        this.fechaFinalizacion = fechaFinalizacion; 
    }
    //Fecha de cancelación de la orden
    public LocalDate getFechaCancelacion() {
        return fechaCancelacion; 
    }
    public void setFechaCancelacion(LocalDate fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion; 
    }
    //Motivo de la cancelación de la orden
    public String getMotivoCancelacion() {
        return motivoCancelacion; 
    }
    public void setMotivoCancelacion(String motivoCancelacion) {
        this.motivoCancelacion = motivoCancelacion; 
    }
    //Horas de trabajo de la orden
    public float getHorasTrabajo() { 
        return horasTrabajo; 
    }
    public void setHorasTrabajo(float horasTrabajo) {
        this.horasTrabajo = horasTrabajo; 
    }
    //Costo en mano de obra de la orden.
    public int getCostoManoObra() {
        return costoManoObra; 
    }
    public void setCostoManoObra(int costoManoObra) { 
        this.costoManoObra = costoManoObra; 
    }
    //Costo de los materiales de la orden
    public int getCostoMateriales() { 
        return costoMateriales; 
    }
    public void setCostoMateriales(int costoMateriales) { 
        this.costoMateriales = costoMateriales; 
    }
    //Observaciones de la orden.
    public String getObservaciones() { 
        return observaciones; 
    }
    public void setObservaciones(String observaciones) { 
        this.observaciones = observaciones; 
    }
    //Lista de fallas observadas de la orden.
    public List<FallasObservadas> getFallasObservadas() { 
        return fallasObservadas; 
    }
    public void setFallasObservadas(List<FallasObservadas> fallasObservadas) {
        this.fallasObservadas = fallasObservadas; 
    }
    //Estado de la orden.
    public String getEstado() { 
        return estado;
    }
    public void setEstado(String estado) { 
        this.estado = estado; 
    }
    

    public void agregarFallaObservada(FallasObservadas falla) {
        if (this.fallasObservadas == null) {
            this.fallasObservadas = new ArrayList<>();
        }
        this.fallasObservadas.add(falla);
    }
    
    //Constructores finales
    //Rellenan la información relacionada con ellos.
    //Cada constructor cambia el estado de la operación.
    public void iniciarOrden() {
        this.fechaInicio = LocalDate.now(); // Fecha real de inicio
        this.estado = "EN_PROCESO";
    }
    
    public void finalizarOrden(LocalDate fechaFin, float horas, int costoManoObra, int costoMateriales, 
                              String observaciones, List<FallasObservadas> fallasObservadas) {
        this.fechaFinalizacion = fechaFin != null ? fechaFin : LocalDate.now();
        this.horasTrabajo = horas;
        this.costoManoObra = costoManoObra;
        this.costoMateriales = costoMateriales;
        this.observaciones = observaciones;
        this.fallasObservadas = fallasObservadas != null ? fallasObservadas : new ArrayList<>();
        this.estado = "TERMINADA";
    }
    
    public void cancelarOrden(String motivo) {
        this.fechaCancelacion = LocalDate.now();
        this.motivoCancelacion = motivo;
        this.estado = "CANCELADA";
    }
    public String toString() {
    return "Orden " + idOrden + " - " + equipo.getDescripcion() + " - " + estado;
    }
    
    
}
