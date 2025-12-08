/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programa2mantenimientodeequipos;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

/**
 *
 * @author ronni
 */
public class Equipos implements Serializable {
    private static final long serialVersionUID = 1L;
    private int identificacion;
    private String descripcion;
    private String tipoEquipo;
    private String ubicacion;
    private String fabricante;
    private String serie;
    private Date fechaAdqui;
    private Date fechaServi;
    private int mesesVida;
    private String estadoEquipo;
    private int costoIni;
    private String especiTecni;
    private String infoGaran;
    private int equipoPrin;
    
    public Equipos(){};
    
    public Equipos(int identificacion, String descripcion, String tipoEquipo, 
                  String ubicacion, String fabricante, String serie, 
                  Date fechaAdqui, Date fechaServi, int mesesVida, 
                  String estadoEquipo, int costoIni, String especiTecni, 
                  String infoGaran, int equipoPrin) {
        this.identificacion = identificacion;
        this.descripcion = descripcion;
        this.tipoEquipo = tipoEquipo;
        this.ubicacion = ubicacion;
        this.fabricante = fabricante;
        this.serie = serie;
        this.fechaAdqui = fechaAdqui;
        this.fechaServi = fechaServi;
        this.mesesVida = mesesVida;
        this.estadoEquipo = estadoEquipo;
        this.costoIni = costoIni;
        this.especiTecni = especiTecni;
        this.infoGaran = infoGaran;
        this.equipoPrin = equipoPrin;
    }
    //Sección de setters y getters de cada elemento.
    // Identificación
    public int getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(int identificacion) {
        this.identificacion = identificacion;
    }

    // Descripción
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Tipo de equipo
    public String getTipoEquipo() {
        return tipoEquipo;
    }

    public void setTipoEquipo(String tipoEquipo) {
        this.tipoEquipo = tipoEquipo;
    }

    // Ubicación
    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    // Fabricante
    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    // Serie
    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    // Fecha de adquisición
    public Date getFechaAdqui() {
        return fechaAdqui;
    }

    public void setFechaAdqui(Date fechaAdqui) {
        this.fechaAdqui = fechaAdqui;
    }

    // Fecha de puesta en servicio
    public Date getFechaServi() {
        return fechaServi;
    }

    public void setFechaServi(Date fechaServi) {
        this.fechaServi = fechaServi;
    }

    // Meses de vida útil
    public int getMesesVida() {
        return mesesVida;
    }

    public void setMesesVida(int mesesVida) {
        this.mesesVida = mesesVida;
    }

    // Estado del equipo
    public String getEstadoEquipo() {
        return estadoEquipo;
    }

    public void setEstadoEquipo(String estadoEquipo) {
        this.estadoEquipo = estadoEquipo;
    }

    // Costo inicial
    public int getCostoIni() {
        return costoIni;
    }

    public void setCostoIni(int costoIni) {
        this.costoIni = costoIni;
    }

    // Especificaciones técnicas
    public String getEspeciTecni() {
        return especiTecni;
    }

    public void setEspeciTecni(String especiTecni) {
        this.especiTecni = especiTecni;
    }

    // Información de garantía
    public String getInfoGaran() {
        return infoGaran;
    }

    public void setInfoGaran(String infoGaran) {
        this.infoGaran = infoGaran;
    }

    // Equipo principal
    public int getEquipoPrin() {
        return equipoPrin;
    }

    public void setEquipoPrin(int equipoPrin) {
        this.equipoPrin = equipoPrin;
    }
    //Sección de validaciones
    //Unicamente se hacen validaciones simples.
    //El estado y el tipo de equipo no se validan ya que son valores de un 
    //combo box, el usuario no los escribe.
    //Identificación
    public String validarIdentificacion() {
    if (identificacion < 1) {
        return "La identificación del equipo debe ser un número mayor o igual a 1";
    }
    return null;
    }
    //Descripción
    public String validarDescripcion() {
    if (descripcion == null || descripcion.trim().isEmpty()) {
        return "Por favor digite una descripción valida";
    }
    String descLimpia = serie.trim();
    
    // Validar longitud mínima
    if (descLimpia.length() < 2) {
        return "Por favor digite una descripción valida";
    }
    
    // Validar que no sea solo números
    if (descLimpia.matches("^[0-9]+$")) {
        return "Por favor digite una descripción valida";
    }
    
    // Validar que no sea solo espacios
    if (descLimpia.matches("^\\s+$")) {
        return "Por favor digite una descripción valida";
    }
    //Validar que no sea solo caracteres especiales
    if (descLimpia.matches("^[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ]+$")) {
        return "Por favor digite una descripción valida"; 
    }
    return null;
    }
    
    //Ubicación
    public String validarUbicacion() {
    if (ubicacion == null || ubicacion.trim().isEmpty()) {
        return "Por favor digite una ubicación valida";
    }
    String ubiLimpia = serie.trim();
    
    // Validar longitud mínima
    if (ubiLimpia.length() < 2) {
        return "Por favor digite una ubicación valida";
    }
    
    // Validar que no sea solo números
    if (ubiLimpia.matches("^[0-9]+$")) {
        return "Por favor digite una ubicación valida";
    }
    
    // Validar que no sea solo espacios
    if (ubiLimpia.matches("^\\s+$")) {
        return "Por favor digite una ubicación valida";
    }
    //Validar que no sea solo caracteres especiales
    if (ubiLimpia.matches("^[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ]+$")) {
        return "Por favor digite una ubicación valida"; 
    }
    return null;
    }
    
    //Fabricante
    public String validarFabricante() {
    if (fabricante == null || fabricante.trim().isEmpty()) {
        return "Por favor digite un fabricante valido";
    }
    String fabriLimpia = serie.trim();
    
    // Validar longitud mínima
    if (fabriLimpia.length() < 2) {
        return "Por favor digite un fabricante valido";
    }
    
    // Validar que no sea solo números
    if (fabriLimpia.matches("^[0-9]+$")) {
        return "Por favor digite un fabricante valido";
    }
    
    // Validar que no sea solo espacios
    if (fabriLimpia.matches("^\\s+$")) {
        return "Por favor digite un fabricante valido";
    }
    //Validar que no sea solo caracteres especiales
    if (fabriLimpia.matches("^[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ]+$")) {
        return "Por favor digite un fabricante valido"; 
    }
    return null;
    }
    
    //Serie
    public String validarSerie() {
    if (serie == null || serie.trim().isEmpty()) {
        return "Por favor digite una serie valida";
    }
    String serieLimpia = serie.trim();
    // Validar longitud mínima
    if (serieLimpia.length() < 2) {
        return "Por favor digite una serie valida";
    }
    
    // Validar que no sea solo números
    if (serieLimpia.matches("^[0-9]+$")) {
        return "Por favor digite una serie valida";
    }
    
    // Validar que no sea solo espacios
    if (serieLimpia.matches("^\\s+$")) {
        return "Por favor digite una serie valida";
    }
    //Validar que no sea solo caracteres especiales
    if (serieLimpia.matches("^[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ]+$")) {
        return "Por favor digite una serie valida"; 
    }
    return null;
    }
    //Validación de fechas
    public String validarFechas() {
    // Validar fecha de adquisición 
    if (fechaAdqui == null) {
        return "La fecha de adquisición es obligatoria";
    }
    if (fechaServi != null) {
        // Validar que sea >= fecha de adquisición
        if (fechaServi.before(fechaAdqui)) {
            return "La fecha de puesta en servicio no puede ser anterior a la fecha de adquisición";
        }
    }
    return null;
    }
    //Meses de vida util
    public String validarMeses() {
    if (mesesVida < 1) {
        return "Los meses de vida util deben ser un número mayor o igual a 1";
    }
    return null;
    }
    //Costo inicial
    public String validarCosto() {
    if (costoIni < 1) {
        return "El costo inicial debe ser un número mayor o igual a 1";
    }
    return null;
    }
    //Especificaciones tecnicas
    private String validarEspeciTec() {
    // Si es null, es válido (es opcional)
    if (especiTecni == null) {
        return null;
    }
    
    String campoLimpio = especiTecni.trim();
    
    // Si está vacío después de trim, es válido (es opcional)
    if (campoLimpio.isEmpty()) {
        return null;
    }
    
    // Si tiene contenido, validar que sea un String válido
    if (campoLimpio.length() < 2) {
        return "Las especificaciones tecnicas deben tener al menos 2 caracteres";
    }
    // Validar que no sea solo números
    if (campoLimpio.matches("^[0-9]+$")) {
        return "Las especificaciones tecnicas deben ser con caracteres validos";
    }
    
    // Validar que no sea solo espacios
    if (campoLimpio.matches("^\\s+$")) {
        return "Las especificaciones tecnicas deben ser con caracteres validos";
    }
    //Validar que no sea solo caracteres especiales
    if (campoLimpio.matches("^[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ]+$")) {
        return "Las especificaciones tecnicas deben ser caracteres validos";
    }
    
    return null;
    }
    //Información de garantia
    private String validarInfoGarant() {
    // Si es null, es válido (es opcional)
    if (infoGaran == null) {
        return null;
    }
    
    String campoLimpio1 = infoGaran.trim();
    
    // Si está vacío después de trim, es válido (es opcional)
    if (campoLimpio1.isEmpty()) {
        return null;
    }
    
    // Si tiene contenido, validar que sea un String válido
    if (campoLimpio1.length() < 2) {
        return "La información de la garantia debe tener al menos 2 caracteres";
    }
    // Validar que no sea solo números
    if (campoLimpio1.matches("^[0-9]+$")) {
        return "La información de la garantia debe ser con caracteres validos";
    }
    
    // Validar que no sea solo espacios
    if (campoLimpio1.matches("^\\s+$")) {
        return "La información de la garantia debe ser con caracteres validos";
    }
    if (campoLimpio1.matches("^[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ]+$")) {
        return "La información de la garantia debe ser caracteres validos ";
       
    }
    
    return null;
    }
    //Metodo final para recorrer todos los errores
    public List<String> validarEquipoCompleto() {
        List<String> errores = new ArrayList<>();

        agregarError(errores, validarIdentificacion());
        agregarError(errores, validarDescripcion());
        agregarError(errores, validarUbicacion());
        agregarError(errores, validarFabricante());
        agregarError(errores, validarSerie());
        agregarError(errores, validarFechas());
        agregarError(errores, validarMeses());
        agregarError(errores, validarCosto());
        agregarError(errores, validarEspeciTec());    
        agregarError(errores, validarInfoGarant());       

    return errores;
    }

    
    private void agregarError(List<String> errores, String error) {
        if (error != null) {
            errores.add(error);
        }
    }
    
    public String toString() {
        return identificacion + " - " + descripcion + " - " + tipoEquipo + 
               " - " + fabricante + " - " + serie;
    }
}
