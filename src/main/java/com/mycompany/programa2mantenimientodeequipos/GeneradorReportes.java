package com.mycompany.programa2mantenimientodeequipos;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GeneradorReportes {
    
    // Constantes para formato
    private static final float MARGEN_IZQUIERDO = 30;
    private static final float MARGEN_DERECHO = 30;
    private static final float MARGEN_SUPERIOR = 50;
    private static final float MARGEN_INFERIOR = 30;
    private static final float ANCHO_PAGINA = PDRectangle.LETTER.getWidth();
    private static final float ALTO_PAGINA = PDRectangle.LETTER.getHeight();
    
    private PDDocument documento;
    private PDPage paginaActual;
    private PDPageContentStream contenidoActual;
    private float posicionY;
    
    // ==================== REPORTE DE INVENTARIO ====================
    
    public void generarReporteInventario(String rutaSalida, List<Equipos> equipos, 
                                         int opcion, List<Tareas> tareas) throws IOException {
        documento = new PDDocument();
        agregarPagina();
        
        escribirTitulo("REPORTE DE INVENTARIO DE EQUIPOS");
        espacios(2);
        
        switch (opcion) {
            case 1 -> {
                // Un equipo sin componentes
                if (!equipos.isEmpty()) {
                    escribirEquipoSinComponentes(equipos.get(0));
                }
            }
            case 2 -> {
                // Un equipo con componentes
                if (!equipos.isEmpty()) {
                    escribirEquipoConComponentes(equipos.get(0), tareas);
                }
            }
            case 3 -> {
                // Todos los equipos con componentes
                for (Equipos equipo : equipos) {
                    escribirEquipoConComponentes(equipo, tareas);
                    espacios(1);
                }
            }
        }
        
        cerrarDocumento(rutaSalida);
    }
    
    private void escribirEquipoSinComponentes(Equipos equipo) throws IOException {
        escribirLinea("Identificación: " + equipo.getIdentificacion());
        escribirLinea("Descripción: " + equipo.getDescripcion());
        escribirLinea("Tipo: " + equipo.getTipoEquipo());
        escribirLinea("Fabricante: " + equipo.getFabricante());
        escribirLinea("Serie: " + equipo.getSerie());
        escribirLinea("Ubicación: " + equipo.getUbicacion());
        escribirLinea("Fecha de adquisición: " + equipo.getFechaAdqui());
        espacios(1);
    }
    
    private void escribirEquipoConComponentes(Equipos equipo, List<Tareas> tareas) throws IOException {
        escribirLinea("Identificación: " + equipo.getIdentificacion());
        escribirLinea("Descripción: " + equipo.getDescripcion());
        escribirLinea("Tipo: " + equipo.getTipoEquipo());
        escribirLinea("Fabricante: " + equipo.getFabricante());
        escribirLinea("Serie: " + equipo.getSerie());
        escribirLinea("Ubicación: " + equipo.getUbicacion());
        escribirLinea("Fecha de adquisición: " + equipo.getFechaAdqui());
        
        // Escribir tareas del sistema
        if (!tareas.isEmpty()) {
            espacios(1);
            escribirLinea("TAREAS DEL SISTEMA:");
            for (Tareas tarea : tareas) {
                escribirLinea("  - " + tarea.getDescripcion());
            }
        }
        espacios(1);
    }
    
    // ==================== REPORTE DE OPERACIONES DE MANTENIMIENTO ====================
    
    public void generarReporteOperacionesMantenimiento(String rutaSalida, List<Equipos> equipos,
                                                       List<Tareas> tareas, List<Fases> fases,
                                                       List<OrdenesTrabajoPreventivo> ordenesPreventivo,
                                                       List<OrdenesTrabajoCorrectivo> ordenesCorrectivo,
                                                       int opcion) throws IOException {
        documento = new PDDocument();
        agregarPagina();
        
        escribirTitulo("REPORTE DE OPERACIONES DE MANTENIMIENTO");
        espacios(2);
        
        switch (opcion) {
            case 1 -> {
                // Un equipo sin componentes
                if (!equipos.isEmpty()) {
                    escribirDetalleOperacionesEquipo(equipos.get(0), fases, ordenesPreventivo, 
                                                     ordenesCorrectivo, false, tareas);
                }
            }
            case 2 -> {
                // Un equipo con componentes
                if (!equipos.isEmpty()) {
                    escribirDetalleOperacionesEquipo(equipos.get(0), fases, ordenesPreventivo, 
                                                     ordenesCorrectivo, true, tareas);
                }
            }
            case 3 -> {
                // Todos los equipos con componentes
                for (Equipos equipo : equipos) {
                    escribirDetalleOperacionesEquipo(equipo, fases, ordenesPreventivo, 
                                                     ordenesCorrectivo, true, tareas);
                    espacios(1);
                }
            }
        }
        
        cerrarDocumento(rutaSalida);
    }
    
    private void escribirDetalleOperacionesEquipo(Equipos equipo, List<Fases> fases,
                                                  List<OrdenesTrabajoPreventivo> ordenesPreventivo,
                                                  List<OrdenesTrabajoCorrectivo> ordenesCorrectivo,
                                                  boolean conComponentes, List<Tareas> tareas) throws IOException {
        escribirLinea("EQUIPO: " + equipo.getDescripcion() + " (ID: " + equipo.getIdentificacion() + ")");
        espacios(1);
        
        // Componentes si aplica
        if (conComponentes && !tareas.isEmpty()) {
            escribirLinea("Tareas del Sistema:");
            for (Tareas tarea : tareas) {
                escribirLinea("  - " + tarea.getDescripcion());
            }
            espacios(1);
        }
        
        // Programa de mantenimiento (fases)
        List<Fases> fasesEquipo = fases.stream()
            .filter(f -> f.getEquipo() != null && f.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (!fasesEquipo.isEmpty()) {
            escribirLinea("Programa de Mantenimiento:");
            for (Fases fase : fasesEquipo) {
                escribirLinea("  Fase: " + fase.getNumFase() + " - " + fase.getTipoFrecuencia());
                escribirLinea("    Horas de mantenimiento: " + fase.getHorasMante());
                espacios(0.5f);
            }
            espacios(1);
        }
        
        // Órdenes de mantenimiento preventivo
        List<OrdenesTrabajoPreventivo> ordenesPreveEquipo = ordenesPreventivo.stream()
            .filter(o -> o.getEquipo() != null && o.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (!ordenesPreveEquipo.isEmpty()) {
            escribirLinea("Órdenes de Mantenimiento Preventivo:");
            for (OrdenesTrabajoPreventivo orden : ordenesPreveEquipo) {
                escribirDetalleOrdenPreventivo(orden);
            }
            espacios(1);
        }
        
        // Órdenes de mantenimiento correctivo
        List<OrdenesTrabajoCorrectivo> ordenesCorrecEquipo = ordenesCorrectivo.stream()
            .filter(o -> o.getEquipo() != null && o.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (!ordenesCorrecEquipo.isEmpty()) {
            escribirLinea("Órdenes de Mantenimiento Correctivo:");
            for (OrdenesTrabajoCorrectivo orden : ordenesCorrecEquipo) {
                escribirDetalleOrdenCorrectivo(orden);
            }
            espacios(1);
        }
    }
    
    private void escribirDetalleOrdenPreventivo(OrdenesTrabajoPreventivo orden) throws IOException {
        escribirLinea("  Orden #" + orden.getIdOrden() + " - Estado: " + orden.getEstado());
        escribirLinea("    Fecha programada: " + orden.getFechaProgramada());
        escribirLinea("    Fecha inicio: " + orden.getFechaInicio());
        escribirLinea("    Fecha finalización: " + orden.getFechaFinalizacion());
        escribirLinea("    Horas: " + orden.getHorasTrabajo());
        escribirLinea("    Costo mano de obra: " + orden.getCostoManoObra());
        escribirLinea("    Costo materiales: " + orden.getCostoMateriales());
        escribirLinea("    Observaciones: " + orden.getObservaciones());
        
        List<FallasObservadas> fallas = orden.getFallasObservadas();
        if (fallas != null && !fallas.isEmpty()) {
            escribirLinea("    Fallas reportadas: " + fallas.size());
            for (FallasObservadas falla : fallas) {
                escribirLinea("      - " + falla.getFalla().getDescFalla());
                escribirLinea("        Causas: " + falla.getCausas());
                escribirLinea("        Acciones: " + falla.getAccionesTomadas());
            }
        }
        espacios(0.5f);
    }
    
    private void escribirDetalleOrdenCorrectivo(OrdenesTrabajoCorrectivo orden) throws IOException {
        escribirLinea("  Orden #" + orden.getIdOrden() + " - Estado: " + orden.getEstado());
        escribirLinea("    Fecha orden: " + orden.getFechaOrden());
        escribirLinea("    Fecha ejecución: " + orden.getFechaEjecucion());
        escribirLinea("    Fecha inicio: " + orden.getFechaInicio());
        escribirLinea("    Fecha finalización: " + orden.getFechaFinalizacion());
        escribirLinea("    Horas: " + orden.getHorasTrabajo());
        escribirLinea("    Costo mano de obra: " + orden.getCostoManoObra());
        escribirLinea("    Costo materiales: " + orden.getCostoMateriales());
        escribirLinea("    Observaciones: " + orden.getObservaciones());
        escribirLinea("    Observaciones finales: " + orden.getObservacionesFinales());
        
        List<FallasObservadas> fallasReportadas = orden.getListaFallas();
        if (fallasReportadas != null && !fallasReportadas.isEmpty()) {
            escribirLinea("    Fallas reportadas: " + fallasReportadas.size());
            for (FallasObservadas falla : fallasReportadas) {
                escribirLinea("      - " + falla.getFalla().getDescFalla());
                escribirLinea("        Causas: " + falla.getCausas());
                escribirLinea("        Acciones: " + falla.getAccionesTomadas());
            }
        }
        
        List<FallasObservadas> fallasEncontradas = orden.getFallasEncontradas();
        if (fallasEncontradas != null && !fallasEncontradas.isEmpty()) {
            escribirLinea("    Fallas encontradas: " + fallasEncontradas.size());
            for (FallasObservadas falla : fallasEncontradas) {
                escribirLinea("      - " + falla.getFalla().getDescFalla());
                escribirLinea("        Causas: " + falla.getCausas());
                escribirLinea("        Acciones: " + falla.getAccionesTomadas());
            }
        }
        
        if (orden.getFechaCancelacion() != null) {
            escribirLinea("    Fecha cancelación: " + orden.getFechaCancelacion());
            escribirLinea("    Motivo cancelación: " + orden.getMotivoCancelacion());
        }
        espacios(0.5f);
    }
    
    // ==================== REPORTE DE ÓRDENES DE TRABAJO ====================
    
    public void generarReporteOrdenesTrabajo(String rutaSalida,
                                            List<OrdenesTrabajoPreventivo> ordenesPreventivo,
                                            List<OrdenesTrabajoCorrectivo> ordenesCorrectivo,
                                            int estadoOpcion, int tipoOpcion,
                                            LocalDate fechaDesde, LocalDate fechaHasta) throws IOException {
        documento = new PDDocument();
        agregarPagina();
        
        escribirTitulo("REPORTE DE ÓRDENES DE TRABAJO");
        espacios(1);
        escribirLinea("Período: " + fechaDesde + " a " + fechaHasta);
        espacios(2);
        
        // Recopilar todas las órdenes según filtros
        List<Object> ordenesFiltradas = new ArrayList<>();
        
        if (tipoOpcion == 1 || tipoOpcion == 3) {
            // Incluir preventivo
            for (OrdenesTrabajoPreventivo orden : ordenesPreventivo) {
                if (cumpleCriterioEstado(orden.getEstado(), estadoOpcion) &&
                    cumpleRangoFechas(orden.getFechaProgramada(), fechaDesde, fechaHasta)) {
                    ordenesFiltradas.add(orden);
                }
            }
        }
        
        if (tipoOpcion == 2 || tipoOpcion == 3) {
            // Incluir correctivo
            for (OrdenesTrabajoCorrectivo orden : ordenesCorrectivo) {
                if (cumpleCriterioEstado(orden.getEstado(), estadoOpcion) &&
                    cumpleRangoFechas(orden.getFechaOrden(), fechaDesde, fechaHasta)) {
                    ordenesFiltradas.add(orden);
                }
            }
        }
        
        // Ordenar por fecha
        ordenesFiltradas.sort((o1, o2) -> {
            LocalDate f1 = (o1 instanceof OrdenesTrabajoPreventivo) ? 
                ((OrdenesTrabajoPreventivo)o1).getFechaProgramada() : 
                ((OrdenesTrabajoCorrectivo)o1).getFechaOrden();
            LocalDate f2 = (o2 instanceof OrdenesTrabajoPreventivo) ? 
                ((OrdenesTrabajoPreventivo)o2).getFechaProgramada() : 
                ((OrdenesTrabajoCorrectivo)o2).getFechaOrden();
            return f1.compareTo(f2);
        });
        
        // Agrupar por fecha
        LocalDate fechaActual = null;
        for (Object orden : ordenesFiltradas) {
            LocalDate fechaOrden = (orden instanceof OrdenesTrabajoPreventivo) ?
                ((OrdenesTrabajoPreventivo)orden).getFechaProgramada() :
                ((OrdenesTrabajoCorrectivo)orden).getFechaOrden();
            
            if (fechaActual == null || !fechaOrden.equals(fechaActual)) {
                fechaActual = fechaOrden;
                espacios(1);
                escribirLinea("Fecha: " + fechaActual);
                espacios(0.5f);
            }
            
            if (orden instanceof OrdenesTrabajoPreventivo) {
                escribirDetalleOrdenPreventivo((OrdenesTrabajoPreventivo) orden);
            } else {
                escribirDetalleOrdenCorrectivo((OrdenesTrabajoCorrectivo) orden);
            }
        }
        
        cerrarDocumento(rutaSalida);
    }
    
    private boolean cumpleCriterioEstado(String estado, int opcion) {
        return switch (opcion) {
            case 1 -> estado.equals("PENDIENTE");
            case 2 -> estado.equals("TERMINADA");
            case 3 -> estado.equals("CANCELADA");
            case 4 -> true; // Todas
            default -> false;
        };
    }
    
    private boolean cumpleRangoFechas(LocalDate fecha, LocalDate desde, LocalDate hasta) {
        return (fecha.isEqual(desde) || fecha.isAfter(desde)) &&
               (fecha.isEqual(hasta) || fecha.isBefore(hasta));
    }
    
    // ==================== MÉTODOS AUXILIARES ====================
    
    private void agregarPagina() throws IOException {
        paginaActual = new PDPage();
        documento.addPage(paginaActual);
        contenidoActual = new PDPageContentStream(documento, paginaActual);
        posicionY = ALTO_PAGINA - MARGEN_SUPERIOR;
    }
    
    private void escribirTitulo(String texto) throws IOException {
        escribirLinea(texto, 14);
        espacios(0.5f);
    }
    
    private void escribirLinea(String texto) throws IOException {
        escribirLinea(texto, 10);
    }
    
    private void escribirLinea(String texto, float tamanio) throws IOException {
        // Verificar si necesita nueva página
        if (posicionY < MARGEN_INFERIOR) {
            contenidoActual.close();
            agregarPagina();
        }
        
        contenidoActual.beginText();
        PDFont font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        contenidoActual.setFont(font, tamanio);
        contenidoActual.newLineAtOffset(MARGEN_IZQUIERDO, posicionY);
        contenidoActual.showText(texto);
        contenidoActual.endText();
        posicionY -= tamanio + 2;
    }
    
    private void espacios(float cantidad) throws IOException {
        posicionY -= cantidad * 12;
    }
    
    private void cerrarDocumento(String rutaSalida) throws IOException {
        contenidoActual.close();
        documento.save(rutaSalida);
        documento.close();
    }
}
