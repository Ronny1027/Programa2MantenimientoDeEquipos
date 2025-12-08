package com.mycompany.programa2mantenimientodeequipos;

import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class ReporteDoblePanel {
    
    private List<Equipos> equipos;
    private List<Fases> fases;
    private List<OrdenesTrabajoPreventivo> ordenesPreventivo;
    private List<OrdenesTrabajoCorrectivo> ordenesCorrectivo;
    private List<Tareas> tareas;
    private List<Fallas> fallas;
    
    public ReporteDoblePanel(List<Equipos> equipos, List<Fases> fases,
                             List<OrdenesTrabajoPreventivo> ordenesPreventivo,
                             List<OrdenesTrabajoCorrectivo> ordenesCorrectivo,
                             List<Tareas> tareas, List<Fallas> fallas) {
        this.equipos = equipos;
        this.fases = fases;
        this.ordenesPreventivo = ordenesPreventivo;
        this.ordenesCorrectivo = ordenesCorrectivo;
        this.tareas = tareas;
        this.fallas = fallas;
    }
    
    public void mostrarReporte() {
        // Ventana de búsqueda de equipo
        JDialog dialogBusqueda = new JDialog((JFrame) null, "Buscar Equipo para Reporte", true);
        dialogBusqueda.setSize(350, 150);
        dialogBusqueda.setLocationRelativeTo(null);
        
        JPanel panelBusqueda = new JPanel();
        panelBusqueda.setLayout(new BoxLayout(panelBusqueda, BoxLayout.Y_AXIS));
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel lblLabel = new JLabel("Identificación del equipo:");
        JTextField txtId = new JTextField(10);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnConsultar = new JButton("Consultar");
        JButton btnCancelar = new JButton("Cancelar");
        
        btnConsultar.addActionListener(e -> {
            String idStr = txtId.getText().trim();
            if (idStr.isEmpty()) {
                JOptionPane.showMessageDialog(dialogBusqueda, "Ingrese una identificación", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                int id = Integer.parseInt(idStr);
                Equipos equipoEncontrado = equipos.stream()
                    .filter(eq -> eq.getIdentificacion() == id)
                    .findFirst()
                    .orElse(null);
                
                if (equipoEncontrado == null) {
                    JOptionPane.showMessageDialog(dialogBusqueda, "Equipo no encontrado", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    dialogBusqueda.dispose();
                    mostrarReporteDoblePanel(equipoEncontrado);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialogBusqueda, "La identificación debe ser un número", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnCancelar.addActionListener(e -> dialogBusqueda.dispose());
        
        panelBotones.add(btnConsultar);
        panelBotones.add(btnCancelar);
        
        panelBusqueda.add(lblLabel);
        panelBusqueda.add(Box.createVerticalStrut(10));
        panelBusqueda.add(txtId);
        panelBusqueda.add(Box.createVerticalGlue());
        panelBusqueda.add(panelBotones);
        
        dialogBusqueda.add(panelBusqueda);
        dialogBusqueda.setVisible(true);
    }
    
    private void mostrarReporteDoblePanel(Equipos equipoSeleccionado) {
        JFrame frame = new JFrame("Reporte de Equipo - " + equipoSeleccionado.getIdentificacion());
        frame.setSize(1200, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Panel superior con título
        JPanel panelTitulo = new JPanel();
        JLabel titulo = new JLabel("Reporte de Equipo: " + equipoSeleccionado.getIdentificacion() + 
                                   " - " + equipoSeleccionado.getDescripcion());
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        panelTitulo.add(titulo);
        panelTitulo.setBackground(new Color(230, 230, 230));
        panelTitulo.setBorder(BorderFactory.createEtchedBorder());
        
        // Panel principal con split
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(400);
        
        // Panel izquierdo: JTree
        DefaultMutableTreeNode raizArbol = construirArbolEquipo(equipoSeleccionado);
        JTree arbol = new JTree(raizArbol);
        arbol.setExpandsSelectedPaths(true);
        JScrollPane scrollArbol = new JScrollPane(arbol);
        
        // Panel derecho: Detalles
        JTextArea areaDetalles = new JTextArea();
        areaDetalles.setEditable(false);
        areaDetalles.setFont(new Font("Monospaced", Font.PLAIN, 11));
        areaDetalles.setLineWrap(true);
        areaDetalles.setWrapStyleWord(true);
        areaDetalles.setBorder(BorderFactory.createTitledBorder("Detalles"));
        
        // Mostrar detalles iniciales del equipo
        areaDetalles.setText(generarDetallesEquipo(equipoSeleccionado));
        
        JScrollPane scrollDetalles = new JScrollPane(areaDetalles);
        
        // Listener para actualizar detalles al seleccionar nodo
        arbol.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode nodo = (DefaultMutableTreeNode) arbol.getLastSelectedPathComponent();
            if (nodo != null) {
                Object userObject = nodo.getUserObject();
                areaDetalles.setText(obtenerDetallesPorNodo(userObject, nodo, equipoSeleccionado));
            }
        });
        
        splitPane.setLeftComponent(scrollArbol);
        splitPane.setRightComponent(scrollDetalles);
        
        // Panel inferior con botón cerrar
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> frame.dispose());
        panelBotones.add(btnCerrar);
        
        frame.add(panelTitulo, BorderLayout.NORTH);
        frame.add(splitPane, BorderLayout.CENTER);
        frame.add(panelBotones, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
    
    private DefaultMutableTreeNode construirArbolEquipo(Equipos equipo) {
        DefaultMutableTreeNode raiz = new DefaultMutableTreeNode(
            String.format("%02d %s", equipo.getIdentificacion(), equipo.getDescripcion())
        );
        
        // Agregar componentes (equipos que tienen este equipo como equipoPrin)
        List<Equipos> componentesEquipo = equipos.stream()
            .filter(e -> e.getEquipoPrin() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (!componentesEquipo.isEmpty()) {
            DefaultMutableTreeNode nodoComponentes = new DefaultMutableTreeNode("COMPONENTES");
            for (Equipos componente : componentesEquipo) {
                nodoComponentes.add(new DefaultMutableTreeNode(
                    String.format("%02d %s", componente.getIdentificacion(), componente.getDescripcion())
                ));
            }
            raiz.add(nodoComponentes);
        }
        
        // Agregar fallas observadas en órdenes correctivas de este equipo
        List<FallasObservadas> fallasObservadasEquipo = new ArrayList<>();
        for (OrdenesTrabajoCorrectivo orden : ordenesCorrectivo) {
            if (orden.getEquipo() != null && orden.getEquipo().getIdentificacion() == equipo.getIdentificacion()) {
                List<FallasObservadas> fallasOrden = orden.getFallasEncontradas();
                if (fallasOrden != null) {
                    fallasObservadasEquipo.addAll(fallasOrden);
                }
            }
        }
        
        if (!fallasObservadasEquipo.isEmpty()) {
            DefaultMutableTreeNode nodoFallas = new DefaultMutableTreeNode("FALLAS OBSERVADAS");
            for (FallasObservadas fo : fallasObservadasEquipo) {
                nodoFallas.add(new DefaultMutableTreeNode(
                    String.format("%02d %s", fo.getFalla().getIdentFalla(), fo.getFalla().getDescFalla())
                ));
            }
            raiz.add(nodoFallas);
        }
        
        // Agregar mantenimiento preventivo
        List<Fases> fasesEquipo = fases.stream()
            .filter(f -> f.getEquipo() != null && f.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (!fasesEquipo.isEmpty()) {
            DefaultMutableTreeNode nodoPreventivo = new DefaultMutableTreeNode("MANTENIMIENTO PREVENTIVO");
            for (Fases fase : fasesEquipo) {
                DefaultMutableTreeNode nodoFase = new DefaultMutableTreeNode(
                    String.format("Fase %d: %s", fase.getNumFase(), fase.getTipoFrecuencia())
                );
                
                // Órdenes preventivas de esta fase
                List<OrdenesTrabajoPreventivo> ordenesDelPhase = ordenesPreventivo.stream()
                    .filter(o -> o.getFase() != null && o.getFase().getNumFase() == fase.getNumFase()
                            && o.getEquipo() != null && o.getEquipo().getIdentificacion() == equipo.getIdentificacion())
                    .collect(Collectors.toList());
                
                for (OrdenesTrabajoPreventivo orden : ordenesDelPhase) {
                    nodoFase.add(new DefaultMutableTreeNode(
                        String.format("Orden #%d (%s) - %s", orden.getIdOrden(), orden.getEstado(), 
                                    orden.getFechaProgramada())
                    ));
                }
                
                nodoPreventivo.add(nodoFase);
            }
            raiz.add(nodoPreventivo);
        }
        
        // Agregar mantenimiento correctivo
        List<OrdenesTrabajoCorrectivo> ordenesCorrectivaEquipo = ordenesCorrectivo.stream()
            .filter(o -> o.getEquipo() != null && o.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (!ordenesCorrectivaEquipo.isEmpty()) {
            DefaultMutableTreeNode nodoCorrectivo = new DefaultMutableTreeNode("MANTENIMIENTO CORRECTIVO");
            for (OrdenesTrabajoCorrectivo orden : ordenesCorrectivaEquipo) {
                nodoCorrectivo.add(new DefaultMutableTreeNode(
                    String.format("Orden #%d (%s) - %s", orden.getIdOrden(), orden.getEstado(), 
                                orden.getFechaOrden())
                ));
            }
            raiz.add(nodoCorrectivo);
        }
        
        return raiz;
    }
    
    private String generarDetallesEquipo(Equipos equipo) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Identificación: %02d\n", equipo.getIdentificacion()));
        sb.append(String.format("Descripción: %s\n", equipo.getDescripcion()));
        sb.append(String.format("Tipo: %s\n", equipo.getTipoEquipo()));
        sb.append(String.format("Fabricante: %s\n", equipo.getFabricante()));
        sb.append(String.format("Serie: %s\n", equipo.getSerie()));
        sb.append(String.format("Ubicación: %s\n", equipo.getUbicacion()));
        sb.append(String.format("Fecha de adquisición: %s\n", equipo.getFechaAdqui()));
        sb.append(String.format("Estado: %s\n", equipo.getEstadoEquipo()));
        
        sb.append("\n=====================================\n");
        sb.append("COMPONENTES\n");
        sb.append("=====================================\n");
        
        for (Tareas tarea : tareas) {
            sb.append(String.format("%02d %s\n", tarea.getNumTare(), tarea.getDescripcion()));
        }
        
        // Mantenimiento preventivo
        sb.append("\n=====================================\n");
        sb.append("MANTENIMIENTO PREVENTIVO\n");
        sb.append("=====================================\n");
        
        List<Fases> fasesEquipo = fases.stream()
            .filter(f -> f.getEquipo() != null && f.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (fasesEquipo.isEmpty()) {
            sb.append("Sin fases de mantenimiento preventivo\n");
        } else {
            for (Fases fase : fasesEquipo) {
                sb.append(String.format("\nFase %d: %s\n", fase.getNumFase(), fase.getTipoFrecuencia()));
                sb.append(String.format("  Medidor: %s\n", fase.getMedidor()));
                sb.append(String.format("  Ciclos: %d\n", fase.getCiclos()));
                sb.append(String.format("  Horas de mantenimiento: %.2f\n", fase.getHorasMante()));
                
                List<OrdenesTrabajoPreventivo> ordenesDelPhase = ordenesPreventivo.stream()
                    .filter(o -> o.getFase() != null && o.getFase().getNumFase() == fase.getNumFase())
                    .collect(Collectors.toList());
                
                if (!ordenesDelPhase.isEmpty()) {
                    sb.append("  Órdenes de trabajo:\n");
                    for (OrdenesTrabajoPreventivo orden : ordenesDelPhase) {
                        sb.append(String.format("    - Orden #%d: %s (%s)\n", 
                                    orden.getIdOrden(), orden.getEstado(), orden.getFechaProgramada()));
                    }
                }
            }
        }
        
        // Mantenimiento correctivo
        sb.append("\n=====================================\n");
        sb.append("MANTENIMIENTO CORRECTIVO\n");
        sb.append("=====================================\n");
        
        List<OrdenesTrabajoCorrectivo> ordenesCorrectivaEquipo = ordenesCorrectivo.stream()
            .filter(o -> o.getEquipo() != null && o.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (ordenesCorrectivaEquipo.isEmpty()) {
            sb.append("Sin órdenes de mantenimiento correctivo\n");
        } else {
            for (OrdenesTrabajoCorrectivo orden : ordenesCorrectivaEquipo) {
                sb.append(String.format("Orden #%d: %s\n", orden.getIdOrden(), orden.getEstado()));
                sb.append(String.format("  Fecha de orden: %s\n", orden.getFechaOrden()));
                sb.append(String.format("  Fecha de ejecución: %s\n", orden.getFechaEjecucion()));
            }
        }
        
        return sb.toString();
    }
    
    private String obtenerDetallesPorNodo(Object userObject, DefaultMutableTreeNode nodo, Equipos equipoBase) {
        String texto = userObject.toString();
        
        if (texto.startsWith("COMPONENTES")) {
            return generarDetallesComponentes();
        } else if (texto.startsWith("FALLAS")) {
            return generarDetallesFallasLista();
        } else if (texto.startsWith("MANTENIMIENTO PREVENTIVO")) {
            return generarDetallesPreventivo(equipoBase);
        } else if (texto.startsWith("MANTENIMIENTO CORRECTIVO")) {
            return generarDetallesCorrectivo(equipoBase);
        } else if (texto.startsWith("Fase")) {
            // Extraer número de fase
            String[] partes = texto.split(" ");
            int numFase = Integer.parseInt(partes[1].replaceAll(":", ""));
            return generarDetallesFase(numFase);
        } else if (texto.startsWith("Orden #")) {
            // Orden preventiva o correctiva
            return generarDetallesOrdenCompleta(texto);
        } else if (texto.matches("^\\d{2} .*")) {
            // Es un componente, falla o equipo componente (formato: "NN Descripción")
            String numeroStr = texto.split(" ")[0];
            int numero = Integer.parseInt(numeroStr);
            
            // Buscar si es un equipo componente (subordinado)
            for (Equipos equipo : equipos) {
                if (equipo.getIdentificacion() == numero && equipo.getEquipoPrin() == equipoBase.getIdentificacion()) {
                    return generarDetallesEquipo(equipo);
                }
            }
            
            // Buscar si es componente (tarea)
            for (Tareas tarea : tareas) {
                if (tarea.getNumTare() == numero) {
                    return generarDetallesComponenteIndividual(tarea);
                }
            }
            
            // Buscar si es falla
            for (Fallas falla : fallas) {
                if (falla.getIdentFalla() == numero) {
                    return generarDetallesFallaIndividual(falla);
                }
            }
        }
        
        return generarDetallesEquipo(equipoBase);
    }
    
    private String generarDetallesComponentes() {
        StringBuilder sb = new StringBuilder();
        sb.append("COMPONENTES DEL EQUIPO\n");
        sb.append("=====================================\n");
        sb.append("Los componentes son las partes físicas que\n");
        sb.append("conforman el equipo:\n\n");
        for (Tareas tarea : tareas) {
            sb.append(String.format("%02d %s\n", tarea.getNumTare(), tarea.getDescripcion()));
        }
        return sb.toString();
    }
    
    private String generarDetallesFallasLista() {
        StringBuilder sb = new StringBuilder();
        sb.append("FALLAS CONOCIDAS\n");
        sb.append("=====================================\n");
        sb.append("Las fallas son defectos o problemas que\n");
        sb.append("pueden ocurrir en el equipo:\n\n");
        if (fallas.isEmpty()) {
            sb.append("Sin fallas registradas\n");
        } else {
            for (Fallas falla : fallas) {
                sb.append(String.format("%02d %s\n", falla.getIdentFalla(), falla.getDescFalla()));
            }
        }
        return sb.toString();
    }
    
    private String generarDetallesPreventivo(Equipos equipo) {
        StringBuilder sb = new StringBuilder();
        sb.append("MANTENIMIENTO PREVENTIVO\n");
        sb.append("=====================================\n");
        
        List<Fases> fasesEquipo = fases.stream()
            .filter(f -> f.getEquipo() != null && f.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        for (Fases fase : fasesEquipo) {
            sb.append(String.format("Fase %d: %s\n", fase.getNumFase(), fase.getTipoFrecuencia()));
            sb.append(String.format("  Medidor: %s\n", fase.getMedidor()));
            sb.append(String.format("  Ciclos: %d\n", fase.getCiclos()));
            
            List<OrdenesTrabajoPreventivo> ordenes = ordenesPreventivo.stream()
                .filter(o -> o.getFase() != null && o.getFase().getNumFase() == fase.getNumFase())
                .collect(Collectors.toList());
            
            if (!ordenes.isEmpty()) {
                sb.append("  Órdenes: ");
                sb.append(ordenes.stream()
                    .map(o -> String.format("#%d (%s)", o.getIdOrden(), o.getFechaProgramada()))
                    .collect(Collectors.joining(", ")));
                sb.append("\n");
            }
        }
        
        return sb.toString();
    }
    
    private String generarDetallesCorrectivo(Equipos equipo) {
        StringBuilder sb = new StringBuilder();
        sb.append("MANTENIMIENTO CORRECTIVO\n");
        sb.append("=====================================\n");
        
        List<OrdenesTrabajoCorrectivo> ordenes = ordenesCorrectivo.stream()
            .filter(o -> o.getEquipo() != null && o.getEquipo().getIdentificacion() == equipo.getIdentificacion())
            .collect(Collectors.toList());
        
        if (ordenes.isEmpty()) {
            sb.append("Sin órdenes de mantenimiento correctivo\n");
        } else {
            for (OrdenesTrabajoCorrectivo orden : ordenes) {
                sb.append(String.format("Orden #%d\n", orden.getIdOrden()));
                sb.append(String.format("  Estado: %s\n", orden.getEstado()));
                sb.append(String.format("  Fecha: %s\n", orden.getFechaOrden()));
            }
        }
        
        return sb.toString();
    }
    
    private String generarDetallesFase(int numFase) {
        StringBuilder sb = new StringBuilder();
        
        Fases fase = fases.stream()
            .filter(f -> f.getNumFase() == numFase)
            .findFirst()
            .orElse(null);
        
        if (fase != null) {
            sb.append(String.format("FASE %d\n", numFase));
            sb.append("=====================================\n");
            sb.append(String.format("Tipo de Frecuencia: %s\n", fase.getTipoFrecuencia()));
            sb.append(String.format("Medidor: %s\n", fase.getMedidor()));
            sb.append(String.format("Ciclos: %d\n", fase.getCiclos()));
            sb.append(String.format("Horas de Mantenimiento: %.2f\n", fase.getHorasMante()));
            
            List<OrdenesTrabajoPreventivo> ordenes = ordenesPreventivo.stream()
                .filter(o -> o.getFase() != null && o.getFase().getNumFase() == numFase)
                .collect(Collectors.toList());
            
            sb.append("\nÓRDENES ASOCIADAS:\n");
            if (ordenes.isEmpty()) {
                sb.append("Sin órdenes\n");
            } else {
                for (OrdenesTrabajoPreventivo orden : ordenes) {
                    sb.append(String.format("  Orden #%d - %s (%s)\n", 
                                orden.getIdOrden(), orden.getEstado(), orden.getFechaProgramada()));
                }
            }
        }
        
        return sb.toString();
    }
    
    private String generarDetallesComponenteIndividual(Tareas componente) {
        StringBuilder sb = new StringBuilder();
        sb.append("DETALLES DEL COMPONENTE\n");
        sb.append("=====================================\n");
        sb.append(String.format("ID: %02d\n", componente.getNumTare()));
        sb.append(String.format("Descripción: %s\n", componente.getDescripcion()));
        
        sb.append("\n--- INFORMACIÓN DEL COMPONENTE ---\n");
        sb.append("Este componente es una parte física del equipo\n");
        sb.append("que requiere mantenimiento periódico.\n");
        
        // Buscar fases que incluyen este componente
        sb.append("\n--- FASES DE MANTENIMIENTO QUE AFECTAN ESTE COMPONENTE ---\n");
        List<Fases> fasesDelComponente = fases.stream()
            .filter(f -> f.getEquipo() != null)
            .collect(Collectors.toList());
        
        if (fasesDelComponente.isEmpty()) {
            sb.append("No hay fases de mantenimiento asignadas\n");
        } else {
            for (Fases fase : fasesDelComponente) {
                sb.append(String.format("Fase %d: %s\n", fase.getNumFase(), fase.getTipoFrecuencia()));
                sb.append(String.format("  Medidor: %s\n", fase.getMedidor()));
                sb.append(String.format("  Ciclos: %d\n", fase.getCiclos()));
                sb.append(String.format("  Horas de mantenimiento: %.2f\n", fase.getHorasMante()));
            }
        }
        
        sb.append("\n--- ÓRDENES PREVENTIVAS PARA ESTE COMPONENTE ---\n");
        List<OrdenesTrabajoPreventivo> ordenesPreventivas = ordenesPreventivo.stream()
            .filter(o -> o.getFase() != null && o.getFase().getEquipo() != null)
            .collect(Collectors.toList());
        
        if (ordenesPreventivas.isEmpty()) {
            sb.append("Sin órdenes preventivas registradas\n");
        } else {
            for (OrdenesTrabajoPreventivo orden : ordenesPreventivas) {
                sb.append(String.format("Orden #%d\n", orden.getIdOrden()));
                sb.append(String.format("  Estado: %s\n", orden.getEstado()));
                sb.append(String.format("  Fecha Programada: %s\n", orden.getFechaProgramada()));
                sb.append(String.format("  Horas de Trabajo: %.2f\n", orden.getHorasTrabajo()));
                sb.append(String.format("  Costo Mano de Obra: $%.2f\n", orden.getCostoManoObra()));
                sb.append(String.format("  Costo Materiales: $%.2f\n", orden.getCostoMateriales()));
            }
        }
        
        return sb.toString();
    }
    
    private String generarDetallesFallaIndividual(Fallas falla) {
        StringBuilder sb = new StringBuilder();
        sb.append("DETALLES DE LA FALLA\n");
        sb.append("=====================================\n");
        sb.append(String.format("ID: %02d\n", falla.getIdentFalla()));
        sb.append(String.format("Descripción: %s\n", falla.getDescFalla()));
        
        sb.append("\n--- INFORMACIÓN DE LA FALLA ---\n");
        sb.append("Esta es una falla conocida del equipo que puede\n");
        sb.append("ocurrir durante el funcionamiento.\n");
        sb.append("Requiere mantenimiento correctivo para repararse.\n");
        
        sb.append("\n--- ÓRDENES CORRECTIVAS POR ESTA FALLA ---\n");
        List<OrdenesTrabajoCorrectivo> ordenesCorrectivas = ordenesCorrectivo.stream()
            .filter(o -> o.getEquipo() != null && o.getListaFallas() != null)
            .collect(Collectors.toList());
        
        if (ordenesCorrectivas.isEmpty()) {
            sb.append("Sin órdenes correctivas por esta falla\n");
        } else {
            int contador = 0;
            for (OrdenesTrabajoCorrectivo orden : ordenesCorrectivas) {
                sb.append(String.format("Orden #%d\n", orden.getIdOrden()));
                sb.append(String.format("  Estado: %s\n", orden.getEstado()));
                sb.append(String.format("  Fecha de Orden: %s\n", orden.getFechaOrden()));
                sb.append(String.format("  Fecha de Ejecución: %s\n", orden.getFechaEjecucion()));
                sb.append(String.format("  Horas de Trabajo: %.2f\n", orden.getHorasTrabajo()));
                sb.append(String.format("  Costo Mano de Obra: $%.2f\n", orden.getCostoManoObra()));
                sb.append(String.format("  Costo Materiales: $%.2f\n", orden.getCostoMateriales()));
                sb.append(String.format("  Observaciones: %s\n", orden.getObservaciones()));
                sb.append("\n");
                contador++;
            }
            sb.append(String.format("Total de órdenes por esta falla: %d\n", contador));
        }
        
        return sb.toString();
    }
    
    private String generarDetallesOrdenCompleta(String textoOrden) {
        StringBuilder sb = new StringBuilder();
        sb.append("DETALLES DE LA ORDEN DE TRABAJO\n");
        sb.append("=====================================\n");
        
        // Extraer ID de la orden del texto (formato: "Orden #XXX (ESTADO) - FECHA")
        try {
            // Ejemplo: "Orden #1 (TERMINADA) - 2025-01-15"
            // Usar regex para extraer el número más confiablemente
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("#(\\d+)");
            java.util.regex.Matcher matcher = pattern.matcher(textoOrden);
            
            if (!matcher.find()) {
                sb.append("No se pudo extraer el ID de la orden del texto: ").append(textoOrden).append("\n");
                return sb.toString();
            }
            
            int idOrden = Integer.parseInt(matcher.group(1));
            
            // Buscar en órdenes preventivas
            for (OrdenesTrabajoPreventivo orden : ordenesPreventivo) {
                if (orden.getIdOrden() == idOrden) {
                    return generarDetallesOrdenPreventiva(orden);
                }
            }
            
            // Buscar en órdenes correctivas
            for (OrdenesTrabajoCorrectivo orden : ordenesCorrectivo) {
                if (orden.getIdOrden() == idOrden) {
                    return generarDetallesOrdenCorrectiva(orden);
                }
            }
            
            sb.append("Orden no encontrada con ID: ").append(idOrden).append("\n");
        } catch (Exception e) {
            sb.append("Error al procesar los detalles de la orden: ").append(e.getMessage()).append("\n");
            sb.append("Texto recibido: ").append(textoOrden).append("\n");
            e.printStackTrace();
        }
        
        return sb.toString();
    }
    
    private String generarDetallesOrdenPreventiva(OrdenesTrabajoPreventivo orden) {
        StringBuilder sb = new StringBuilder();
        sb.append("ORDEN DE MANTENIMIENTO PREVENTIVO\n");
        sb.append("=====================================\n");
        sb.append(String.format("ID de Orden: %d\n", orden.getIdOrden()));
        sb.append(String.format("Estado: %s\n", orden.getEstado()));
        
        sb.append("\n--- INFORMACIÓN DE FECHAS ---\n");
        sb.append(String.format("Fecha Programada: %s\n", orden.getFechaProgramada()));
        sb.append(String.format("Fecha de Inicio: %s\n", orden.getFechaInicio()));
        sb.append(String.format("Fecha de Finalización: %s\n", orden.getFechaFinalizacion()));
        
        sb.append("\n--- INFORMACIÓN OPERATIVA ---\n");
        sb.append(String.format("Fase Asociada: %s\n", 
            orden.getFase() != null ? orden.getFase().getNumFase() : "Sin fase"));
        sb.append(String.format("Horas de Trabajo: %.2f\n", orden.getHorasTrabajo()));
        sb.append(String.format("Costo Mano de Obra: $%.2f\n", orden.getCostoManoObra()));
        sb.append(String.format("Costo Materiales: $%.2f\n", orden.getCostoMateriales()));
        sb.append(String.format("Costo Total: $%.2f\n", 
            orden.getCostoManoObra() + orden.getCostoMateriales()));
        
        sb.append("\n--- OBSERVACIONES ---\n");
        sb.append(String.format("%s\n", orden.getObservaciones() != null ? 
            orden.getObservaciones() : "Sin observaciones"));
        
        return sb.toString();
    }
    
    private String generarDetallesOrdenCorrectiva(OrdenesTrabajoCorrectivo orden) {
        StringBuilder sb = new StringBuilder();
        sb.append("ORDEN DE MANTENIMIENTO CORRECTIVO\n");
        sb.append("=====================================\n");
        sb.append(String.format("ID de Orden: %d\n", orden.getIdOrden()));
        sb.append(String.format("Estado: %s\n", orden.getEstado()));
        
        sb.append("\n--- INFORMACIÓN DE FECHAS ---\n");
        sb.append(String.format("Fecha de Orden: %s\n", orden.getFechaOrden()));
        sb.append(String.format("Fecha de Ejecución: %s\n", orden.getFechaEjecucion()));
        sb.append(String.format("Fecha de Inicio: %s\n", orden.getFechaInicio()));
        sb.append(String.format("Fecha de Finalización: %s\n", orden.getFechaFinalizacion()));
        
        sb.append("\n--- FALLAS REPORTADAS ---\n");
        if (orden.getListaFallas() != null && !orden.getListaFallas().isEmpty()) {
            for (FallasObservadas fallaObservada : orden.getListaFallas()) {
                sb.append(String.format("- %s\n", fallaObservada.getFalla().getDescFalla()));
            }
        } else {
            sb.append("Sin fallas registradas\n");
        }
        
        sb.append("\n--- FALLAS ENCONTRADAS EN EJECUCIÓN ---\n");
        if (orden.getFallasEncontradas() != null && !orden.getFallasEncontradas().isEmpty()) {
            for (FallasObservadas fallaObservada : orden.getFallasEncontradas()) {
                sb.append(String.format("- %s\n", fallaObservada.getFalla().getDescFalla()));
                if (fallaObservada.getCausas() != null && !fallaObservada.getCausas().isEmpty()) {
                    sb.append(String.format("  Causas: %s\n", fallaObservada.getCausas()));
                }
                if (fallaObservada.getAccionesTomadas() != null && !fallaObservada.getAccionesTomadas().isEmpty()) {
                    sb.append(String.format("  Acciones: %s\n", fallaObservada.getAccionesTomadas()));
                }
            }
        } else {
            sb.append("Sin fallas encontradas\n");
        }
        
        sb.append("\n--- INFORMACIÓN OPERATIVA ---\n");
        sb.append(String.format("Horas de Trabajo: %.2f\n", orden.getHorasTrabajo()));
        sb.append(String.format("Costo Mano de Obra: $%.2f\n", orden.getCostoManoObra()));
        sb.append(String.format("Costo Materiales: $%.2f\n", orden.getCostoMateriales()));
        sb.append(String.format("Costo Total: $%.2f\n", 
            orden.getCostoManoObra() + orden.getCostoMateriales()));
        
        sb.append("\n--- OBSERVACIONES ---\n");
        sb.append(String.format("Observaciones Iniciales: %s\n", 
            orden.getObservaciones() != null ? orden.getObservaciones() : "Sin observaciones"));
        sb.append(String.format("Observaciones Finales: %s\n", 
            orden.getObservacionesFinales() != null ? orden.getObservacionesFinales() : "Sin observaciones"));
        
        return sb.toString();
    }
}

