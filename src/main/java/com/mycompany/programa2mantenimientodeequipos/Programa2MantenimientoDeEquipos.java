/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2mantenimientodeequipos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;


/**
 *
 * @author ronni
 */
public class Programa2MantenimientoDeEquipos {
    
    //Listas usadas en el programa
    private final String ARCHIVO_TIPOS = "tipos_equipo.txt";
    private List<Equipos> equipos = new ArrayList<>();
    private List<String> tiposEquipo = new ArrayList<>();
    private List<Tareas> listaTareas = new ArrayList<>();
    private List<Fallas> listaFallas = new ArrayList<>();
    private List<Fases> listaFases = new ArrayList<>();
    private List<OrdenesTrabajoPreventivo> listaOrdenesPreventivo = new ArrayList<>();
    private List<OrdenesTrabajoCorrectivo> listaOrdenesCorrectivo = new ArrayList<>();
    
    private DefaultListModel<Tareas> modeloTareasSeleccionadas;
    private JList<Tareas> listaTareasSeleccionadas;
    private JScrollPane scrollTareas;
    
    private DefaultListModel<FallasObservadas> modeloFallasObservadas;
    private JList<FallasObservadas> listaFallasObservadas;
    private JScrollPane scrollFallasObservadas;
    
    //Apartado de archivos
    /*
    Seccion de equipos. Guardar y cargar
    */
    private void guardarEquipos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("equipos.dat"))) {
            oos.writeObject(equipos);
        } catch (IOException e) {
            System.err.println("Error guardando equipos: " + e.getMessage());
        }
    }

    private void cargarEquipos() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("equipos.dat"))) {
            equipos = (List<Equipos>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de equipos no encontrado, se creará uno nuevo");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error cargando equipos: " + e.getMessage());
        }
    }
    /*
    Seccion de tareas. Guardar y cargar
    */
    private void guardarTareas() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("tareas.dat"))) {
            oos.writeObject(listaTareas);
        } catch (IOException e) {
            System.err.println("Error guardando tareas: " + e.getMessage());
        }
        }

    private void cargarTareas() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("tareas.dat"))) {
            listaTareas = (List<Tareas>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de tareas no encontrado, se creará uno nuevo");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error cargando tareas: " + e.getMessage());
        }
    }
    /*
    Seccion de fallas. Guardar y cargar
    */
    private void guardarFallas() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("fallas.dat"))) {
            oos.writeObject(listaFallas);
        } catch (IOException e) {
            System.err.println("Error guardando fallas: " + e.getMessage());
        }
    }

    private void cargarFallas() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("fallas.dat"))) {
            listaFallas = (List<Fallas>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de fallas no encontrado, se creará uno nuevo");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error cargando fallas: " + e.getMessage());
        }
    }
    /*
    Seccion de fases. Guardar y cargar
    */
    private void guardarFases() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("fases.dat"))) {
            oos.writeObject(listaFases);
        } catch (IOException e) {
            System.err.println("Error guardando fases: " + e.getMessage());
        }
        }

    private void cargarFases() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("fases.dat"))) {
            listaFases = (List<Fases>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de fases no encontrado, se creará uno nuevo");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error cargando fases: " + e.getMessage());
        }
    }
    /*
    Seccion de Ordenes de Mantenimiento Preventivo. Guardar y cargar
    */
    private void guardarOrdenesPreventivo() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("ordenes_preventivo.dat"))) {
            oos.writeObject(listaOrdenesPreventivo);
        } catch (IOException e) {
            System.err.println("Error guardando órdenes preventivo: " + e.getMessage());
        }
    }

    private void cargarOrdenesPreventivo() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("ordenes_preventivo.dat"))) {
            listaOrdenesPreventivo = (List<OrdenesTrabajoPreventivo>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de órdenes preventivo no encontrado, se creará uno nuevo");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error cargando órdenes preventivo: " + e.getMessage());
        }
    }
    
    private void guardarOrdenesCorrectivo() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("ordenes_correctivo.dat"))) {
            oos.writeObject(listaOrdenesCorrectivo);
        } catch (IOException e) {
            System.err.println("Error guardando órdenes correctivo: " + e.getMessage());
        }
    }

    private void cargarOrdenesCorrectivo() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("ordenes_correctivo.dat"))) {
            listaOrdenesCorrectivo = (List<OrdenesTrabajoCorrectivo>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de órdenes correctivo no encontrado, se creará uno nuevo");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error cargando órdenes correctivo: " + e.getMessage());
        }
    }
    
    //Estas dos variables son usadas para obtener el ultimo id de forma que se le pueda
    //asignar un id al siguiente equipo.
    private int ultimoId = 0;
    private final String ARCHIVO_CONTADOR = "ultimo_id.txt";
    /*
    Función para cargar los tipos de equipo del archivo.
    Se encarga simplemente de cargar la información e incluir el tipo de equipo 
    en la lista.
    */
    private void cargarTiposEquipo() {
        tiposEquipo.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_TIPOS))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    tiposEquipo.add(linea.trim());
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error al cargar tipos de equipo: " + e.getMessage());
        }
    }
    /*
    Función para cargar el ultimo ID, este ID estara en un archivo de forma que se pueda
    determinar el proximo ID.
    */
    public  void cargarUltimoId() {
    File archivo = new File(ARCHIVO_CONTADOR);
    
    if (archivo.exists()) {
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea = reader.readLine();
            if (linea != null) {
                ultimoId = Integer.parseInt(linea.trim());
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar el último ID: " + e.getMessage());
            ultimoId = 0; // Empezar desde 0 si hay error
        }
    }
    }
    /*
    Función para poder obtener el proximo id
    Le suma 1 al ID obtenido del archivo, este ID es el ultimo por lo que se avanzara consecutivamente.
    */
    public int obtenerProximoId() {
        return ultimoId + 1;
    }
    /*
    Función que se llama al registrar un equipo
    Si se registra exitosamente entonces se aumenta en 1 el proximo ID.
    */
    public void confirmarIdUtilizado() {
    ultimoId++; //Incrementa el ID para usarlo despues
    guardarUltimoId(); // Se guarda el nuevo ID.
    }
    /*
    Función que guarda el ultimo id basado en el registro que se hizo
    Con esta función el id seguira cambiando.
    */
    private void guardarUltimoId() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_CONTADOR))) {
            writer.println(ultimoId);
        } catch (IOException e) {
            System.err.println("Error al guardar el último ID: " + e.getMessage());
        }
    }
    //Lista de equipos para guardar la información.
    
    /*
    Función para poder seleccionar un valor en el combo box
    Esta función es usada en las funciones de consultar para poder mostrar la opción de cierto 
    combo box elejido.
    */
    private void seleccionarEnComboBox(JComboBox<String> comboBox, String valor) {
    if (valor == null) return;
    
    
    comboBox.setSelectedItem(valor);
    
    
    if (comboBox.getSelectedItem() == null || !comboBox.getSelectedItem().equals(valor)) {
        for (int i = 0; i < comboBox.getItemCount(); i++) {
            if (comboBox.getItemAt(i).equalsIgnoreCase(valor)) {
                comboBox.setSelectedIndex(i);
                break;
            }
        }
    }
    }
    /*
    Función para limpiar los campos, esto se usara en ciertas funciones
    para mejorar el como se ve la interfaz.
    */
    private void limpiarCampos(JTextField txtIdent, JTextField txtDesc, JComboBox<String> comboTipoEquipo,
                              JTextField txtUbi, JTextField txtFabricante, JTextField txtSerie,
                              JTextField txtFechaAdq, JTextField txtFechaPues, JTextField txtMeses,
                              JComboBox<String> comboEstado, JTextField txtCosto, JTextField txtEspeci,  
                              JTextField txtInfoGarant, JTextField txtEquiPrinci) {
    txtIdent.setText("");
    txtDesc.setText("");
    txtUbi.setText("");
    txtFabricante.setText("");
    txtSerie.setText("");
    txtFechaAdq.setText("");
    txtFechaPues.setText("");
    txtMeses.setText("");
    txtCosto.setText("");
    txtEspeci.setText("");
    txtInfoGarant.setText("");
    txtEquiPrinci.setText("");
    comboTipoEquipo.setSelectedIndex(0);
    comboEstado.setSelectedIndex(0);
    }
    private void limpiarCamposTarea(JTextField txtNumTare, JTextField txtDesc){
    txtNumTare.setText("");
    txtDesc.setText("");
    }
    /*
    Función para limpiar los campos de la fase.
    */
    private void limpiarCamposFase(JTextField txtIdent, JTextField txtMediFre,
            JComboBox<String> comboTipoFre,JTextField txtCiclos, JTextField txtPartes, 
            JTextField txtHerra,JTextField txtPerso,JTextField txtHoras){
        
    txtIdent.setText("");
    txtMediFre.setText("");
    txtCiclos.setText("");
    txtPartes.setText("");
    txtHerra.setText("");
    txtPerso.setText("");
    txtHoras.setText("");
    comboTipoFre.setSelectedIndex(0);
    }
    /**
    * Función que valida si un string es un número entero válido.
    */
    private boolean esNumero(String str) {
    if (str == null || str.trim().isEmpty()) {
        return false;
    }
    try {
        Integer.parseInt(str.trim());
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
    }
    /*
    Función para validar si un número es un número decimal.
    */
    private boolean esNumeroDecimal(String str) {
    if (str == null || str.trim().isEmpty()) {
        return false;
    }
    
    String texto = str.trim();
    
    // Validar formato básico antes de intentar parsear
    if (!texto.matches("-?\\d+([,.]\\d+)?")) {
        return false;
    }
    
    try {
        String numeroNormalizado = texto.replace(',', '.');
        Double.parseDouble(numeroNormalizado);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
}
    /*
    Función para validar si la fecha dada es valida.
    */
    private boolean esFechaValida(String fecha) {
    try {
        LocalDate.parse(fecha); // Formato esperado: yyyy-MM-dd
        return true;
    } catch (Exception e) {
        return false;
    }
    }
    /*
    Función para registrar los equipos.
    Hace validaciones adicionales y finalmente guarda genera un nuevo objeto y lo almacena en la lista.
    */
    private void registrarEquipos(JTextField txtIdent, JTextField txtDesc, JComboBox<String> comboTipoEquipo,
                              JTextField txtUbi, JTextField txtFabricante, JTextField txtSerie,
                              JTextField txtFechaAdq, JTextField txtFechaPues, JTextField txtMeses,
                              JComboBox<String> comboEstado, JTextField txtCosto, JTextField txtEspeci,  
                              JTextField txtInfoGarant,JTextField txtEquiPrinci) {
    //Primero se valida que el ID sea correcto.
    int idCorrecto = obtenerProximoId();
    String idIngresado = txtIdent.getText().trim();
    if (!idIngresado.equals(String.valueOf(idCorrecto))) {
        JOptionPane.showMessageDialog(null, 
            "El ID debe ser: " + idCorrecto, 
            "Error de ID", 
            JOptionPane.ERROR_MESSAGE);
        return; 
    }
    //Se obtiene los valores de los combo box
    String tipoEquipo = (String) comboTipoEquipo.getSelectedItem();
    String estado = (String) comboEstado.getSelectedItem();
    //Se verifica que los campos meses y costo esten bien antes de pasarlos a int.
    if (txtMeses.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, 
            "Por favor digite los meses de vida util", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (txtCosto.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, 
            "Por favor digite el costo inicial", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Se valida que los campos sean números.
    if (!esNumero(txtMeses.getText().trim())) {
        JOptionPane.showMessageDialog(null, "Los meses de vida útil deben ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(txtCosto.getText().trim())) {
        JOptionPane.showMessageDialog(null, "El costo inicial debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int ident = Integer.parseInt(txtIdent.getText().trim());
    //Se valida el equipo principal(relacion entre equipos)
    int equipoPrin = 0;//Valor inicial y que tendra si no hay equipos principales.
    String equipoPrinStr = txtEquiPrinci.getText().trim();
    //Si esta vacio no hace falta hacer nada
    if (!equipoPrinStr.isEmpty()) {
        //Se valida que si sea un número
        if (!esNumero(equipoPrinStr)) {
            JOptionPane.showMessageDialog(null, "El equipo princial debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        //Se valida que no sea el mismo ID
        equipoPrin = Integer.parseInt(equipoPrinStr);
        if (equipoPrin == ident) {
                JOptionPane.showMessageDialog(null, 
                    "Un equipo no puede ser principal de sí mismo", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        //Se valida que el ID si este en la lista.
        boolean existeEquipo = false;
        for (Equipos eq : equipos) {
                if (eq.getIdentificacion() == equipoPrin) {
                    existeEquipo= true;
                    break;
                }
            }
        if (!existeEquipo) {
                JOptionPane.showMessageDialog(null, 
                    "No existe un equipo con ID: " + equipoPrin + " para asignar como equipo principal", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
    }

    //Se pasan los strings a int para la clase.
    int meses = Integer.parseInt(txtMeses.getText().trim());
    int costo = Integer.parseInt(txtCosto.getText().trim());
    
    //Paso de text box a date y validación de fechas(formato).
    String fechaAdq = txtFechaAdq.getText().trim();
    String fechaPues = txtFechaPues.getText().trim();
    
    Date fechaAdqui;
    Date fechaPuesta;
    
    try {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        fechaAdqui = sdf.parse(fechaAdq);
        fechaPuesta = sdf.parse(fechaPues);
        }
     
    catch (ParseException e) {
        JOptionPane.showMessageDialog(null, 
            "Formato de fecha inválido. Use dd/MM/yyyy", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        return;
    }

    Equipos nuevoEquipo = new Equipos(
        ident,                          
        txtDesc.getText().trim(),       
        tipoEquipo,                     
        txtUbi.getText().trim(),        
        txtFabricante.getText().trim(), 
        txtSerie.getText().trim(),      
        fechaAdqui,                     
        fechaPuesta,                     
        meses,                          
        estado,                         
        costo,                          
        txtEspeci.getText().trim(),     
        txtInfoGarant.getText().trim(), 
        equipoPrin                             
    );
    //Se hacen las validaciones finales.
    List<String> errores = nuevoEquipo.validarEquipoCompleto();
        if (!errores.isEmpty()) {
            String mensajeError = String.join("\n", errores);
            JOptionPane.showMessageDialog(null, mensajeError);
            return;
        }
    equipos.add(nuevoEquipo);
    guardarEquipos();
    confirmarIdUtilizado();//Como el id se uso entonces este aumenta para el proximo equipo.
    limpiarCampos(txtIdent, txtDesc, comboTipoEquipo, txtUbi, txtFabricante, 
                              txtSerie,txtFechaAdq, txtFechaPues, txtMeses,
                              comboEstado, txtCosto, txtEspeci, txtInfoGarant, txtEquiPrinci);
    }
    /*
    Función para registrar los equipos.
    Hace validaciones adicionales y finalmente guarda genera un nuevo objeto y lo almacena en la lista.
    */
    private void consultarEquipos(JTextField txtIdent, JTextField txtDesc, JComboBox<String> comboTipoEquipo,
                              JTextField txtUbi, JTextField txtFabricante, JTextField txtSerie,
                              JTextField txtFechaAdq, JTextField txtFechaPues, JTextField txtMeses,
                              JComboBox<String> comboEstado, JTextField txtCosto, JTextField txtEspeci,  
                              JTextField txtInfoGarant, JTextField txtEquiPrinci) {
    //Primero validamos que el se haya ingresado un ID
    String idIngresado = txtIdent.getText().trim();
    if (idIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación de equipo","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int ident = Integer.parseInt(txtIdent.getText().trim());
    
    for (Equipos equipo : equipos) {
        if (equipo.getIdentificacion() == ident) {
            // Campos de texto
            txtDesc.setText(equipo.getDescripcion());
            txtUbi.setText(equipo.getUbicacion());
            txtFabricante.setText(equipo.getFabricante());
            txtSerie.setText(equipo.getSerie());
            txtMeses.setText(String.valueOf(equipo.getMesesVida()));
            txtCosto.setText(String.valueOf(equipo.getCostoIni()));
            txtEspeci.setText(equipo.getEspeciTecni());
            txtInfoGarant.setText(equipo.getInfoGaran());
            txtEquiPrinci.setText(String.valueOf(equipo.getEquipoPrin()));
            
            // Fechas (convertir Date a String)
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            if (equipo.getFechaAdqui() != null) {
                txtFechaAdq.setText(sdf.format(equipo.getFechaAdqui()));
            }
            if (equipo.getFechaServi() != null) {
                txtFechaPues.setText(sdf.format(equipo.getFechaServi()));
            }
            // Poner los valores seleccionados en los ComboBox.
            seleccionarEnComboBox(comboTipoEquipo, equipo.getTipoEquipo());
            seleccionarEnComboBox(comboEstado, equipo.getEstadoEquipo());
            
            return;
        }
        
    }
    //Si no hay ningun equipo registrado con esa identificación se devuelve un mensaje.
    JOptionPane.showMessageDialog(null, "No hay ningun equipo registrado con esa identificacion","Error", JOptionPane.ERROR_MESSAGE);
    }
    /*
    Función para modificar la información de un equipo registrado.
    */
    private void modificarEquipos(JTextField txtIdent, JTextField txtDesc, JComboBox<String> comboTipoEquipo,
                              JTextField txtUbi, JTextField txtFabricante, JTextField txtSerie,
                              JTextField txtFechaAdq, JTextField txtFechaPues, JTextField txtMeses,
                              JComboBox<String> comboEstado, JTextField txtCosto, JTextField txtEspeci,  
                              JTextField txtInfoGarant,JTextField txtEquiPrinci) {
    String idIngresado = txtIdent.getText().trim();
    if (idIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación de equipo","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int ident = Integer.parseInt(txtIdent.getText().trim());
    boolean encontrado = false;
    //Primero se eliminan los datos actuales de ese equipo.
    for (Equipos equipo : equipos) {
        if (equipo.getIdentificacion() == ident) {
            equipos.remove(equipo);
            encontrado = true;
            break;
        }
    }
    if(!encontrado){
        JOptionPane.showMessageDialog(null, "No hay ningun equipo registrado con esa identificacion","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }    
    
    //Se obtiene los valores de los combo box
    String tipoEquipo = (String) comboTipoEquipo.getSelectedItem();
    String estado = (String) comboEstado.getSelectedItem();
    //Se verifica que los campos meses y costo esten bien antes de pasarlos a int.
    if (txtMeses.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, 
            "Por favor digite los meses de vida util", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (txtCosto.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, 
            "Por favor digite el costo inicial", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    //Se valida que los campos sean números.
    if (!esNumero(txtMeses.getText().trim())) {
        JOptionPane.showMessageDialog(null, "Los meses de vida útil deben ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(txtCosto.getText().trim())) {
        JOptionPane.showMessageDialog(null, "El costo inicial debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Se pasan los strings a int para la clase.
    int meses = Integer.parseInt(txtMeses.getText().trim());
    int costo = Integer.parseInt(txtCosto.getText().trim());
    
    //Paso de text box a date y validación de fechas(formato).
    String fechaAdq = txtFechaAdq.getText().trim();
    String fechaPues = txtFechaPues.getText().trim();
    
    Date fechaAdqui;
    Date fechaPuesta;
    
    try {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        fechaAdqui = sdf.parse(fechaAdq);
        fechaPuesta = sdf.parse(fechaPues);
        }
     
    catch (ParseException e) {
        JOptionPane.showMessageDialog(null, 
            "Formato de fecha inválido. Use dd/MM/yyyy", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Se valida el equipo principal(relacion entre equipos)
    int equipoPrin = 0;//Valor inicial y que tendra si no hay equipos principales.
    String equipoPrinStr = txtEquiPrinci.getText().trim();
    //Si esta vacio no hace falta hacer nada
    if (!equipoPrinStr.isEmpty()) {
        //Se valida que si sea un número
        if (!esNumero(equipoPrinStr)) {
            JOptionPane.showMessageDialog(null, "El equipo princial debe ser un número válido","Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        //Se valida que no sea el mismo ID
        equipoPrin = Integer.parseInt(equipoPrinStr);
        if (equipoPrin == ident) {
                JOptionPane.showMessageDialog(null, 
                    "Un equipo no puede ser principal de sí mismo", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        //Se valida que el ID si este en la lista.
        boolean existeEquipo = false;
        for (Equipos eq : equipos) {
                if (eq.getIdentificacion() == equipoPrin) {
                    existeEquipo= true;
                    break;
                }
            }
        if (!existeEquipo) {
                JOptionPane.showMessageDialog(null, 
                    "No existe un equipo con ID: " + equipoPrin + " para asignar como equipo principal", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
    }
    Equipos nuevoEquipo = new Equipos(
        ident,                          
        txtDesc.getText().trim(),       
        tipoEquipo,                     
        txtUbi.getText().trim(),        
        txtFabricante.getText().trim(), 
        txtSerie.getText().trim(),      
        fechaAdqui,                     
        fechaPuesta,                     
        meses,                          
        estado,                         
        costo,                          
        txtEspeci.getText().trim(),     
        txtInfoGarant.getText().trim(), 
        equipoPrin                            
    );
    //Se hacen las validaciones finales.
    List<String> errores = nuevoEquipo.validarEquipoCompleto();
        if (!errores.isEmpty()) {
            String mensajeError = String.join("\n", errores);
            JOptionPane.showMessageDialog(null, mensajeError);
            return;
        }
    equipos.add(nuevoEquipo);
    guardarEquipos();
    limpiarCampos(txtIdent, txtDesc, comboTipoEquipo, txtUbi, txtFabricante, 
                              txtSerie,txtFechaAdq, txtFechaPues, txtMeses,
                              comboEstado, txtCosto, txtEspeci, txtInfoGarant,txtEquiPrinci);
    }
    /*
    Función para eliminar la información de un equipo.
    */
    private void eliminarEquipos(JTextField txtIdent, JTextField txtDesc, JComboBox<String> comboTipoEquipo,
                              JTextField txtUbi, JTextField txtFabricante, JTextField txtSerie,
                              JTextField txtFechaAdq, JTextField txtFechaPues, JTextField txtMeses,
                              JComboBox<String> comboEstado, JTextField txtCosto, JTextField txtEspeci,  
                              JTextField txtInfoGarant, JTextField txtEquiPrinci) {
    String idIngresado = txtIdent.getText().trim();
    if (idIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación de equipo","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int ident = Integer.parseInt(txtIdent.getText().trim());
    boolean tieneFases = false;
    for (Fases fase : listaFases) {
        if (fase.getEquipo().getIdentificacion() == ident) {
            tieneFases = true; // Tiene al menos una fase asociada
        }
    }
    if (tieneFases) {
        JOptionPane.showMessageDialog(null, 
            "No se puede eliminar el equipo porque tiene fases de mantenimiento asociadas.\n" +
            "Primero debe eliminar todas las fases del equipo antes de eliminarlo.",
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    for (Equipos equipo : equipos) {
        if (equipo.getIdentificacion() == ident) {
            equipos.remove(equipo);
            guardarEquipos();
            limpiarCampos(txtIdent, txtDesc, comboTipoEquipo, txtUbi, txtFabricante, 
                              txtSerie,txtFechaAdq, txtFechaPues, txtMeses,
                              comboEstado, txtCosto, txtEspeci, txtInfoGarant, txtEquiPrinci);
            return;
        }
    }
    //En caso de que no se encuentre ninguna identificación.
    JOptionPane.showMessageDialog(null, "No hay ningun equipo registrado con esa identificacion","Error", JOptionPane.ERROR_MESSAGE);
    }
    /*
    Función para mostrar la ventana del CRUD de equipos, desde aqui se llaman las operaciones del
    CRUD y ademas se puede mostrar una ventana para asignar equipos a otros equipos.
    */
    private void registroEquipos() {
        
        int proximoId = obtenerProximoId();
        // Crear nueva ventana
        JFrame ventanaEquipos = new JFrame("Registro de equipos");
        ventanaEquipos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaEquipos.setSize(500, 650);
        ventanaEquipos.setLocationRelativeTo(null);
        
        // Se agrega el label de titulo
        JLabel label = new JLabel("Registro de los equipos", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        ventanaEquipos.add(label, BorderLayout.NORTH);
        
        //Se agrega el panel central para poder poner toda la información.
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        
        //Seccion de los labels y textbox de cada elemento del CRUD
        //Identificación
        JLabel label1 = new JLabel("Identificación del equipo");
        label1.setFont(new Font("Arial", Font.BOLD, 14));
        label1.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda

        JTextField txtIdent = new JTextField(20);
        txtIdent.setMaximumSize(new Dimension(200, 25)); // Tamaño máximo
        txtIdent.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtIdent.setText(String.valueOf(proximoId)); 
        //Descripción del equipo
        JLabel label2 = new JLabel("Descripción del equipo");
        label2.setFont(new Font("Arial", Font.BOLD, 14));
        label2.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda

        JTextField txtDesc = new JTextField(20);
        txtDesc.setMaximumSize(new Dimension(200, 25)); // Tamaño máximo
        txtDesc.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Tipo de equipo
        JLabel label3 = new JLabel("Tipo de equipo");
        label3.setFont(new Font("Arial", Font.BOLD, 14));
        label3.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda

        String[] tiposArray = tiposEquipo.toArray(new String[0]);
        JComboBox<String> comboTipoEquipo = new JComboBox<>(tiposArray);
        comboTipoEquipo.setMaximumSize(new Dimension(200, 25));
        comboTipoEquipo.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Ubicación física donde se encuentra el equipo 
        JLabel label4 = new JLabel("Ubicación física donde se encuentra el equipo ");
        label4.setFont(new Font("Arial", Font.BOLD, 14));
        label4.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda

        JTextField txtUbi = new JTextField(20);
        txtUbi.setMaximumSize(new Dimension(200, 25)); // Tamaño máximo
        txtUbi.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Fabricante
        JLabel label5 = new JLabel("Fabricante");
        label5.setFont(new Font("Arial", Font.BOLD, 14));
        label5.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtFabricante = new JTextField(20);
        txtFabricante.setMaximumSize(new Dimension(200, 25)); // Tamaño máximo
        txtFabricante.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Serie
        JLabel label6 = new JLabel("Serie");
        label6.setFont(new Font("Arial", Font.BOLD, 14));
        label6.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtSerie = new JTextField(20);
        txtSerie.setMaximumSize(new Dimension(200, 25)); // Tamaño máximo
        txtSerie.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Fecha de adquisición
        JLabel label7 = new JLabel("Fecha de adquisición");
        label7.setFont(new Font("Arial", Font.BOLD, 14));
        label7.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtFechaAdq = new JTextField(20);
        txtFechaAdq.setMaximumSize(new Dimension(200, 25)); // Tamaño máximo
        txtFechaAdq.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Fecha de puesta en servicio
        JLabel label8 = new JLabel("Fecha de puesta en servicio");
        label8.setFont(new Font("Arial", Font.BOLD, 14));
        label8.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtFechaPues = new JTextField(20);
        txtFechaPues.setMaximumSize(new Dimension(200, 25)); // Tamaño máximo
        txtFechaPues.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Meses de vida útil
        JLabel label9 = new JLabel("Meses de vida útil");
        label9.setFont(new Font("Arial", Font.BOLD, 14));
        label9.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtMeses = new JTextField(20);
        txtMeses.setMaximumSize(new Dimension(200, 25));
        txtMeses.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Estado del equipo
        JLabel label10 = new JLabel("Estado del equipo");
        label10.setFont(new Font("Arial", Font.BOLD, 14));
        label10.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        String[] estados = {"1.FUNCIONANDO","2. EN MANTENIMIENTO PREVENTIVO",
            "3. EN MANTENIMIENTO CORRECTIVO", "4. FUERA DE SERVICIO",
            "5. DESECHADO"};
        JComboBox<String> comboEstado= new JComboBox<>(estados);
        comboEstado.setMaximumSize(new Dimension(200, 25));
        comboEstado.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        //Costo inicial
        JLabel label11 = new JLabel("Costo inicial");
        label11.setFont(new Font("Arial", Font.BOLD, 14));
        label11.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtCosto = new JTextField(20);
        txtCosto.setMaximumSize(new Dimension(200, 25));
        txtCosto.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        //Especificaciones técnicas
        JLabel label12 = new JLabel("Especificaciones técnicas(Opcional)");
        label12.setFont(new Font("Arial", Font.BOLD, 14));
        label12.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtEspeci = new JTextField(20);
        txtEspeci.setMaximumSize(new Dimension(200, 25));
        txtEspeci.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        //Información de garantía
        JLabel label13 = new JLabel("Información de garantía (Opcional)");
        label13.setFont(new Font("Arial", Font.BOLD, 14));
        label13.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtInfoGarant = new JTextField(20);
        txtInfoGarant.setMaximumSize(new Dimension(200, 25));
        txtInfoGarant.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        //Equipo principal
        JLabel label14 = new JLabel("Equipo principal");
        label14.setFont(new Font("Arial", Font.BOLD, 14));
        label14.setAlignmentX(Component.CENTER_ALIGNMENT); // Para alinear a la izquierda
        
        JTextField txtEquiPrinci = new JTextField(20);
        txtEquiPrinci.setMaximumSize(new Dimension(200, 25));
        txtEquiPrinci.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        //Se agregan todos los elementos al panel central
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label1);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtIdent);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label2);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtDesc);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label3);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(comboTipoEquipo);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label4);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtUbi);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label5);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtFabricante);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label6);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtSerie);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label7);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtFechaAdq);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label8);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtFechaPues);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label9);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtMeses);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label10);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(comboEstado);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label11);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtCosto);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label12);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtEspeci);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label13);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtInfoGarant);
        panelCentral.add(Box.createVerticalStrut(10)); // Espacio
        panelCentral.add(label14);
        panelCentral.add(Box.createVerticalStrut(5));
        panelCentral.add(txtEquiPrinci);
        
        // Panel ahora para los botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
        
        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            registrarEquipos(txtIdent, txtDesc, comboTipoEquipo, txtUbi, txtFabricante, 
                              txtSerie,txtFechaAdq, txtFechaPues, txtMeses,
                              comboEstado, txtCosto, txtEspeci, txtInfoGarant,txtEquiPrinci);                             
        }});
        JButton btnModificar = new JButton("Modificar");
        btnModificar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            modificarEquipos(txtIdent, txtDesc, comboTipoEquipo, txtUbi, txtFabricante, 
                              txtSerie,txtFechaAdq, txtFechaPues, txtMeses,
                              comboEstado, txtCosto, txtEspeci, txtInfoGarant, txtEquiPrinci);                             
        }});
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            eliminarEquipos(txtIdent, txtDesc, comboTipoEquipo, txtUbi, txtFabricante, 
                              txtSerie,txtFechaAdq, txtFechaPues, txtMeses,
                              comboEstado, txtCosto, txtEspeci, txtInfoGarant, txtEquiPrinci);                             
        }});
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            consultarEquipos(txtIdent, txtDesc, comboTipoEquipo, txtUbi, txtFabricante, 
                              txtSerie,txtFechaAdq, txtFechaPues, txtMeses,
                              comboEstado, txtCosto, txtEspeci, txtInfoGarant, txtEquiPrinci);                
        }});
        
        JButton btnVolver = new JButton("Volver");
        btnVolver.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            ventanaEquipos.dispose();
            ventanaPrinci(); 
        }
        });
        
        // Primera fila de botones 
        JPanel panelFila1 = new JPanel();
        panelFila1.setLayout(new FlowLayout());
        panelFila1.add(btnRegistrar);
        panelFila1.add(Box.createHorizontalStrut(20)); // Espacio entre botones
        panelFila1.add(btnModificar);
        // Segunda fila de botones 
        JPanel panelFila2 = new JPanel();
        panelFila2.setLayout(new FlowLayout());
        panelFila2.add(btnEliminar);
        panelFila2.add(Box.createHorizontalStrut(20)); // Espacio entre botones
        panelFila2.add(btnConsultar);
        // Tercera fila (solo Volver centrado)
        JPanel panelFila3 = new JPanel();
        panelFila3.setLayout(new FlowLayout());
        panelFila3.add(btnVolver);
        // Se agregan los paneles
        panelBotones.add(panelFila1);
        panelBotones.add(Box.createVerticalStrut(10)); // Espacio entre filas
        panelBotones.add(panelFila2);
        panelBotones.add(Box.createVerticalStrut(10)); // Espacio entre filas
        panelBotones.add(panelFila3);
        // Agregar el panel de botones al panel central
        panelCentral.add(Box.createVerticalStrut(20)); // Espacio antes de los botones
        panelCentral.add(panelBotones);
        //Se agrega un ScrollPane para que se pueda ver toda la ventana.
        JScrollPane scrollPane = new JScrollPane(panelCentral);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Agregar el scroll pane a la ventana
        ventanaEquipos.add(scrollPane, BorderLayout.CENTER);
        ventanaEquipos.setVisible(true);
    } 
    
    //Apartado del miniCrud de TareaNueva
    /*
    Función para registrar la tarea nueva
    */
    private void registrarTareaNueva(JTextField txtNumeroTarea, JTextField txtDescripcion){
    String numIngresado = txtNumeroTarea.getText().trim();
    String descripIngre = txtDescripcion.getText().trim();
    //Validaciones del número de tarea ingresado
    if (numIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite un número de tarea","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(numIngresado)) {
        JOptionPane.showMessageDialog(null, "El número de tarea debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Validaciones de la descripción
    if (descripIngre.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una descripción de tarea","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    // Validar que no sea solo números
    if (descripIngre.matches("^[0-9]+$")) {
        JOptionPane.showMessageDialog(null, "La descripción debe ser con caracteres validos");
        return;
    }
    
    // Validar que no sea solo espacios
    if (descripIngre.matches("^\\s+$")) {
        JOptionPane.showMessageDialog(null,"La descripción debe ser con caracteres validos");
        return;
    }
    int numTare = Integer.parseInt(numIngresado);
    boolean encontrado = false;
    //Primero se eliminan los datos actuales de ese equipo.
    for (Tareas tarea : listaTareas) {
        if (tarea.getNumTare() == numTare) {
            encontrado = true;
            break;
        }
    }
    //Validar que no haya una tarea con ese número de tarea.
    if (encontrado){
        JOptionPane.showMessageDialog(null, "Ya hay una tarea registrada con ese número","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    Tareas nuevaTarea = new Tareas(
        numTare,                          
        descripIngre                               
    );
    
    listaTareas.add(nuevaTarea);
    guardarTareas();
    limpiarCamposTarea(txtNumeroTarea,txtDescripcion);
    }
    /*
    Función para consultar las tareas
    */
    private void consultarTarea(JTextField txtNumeroTarea, JTextField txtDescripcion){
    String numIngresado = txtNumeroTarea.getText().trim();
    //Primero se valida que el campo no este vacio
    if (numIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite un número de tarea","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(numIngresado)) {
        JOptionPane.showMessageDialog(null, "El número de tarea debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int numTare = Integer.parseInt(numIngresado);
    for (Tareas tarea : listaTareas) {
        if (tarea.getNumTare() == numTare) {
            // Campos de texto
            txtNumeroTarea.setText(String.valueOf(tarea.getNumTare()));
            txtDescripcion.setText(tarea.getDescripcion());
            return;
    }       
        }
    JOptionPane.showMessageDialog(null, "No hay ninguna tarea registrada con ese número","Error", JOptionPane.ERROR_MESSAGE);
    }
    /*
    Función para modificar una tarea.
    */
    private void modificarTarea(JTextField txtNumeroTarea, JTextField txtDescripcion){
    String numIngresado = txtNumeroTarea.getText().trim();
    String descripIngre = txtDescripcion.getText().trim();
    //Validaciones del número de tarea ingresado
    if (numIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite un número de tarea","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(numIngresado)) {
        JOptionPane.showMessageDialog(null, "El número de tarea debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Validaciones de la descripción
    if (descripIngre.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una descripción de tarea","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    // Validar que no sea solo números
    if (descripIngre.matches("^[0-9]+$")) {
        JOptionPane.showMessageDialog(null, "La descripción debe ser con caracteres validos");
        return;
    }
    
    // Validar que no sea solo espacios
    if (descripIngre.matches("^\\s+$")) {
        JOptionPane.showMessageDialog(null,"La descripción debe ser con caracteres validos");
        return;
    }
    //Validar que no sea con caracteres especiales.
    if (!descripIngre.matches(".*[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ].*")) {
        JOptionPane.showMessageDialog(null,"La descripción debe ser con caracteres validos");
        return;
    }
    int numTare = Integer.parseInt(numIngresado);
    boolean encontrado = false;
    //Primero se eliminan los datos actuales de ese equipo.
    for (Tareas tarea : listaTareas) {
        if (tarea.getNumTare() == numTare) {
            listaTareas.remove(tarea);
            encontrado = true;
            break;
        }
    }
    //Validar que haya una tarea con ese número de tarea.
    if (!encontrado){
        JOptionPane.showMessageDialog(null, "No hay una tarea registrada con ese número","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    Tareas nuevaTarea = new Tareas(
        numTare,                          
        descripIngre                               
    );
    
    listaTareas.add(nuevaTarea);
    guardarTareas();
    limpiarCamposTarea(txtNumeroTarea,txtDescripcion);
    }
    /*
    Función para eliminar la información de una tarea
    */
    private void eliminarTarea(JTextField txtNumeroTarea, JTextField txtDescripcion){
    
    String numIngresado = txtNumeroTarea.getText().trim();
    //Primero se valida que el campo no este vacio
    if (numIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite un número de tarea","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Para evitar errores al pasarlo a int.
    if (!esNumero(numIngresado)) {
        JOptionPane.showMessageDialog(null, "El número de tarea debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int numTare = Integer.parseInt(numIngresado);
    for (Tareas tarea : listaTareas) {
        if (tarea.getNumTare() == numTare) {
            listaTareas.remove(tarea);
            guardarTareas();
            limpiarCamposTarea(txtNumeroTarea,txtDescripcion);
    }       return;
        }
    //Si el programa sigue significa que no se encontro ninguna tarea con ese número de tarea.
    JOptionPane.showMessageDialog(null, "No hay ninguna tarea registrada con ese número","Error", JOptionPane.ERROR_MESSAGE);
    }
    /*
    Función que despliega una miniventana que permite hacer un pequeño CRUD de las tareas.
    */
    private void crearTareaNueva(){
    // Se crea la ventana
    JFrame ventanaTarea = new JFrame("Gestión de Tareas");
    ventanaTarea.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    ventanaTarea.setSize(400, 300);
    ventanaTarea.setLocationRelativeTo(null);
    
    // Panel principal
    JPanel panelCentral = new JPanel();
    panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
    
    // Título
    JLabel titulo = new JLabel("Crear Tarea Nueva", JLabel.CENTER);
    titulo.setFont(new Font("Arial", Font.BOLD, 16));
    titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    // Campos de entrada
    JLabel label1 = new JLabel("Número de tarea (identificador)");
    label1.setFont(new Font("Arial", Font.BOLD, 12));
    label1.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JTextField txtNumeroTarea = new JTextField(20);
    txtNumeroTarea.setMaximumSize(new Dimension(300, 25));
    txtNumeroTarea.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel label2 = new JLabel("Descripción de la tarea");
    label2.setFont(new Font("Arial", Font.BOLD, 12));
    label2.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JTextField txtDescripcion = new JTextField(20);
    txtDescripcion.setMaximumSize(new Dimension(300, 25));
    txtDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    // Panel para los botones
    JPanel panelBotones = new JPanel();
    panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
    
    // Crear botones
    JButton btnRegistrar = new JButton("Registrar");
    btnRegistrar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            registrarTareaNueva(txtNumeroTarea, txtDescripcion);
        }
    });
    JButton btnConsultar = new JButton("Consultar");
    btnConsultar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            consultarTarea(txtNumeroTarea, txtDescripcion);
        }
    });
    JButton btnModificar = new JButton("Modificar");
    btnModificar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            modificarTarea(txtNumeroTarea, txtDescripcion);
        }
    });
    JButton btnEliminar = new JButton("Eliminar");
    btnEliminar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            eliminarTarea(txtNumeroTarea, txtDescripcion);
        }
    });
    JButton btnVolver = new JButton("Volver");
    btnVolver.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            ventanaTarea.dispose();
            ventanaMante();
        }
    });
    
    // Primera fila de botones (Registrar, Consultar, Modificar)
    JPanel panelFila1 = new JPanel();
    panelFila1.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
    panelFila1.add(btnRegistrar);
    panelFila1.add(btnConsultar);
    panelFila1.add(btnModificar);
    
    // Segunda fila de botones (Eliminar, Volver)
    JPanel panelFila2 = new JPanel();
    panelFila2.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
    panelFila2.add(btnEliminar);
    panelFila2.add(btnVolver);
    
    // Agregar paneles de botones al panel principal de botones
    panelBotones.add(panelFila1);
    panelBotones.add(Box.createVerticalStrut(10));
    panelBotones.add(panelFila2);
    
    // Agregar todos los componentes al panel central
    panelCentral.add(Box.createVerticalStrut(15));
    panelCentral.add(titulo);
    panelCentral.add(Box.createVerticalStrut(20));
    panelCentral.add(label1);
    panelCentral.add(Box.createVerticalStrut(5));
    panelCentral.add(txtNumeroTarea);
    panelCentral.add(Box.createVerticalStrut(15));
    panelCentral.add(label2);
    panelCentral.add(Box.createVerticalStrut(5));
    panelCentral.add(txtDescripcion);
    panelCentral.add(Box.createVerticalStrut(20));
    panelCentral.add(panelBotones);
    
    // Agregar panel principal a la ventana
    ventanaTarea.add(panelCentral);
    ventanaTarea.setVisible(true);
    }
    /*
    
    /*
    Función que permite asignar tareas a la fase.
    */
    private void asignarTarea(JComboBox<Tareas> comboTareas) {
    Tareas tareaSeleccionada = (Tareas) comboTareas.getSelectedItem();
    if (tareaSeleccionada != null) {
       
        // Verificar si ya existe en la lista
        if (!modeloTareasSeleccionadas.contains(tareaSeleccionada)) {
            modeloTareasSeleccionadas.addElement(tareaSeleccionada);
        } else {
            JOptionPane.showMessageDialog(null, "Esta tarea ya está en la lista", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }
    }
    /*
    Función que permite eliminar la tarea seleccionada del scroll Panel.
    */
    private void eliminarTareaSeleccionada() {
    int indiceSeleccionado = listaTareasSeleccionadas.getSelectedIndex();
    if (indiceSeleccionado != -1) {
        modeloTareasSeleccionadas.remove(indiceSeleccionado);
        } 
    else {
        JOptionPane.showMessageDialog(null, "Seleccione una tarea para eliminar", "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
    }
    
    /*
    Función para calcular el número de fase que va a tener la nueva fase.
    */
    private int calcularProximoNumFase(Equipos equipo) {
    int maxNumFase = 0;
    for (Fases fase : listaFases) {
        if (fase.getEquipo().getIdentificacion() == equipo.getIdentificacion()) {
            if (fase.getNumFase() > maxNumFase) {
                maxNumFase = fase.getNumFase();
            }
        }
    }
    return maxNumFase + 1;
}
    /*
    Función que permite agregar la fase de mantenimiento al sistema.
    */
    private void agregarFase(JTextField txtIdent, JTextField txtMediFre,
            JComboBox<String> comboTipoFre,JTextField txtCiclos, JTextField txtPartes, 
            JTextField txtHerra,JTextField txtPerso,JTextField txtHoras){
    //Primero se valida que haya un equipo con esa identificación.
    String idIngresado = txtIdent.getText().trim();
    if (idIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación de equipo","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int ident = Integer.parseInt(txtIdent.getText().trim());
    boolean encontrado = false;
    Equipos equipoEncontrado = null;
    //Primero se eliminan los datos actuales de ese equipo.
    for (Equipos equipo : equipos) {
        if (equipo.getIdentificacion() == ident) {
            equipoEncontrado = equipo;
            encontrado = true;
            break;
        }
    }
    if(!encontrado){
        JOptionPane.showMessageDialog(null, "No hay ningun equipo registrado con esa identificacion","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }    
   
    // VALIDACIÓN: Medidor del tipo de frecuencia (no vacío y es número)
    String mediFreIngresado = txtMediFre.getText().trim();
    if (mediFreIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite el medidor del tipo de frecuencia", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(mediFreIngresado)) {
        JOptionPane.showMessageDialog(null, "El medidor del tipo de frecuencia debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int mediFre = Integer.parseInt(mediFreIngresado);
    if (mediFre <= 0) {
        JOptionPane.showMessageDialog(null, "El medidor del tipo de frecuencia debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // VALIDACIÓN: Cantidad de ciclos (no vacío y es número)
    String ciclosIngresado = txtCiclos.getText().trim();
    if (ciclosIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite la cantidad de ciclos", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(ciclosIngresado)) {
        JOptionPane.showMessageDialog(null, "La cantidad de ciclos debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int ciclos = Integer.parseInt(ciclosIngresado);
    if (ciclos < 0) {
        JOptionPane.showMessageDialog(null, "La cantidad de ciclos no puede ser negativa", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // VALIDACIÓN: Horas estimadas (no vacío y es float)
    String horasIngresado = txtHoras.getText().trim();
    if (horasIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite las horas estimadas", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumeroDecimal(horasIngresado)) {
        JOptionPane.showMessageDialog(null, "Las horas estimadas deben ser un número decimal (ej: 2.5)", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    float horas = Float.parseFloat(horasIngresado);
    if (horas <= 0) {
        JOptionPane.showMessageDialog(null, "Las horas estimadas deben ser mayores a 0", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // VALIDACIÓN: Lista de tareas no vacía
    if (modeloTareasSeleccionadas.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Debe agregar al menos una tarea a la fase", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    String tipoFre = (String) comboTipoFre.getSelectedItem();
    List<Tareas> listaTareasParaFase = new ArrayList<>();
    for (int i = 0; i < modeloTareasSeleccionadas.size(); i++) {
        listaTareasParaFase.add(modeloTareasSeleccionadas.getElementAt(i));
    }
    int proximoNumFase = calcularProximoNumFase(equipoEncontrado);
    Fases nuevaFase= new Fases(
        equipoEncontrado,                          
        proximoNumFase,       
        tipoFre,   
        mediFre,   
        ciclos,        
        listaTareasParaFase,
        txtPartes.getText().trim(),      
        txtHerra.getText().trim(),                     
        txtPerso.getText().trim(),                     
        horas                                                   
    );
    //Se hacen las validaciones finales.
    List<String> errores = nuevaFase.validarFaseCompleta();
        if (!errores.isEmpty()) {
            String mensajeError = String.join("\n", errores);
            JOptionPane.showMessageDialog(null, mensajeError);
            return;
        }
    listaFases.add(nuevaFase);
    guardarFases();
    generarOrdenesParaFase(nuevaFase);
    limpiarCamposFase(txtIdent,txtMediFre,
            comboTipoFre,txtCiclos,  txtPartes, 
             txtHerra, txtPerso, txtHoras);
    modeloTareasSeleccionadas.removeAllElements(); 
    }
    /*
    Función para generar las ordenes una vez que se inicia el programa de mantenimiento.
    Para ciclos infinitos (0), solo genera la primera orden. Las siguientes se generarán
    cuando se termine la anterior.
    */
    private void generarOrdenesParaFase(Fases fase) {
    // Primero se verifica que el equipo tenga fecha de puesta en servicio.
    if (fase.getEquipo().getFechaServi() == null) {
        JOptionPane.showMessageDialog(null, 
            "El equipo no tiene fecha de puesta en servicio.\n" +
            "No se generarán órdenes hasta que se establezca esta fecha.", 
            "Advertencia", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // Convertir fecha base UNA SOLA VEZ
    Date fechaServiDate = fase.getEquipo().getFechaServi();
    LocalDate fechaBase = fechaServiDate.toInstant()
                          .atZone(ZoneId.systemDefault())
                          .toLocalDate();
    
    // Calcular próximo ID de orden
    int proximoIdOrden = calcularProximoIdOrden(fase);
    
    // Para ciclos infinitos (valor 0), generar solo la primera orden
    // Las siguientes se generarán cuando se complete la anterior
    int ciclosAGenerar = fase.getCiclos() == 0 ? 1 : fase.getCiclos();
    
    for (int ciclo = 1; ciclo <= ciclosAGenerar; ciclo++) {
        
        OrdenesTrabajoPreventivo orden = new OrdenesTrabajoPreventivo(proximoIdOrden, fase.getEquipo(), fase);
        
        
        LocalDate fechaParaEsteCiclo = calcularFechaParaCiclo(fechaBase, fase, ciclo);
        orden.setFechaProgramada(fechaParaEsteCiclo);
        
        if (orden.getFechaProgramada() != null) {
            listaOrdenesPreventivo.add(orden);
            guardarOrdenesPreventivo();
            proximoIdOrden++;
            
            System.out.println("Orden generada: " + orden.toString() + 
                             " para fecha: " + orden.getFechaProgramada());
        }
    }
    }

    /*
    Función para poder calcular las fechas de las ordenes.
    */
    private LocalDate calcularFechaParaCiclo(LocalDate fechaBase, Fases fase, int ciclo) {
    String tipoFrecuencia = fase.getTipoFrecuencia();
    
    int totalASumar = fase.getMedidor() * ciclo;
    
    switch (tipoFrecuencia) {
        case "DÍA":
            return fechaBase.plusDays(totalASumar);
        case "SEMANA":
            return fechaBase.plusWeeks(totalASumar);
        case "MES":
            return fechaBase.plusMonths(totalASumar);
        case "AÑO":
            return fechaBase.plusYears(totalASumar);
        default:
            return fechaBase.plusMonths(ciclo);
    }
    }

    /*
    Función para calcular el Proximo ID de las ordenes.
    */
    private int calcularProximoIdOrden(Fases fase) {
    int maxId = 0;
    for (OrdenesTrabajoPreventivo orden : listaOrdenesPreventivo) {
        if (orden.getFase().getEquipo().getIdentificacion() == fase.getEquipo().getIdentificacion() &&
            orden.getFase().getNumFase() == fase.getNumFase()) {
            if (orden.getIdOrden() > maxId) {
                maxId = orden.getIdOrden();
            }
        }
    }
    return maxId + 1; 
    }
    /*
    Función para inicar una orden.
    Registra los datos necesarios y valida otros.
    */
    private void iniciarOrden(JTextField txtIdent, JTextField txtFase) {
    // Se validan los campos obligatorios 
    String idEquipoStr = txtIdent.getText().trim();
    String numFaseStr = txtFase.getText().trim();
    //Validar que los campos SI esten
    if (idEquipoStr.isEmpty() || numFaseStr.isEmpty()) {
        JOptionPane.showMessageDialog(null, 
            "Debe ingresar la identificación del equipo y el número de fase", 
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    //Validar que los campos si sean números.
    if (!esNumero(idEquipoStr) || !esNumero(numFaseStr)) {
        JOptionPane.showMessageDialog(null, 
            "La identificación y número de fase deben ser números válidos", 
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Paso a int
    int idEquipo = Integer.parseInt(idEquipoStr);
    int numFase = Integer.parseInt(numFaseStr);
    
    // Se busca la orden Pendiente, es decir la proxima a ejecutarse.
    OrdenesTrabajoPreventivo orden = buscarOrdenPendiente(idEquipo, numFase);
    
    if (orden == null) {
        JOptionPane.showMessageDialog(null, 
            "No se encontró una orden PENDIENTE para:\n" +
            "Equipo: " + idEquipo + " - Fase: " + numFase + "\n" +
            "Verifique los datos o que exista una orden pendiente", 
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    orden.iniciarOrden();
    guardarOrdenesPreventivo();
    JOptionPane.showMessageDialog(null, 
        "Orden #" + orden.getIdOrden() + " iniciada correctamente\n" +
        "Equipo: " + orden.getEquipo().getDescripcion() + "\n" +
        "Fase: " + orden.getFase().getNumFase() + "\n" +
        "Fecha de inicio: " + orden.getFechaInicio() + "\n" +
        "Estado: " + orden.getEstado(), 
        "Orden Iniciada", JOptionPane.INFORMATION_MESSAGE);
    
    System.out.println("Orden iniciada: " + orden.toString());
    }
    private void terminarOrden(JTextField txtIdent, JTextField txtFase,
                                JTextField txtfechaFin, JTextField txtHoras,
                                JTextField txtcostoMano, JTextField txtCostoEqui,
                                JTextField txtObserva){
        
        //Lista que almacenara los errores.
        List<String> errores = new ArrayList<>();
        //Validaciones de identificacion de fase y equipo
        String idEquipoStr = txtIdent.getText().trim();
        String numFaseStr = txtFase.getText().trim();

        if (idEquipoStr.isEmpty() || numFaseStr.isEmpty()) {
            errores.add("Debe ingresar la identificación del equipo y número de fase");
        } else if (!esNumero(idEquipoStr) || !esNumero(numFaseStr)) {
            errores.add("La identificación y número de fase deben ser números válidos");
        } else {
            int idEquipo = Integer.parseInt(idEquipoStr);
            int numFase = Integer.parseInt(numFaseStr);

            // Buscar orden EN_PROCESO para este equipo y fase
            OrdenesTrabajoPreventivo orden = buscarOrdenEnProceso(idEquipo, numFase);

            if (orden == null) {
                errores.add("No se encontró una orden EN PROCESO para:\n  Equipo: " + idEquipo + " - Fase: " + numFase);
            }
        }
        //Se obtienen los valores en String  para hacer validaciones
        String fechaFin = txtfechaFin.getText().trim();
        String horas = txtHoras.getText().trim();
        String costoMano = txtcostoMano.getText().trim();
        String costoEqui = txtCostoEqui.getText().trim();
        String observa = txtObserva.getText().trim();
        
        if (fechaFin.isEmpty()) {
            errores.add("La fecha de finalización es obligatoria");
        }
        if (horas.isEmpty()) {
            errores.add("Las horas de trabajo son obligatorias");
        }
        if (costoMano.isEmpty()) {
            errores.add("El costo de mano de obra es obligatorio");
        }
        if (costoEqui.isEmpty()) {
            errores.add("El costo de equipo y materiales es obligatorio");
        }
        if (observa.isEmpty()) {
            errores.add("Las observaciones son obligatorias");
        }

        // 2. Validar formato de fecha (si no está vacía)
        if (!fechaFin.isEmpty() && !esFechaValida(fechaFin)) {
            errores.add("La fecha de finalización debe tener formato válido (yyyy-MM-dd)");
        }

        // 3. Validar formato de horas (float)
        if (!horas.isEmpty() && !esNumeroDecimal(horas)) {
            errores.add("Las horas de trabajo deben ser un número decimal válido (ej: 2.5)");
        } else if (!horas.isEmpty() && Float.parseFloat(horas) <= 0) {
            errores.add("Las horas de trabajo deben ser mayores a 0");
        }

        // 4. Validar formato de costo mano de obra (int)
        if (!costoMano.isEmpty() && !esNumero(costoMano)) {
            errores.add("El costo de mano de obra debe ser un número entero válido");
        } else if (!costoMano.isEmpty() && Integer.parseInt(costoMano) < 0) {
            errores.add("El costo de mano de obra no puede ser negativo");
        }

        // 5. Validar formato de costo equipo (int)
        if (!costoEqui.isEmpty() && !esNumero(costoEqui)) {
            errores.add("El costo de equipo y materiales debe ser un número entero válido");
        } else if (!costoEqui.isEmpty() && Integer.parseInt(costoEqui) < 0) {
            errores.add("El costo de equipo y materiales no puede ser negativo");
        }

        // 6. Validar que las observaciones no sean solo espacios o caracteres especiales
        if (!observa.isEmpty() && !observa.matches(".*[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ].*")) {
            errores.add("Las observaciones deben contener texto válido");
        }

        // 7. Las fallas observadas son opcionales en mantenimiento preventivo
        // (No se valida como obligatorio)
        
        //Se revisa la lista de errores
        if (!errores.isEmpty()) {
            String mensajeError = "Errores de validación:\n\n" + String.join("\n", errores);
            JOptionPane.showMessageDialog(null, mensajeError, "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //Finalmente si todo esta bien se puede asignar el constructor.
        int idEquipo = Integer.parseInt(idEquipoStr);
        int numFase = Integer.parseInt(numFaseStr);
        //Se busca la orden en estado EN_PROCESO
        OrdenesTrabajoPreventivo orden = buscarOrdenEnProceso(idEquipo, numFase);
        //Se obtiene la lista de fallas.
        List<FallasObservadas> fallasParaOrden = new ArrayList<>();
        for (int i = 0; i < modeloFallasObservadas.size(); i++) {
            fallasParaOrden.add(modeloFallasObservadas.getElementAt(i));
        }
        LocalDate fechaFinReal = LocalDate.parse(fechaFin);
        if (orden.getFechaInicio() != null && fechaFinReal.isBefore(orden.getFechaInicio())) {
            JOptionPane.showMessageDialog(null, "La fecha de finalización no puede ser anterior a la fecha de inicio real", "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //Constructor
        orden.finalizarOrden(
        fechaFinReal,
        Float.parseFloat(horas),
        Integer.parseInt(costoMano),
        Integer.parseInt(costoEqui),
        observa,
        fallasParaOrden
        );
        guardarOrdenesPreventivo();
        //Mensaje para revisar resultados.
        JOptionPane.showMessageDialog(null, 
        "Orden #" + orden.getIdOrden() + " terminada correctamente",
        "Orden Terminada", JOptionPane.INFORMATION_MESSAGE);
        }
    /*
    Consulta una orden ya generada y rellena los campos para permitir revisión o edición.
    */
    private void consultarOrden(JTextField txtIdent, JTextField txtFase,
                                JTextField txtFechaFin, JTextField txtHoras,
                                JTextField txtCostoMano, JTextField txtCostoEqui,
                                JTextField txtObserva) {
        String idEquipoStr = txtIdent.getText().trim();
        String numFaseStr = txtFase.getText().trim();
        if (idEquipoStr.isEmpty() || numFaseStr.isEmpty() || !esNumero(idEquipoStr) || !esNumero(numFaseStr)) {
            JOptionPane.showMessageDialog(null, "Ingrese identificación y fase válidas para consultar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int idEquipo = Integer.parseInt(idEquipoStr);
        int numFase = Integer.parseInt(numFaseStr);
        OrdenesTrabajoPreventivo orden = buscarOrdenPorEquipoFase(idEquipo, numFase);
        if (orden == null) {
            JOptionPane.showMessageDialog(null, "No hay orden registrada para ese equipo y fase", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        txtFechaFin.setText(orden.getFechaFinalizacion() != null ? orden.getFechaFinalizacion().toString() : "");
        txtHoras.setText(orden.getHorasTrabajo() > 0 ? String.valueOf(orden.getHorasTrabajo()) : "");
        txtCostoMano.setText(orden.getCostoManoObra() > 0 ? String.valueOf(orden.getCostoManoObra()) : "");
        txtCostoEqui.setText(orden.getCostoMateriales() > 0 ? String.valueOf(orden.getCostoMateriales()) : "");
        txtObserva.setText(orden.getObservaciones() != null ? orden.getObservaciones() : "");
        cargarFallasEnModelo(orden.getFallasObservadas());

        StringBuilder detalle = new StringBuilder();
        detalle.append("Orden #").append(orden.getIdOrden()).append("\n");
        detalle.append("Estado: ").append(orden.getEstado()).append("\n");
        detalle.append("Programada: ").append(orden.getFechaProgramada()).append("\n");
        detalle.append("Inicio: ").append(orden.getFechaInicio()).append("\n");
        detalle.append("Finalización: ").append(orden.getFechaFinalizacion()).append("\n");
        detalle.append("Cancelación: ").append(orden.getFechaCancelacion()).append("\n");
        JOptionPane.showMessageDialog(null, detalle.toString(), "Detalle de la orden", JOptionPane.INFORMATION_MESSAGE);
    }
    /*
    Modifica los datos de una orden ya generada (debe estar EN_PROCESO o TERMINADA).
    */
    private void modificarOrden(JTextField txtIdent, JTextField txtFase,
                                JTextField txtfechaFin, JTextField txtHoras,
                                JTextField txtcostoMano, JTextField txtCostoEqui,
                                JTextField txtObserva) {
        // Validaciones básicas de identificación
        List<String> errores = new ArrayList<>();
        String idEquipoStr = txtIdent.getText().trim();
        String numFaseStr = txtFase.getText().trim();
        if (idEquipoStr.isEmpty() || numFaseStr.isEmpty()) {
            errores.add("Debe ingresar la identificación del equipo y número de fase");
        } else if (!esNumero(idEquipoStr) || !esNumero(numFaseStr)) {
            errores.add("La identificación y número de fase deben ser números válidos");
        }

        String fechaFin = txtfechaFin.getText().trim();
        String horas = txtHoras.getText().trim();
        String costoMano = txtcostoMano.getText().trim();
        String costoEqui = txtCostoEqui.getText().trim();
        String observa = txtObserva.getText().trim();

        if (fechaFin.isEmpty() || !esFechaValida(fechaFin)) {
            errores.add("La fecha de finalización debe tener formato válido (yyyy-MM-dd)");
        }
        if (horas.isEmpty() || !esNumeroDecimal(horas) || Float.parseFloat(horas) <= 0) {
            errores.add("Las horas de trabajo deben ser un número decimal mayor a 0");
        }
        if (costoMano.isEmpty() || !esNumero(costoMano)) {
            errores.add("El costo de mano de obra debe ser un número entero válido");
        }
        if (costoEqui.isEmpty() || !esNumero(costoEqui)) {
            errores.add("El costo de equipo y materiales debe ser un número entero válido");
        }
        if (!observa.isEmpty() && !observa.matches(".*[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ].*")) {
            errores.add("Las observaciones deben contener texto válido");
        }
        if (modeloFallasObservadas == null || modeloFallasObservadas.isEmpty()) {
            errores.add("Debe registrar al menos una falla observada para modificar");
        }
        if (!errores.isEmpty()) {
            JOptionPane.showMessageDialog(null, String.join("\n", errores), "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int idEquipo = Integer.parseInt(idEquipoStr);
        int numFase = Integer.parseInt(numFaseStr);
        OrdenesTrabajoPreventivo orden = buscarOrdenPorEquipoFase(idEquipo, numFase);
        if (orden == null) {
            JOptionPane.showMessageDialog(null, "No hay orden registrada para ese equipo y fase", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if ("CANCELADA".equals(orden.getEstado()) || "PENDIENTE".equals(orden.getEstado())) {
            JOptionPane.showMessageDialog(null, "Solo puede modificar órdenes en proceso o terminadas", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<FallasObservadas> fallasParaOrden = new ArrayList<>();
        for (int i = 0; i < modeloFallasObservadas.size(); i++) {
            fallasParaOrden.add(modeloFallasObservadas.getElementAt(i));
        }

        LocalDate fechaFinReal = LocalDate.parse(fechaFin);
        if (orden.getFechaInicio() != null && fechaFinReal.isBefore(orden.getFechaInicio())) {
            JOptionPane.showMessageDialog(null, "La fecha de finalización no puede ser anterior a la fecha de inicio real", "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        orden.finalizarOrden(
            fechaFinReal,
            Float.parseFloat(horas),
            Integer.parseInt(costoMano),
            Integer.parseInt(costoEqui),
            observa,
            fallasParaOrden
        );
        guardarOrdenesPreventivo();
        JOptionPane.showMessageDialog(null, "Orden actualizada correctamente", "Orden modificada", JOptionPane.INFORMATION_MESSAGE);
    }
    /*
    Función para cancelar una orden
    */
    public void cancelarOrden(JTextField txtIdent, JTextField txtFase,
                                JTextField txtMotivo){
        //Lista que almacenara los errores.
        List<String> errores = new ArrayList<>();
        //Validaciones de identificacion de fase y equipo
        String idEquipoStr = txtIdent.getText().trim();
        String numFaseStr = txtFase.getText().trim();

        if (idEquipoStr.isEmpty() || numFaseStr.isEmpty()) {
            errores.add("Debe ingresar la identificación del equipo y número de fase");
        } else if (!esNumero(idEquipoStr) || !esNumero(numFaseStr)) {
            errores.add("La identificación y número de fase deben ser números válidos");
        } 
        OrdenesTrabajoPreventivo orden = null;
        if (errores.isEmpty()) {
            if (!esNumero(idEquipoStr) || !esNumero(numFaseStr)) {
                errores.add("• La identificación y número de fase deben ser números válidos");
            } else {
                int idEquipo = Integer.parseInt(idEquipoStr);
                int numFase = Integer.parseInt(numFaseStr);

                orden = buscarOrdenCancelable(idEquipo, numFase);

                if (orden == null) {
                    errores.add("No se encontró una orden PENDIENTE o EN PROCESO para:\n" +
                               "  Equipo: " + idEquipo + " - Fase: " + numFase);
                }
            }
        }
        //Se obtienen los valores en String  para hacer validaciones
        String motivo = txtMotivo.getText().trim();
        //Validar que el motivo no este vacio.
        if (motivo.isEmpty()) {
            errores.add("El motivo de cancelación es obligatorio");
        }
        // Validar que el motivo no sea solo espacios o caracteres especiales
        if (!motivo.isEmpty() && !motivo.matches(".*[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ].*")) {
            errores.add("El motivo de cancelación debe contener texto válido");
        }

        
        //Se revisa la lista de errores
        if (!errores.isEmpty()) {
            String mensajeError = "Errores de validación:\n\n" + String.join("\n", errores);
            JOptionPane.showMessageDialog(null, mensajeError, "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //Paso a buscar la orden.
        int idEquipo = Integer.parseInt(idEquipoStr);
        int numFase = Integer.parseInt(numFaseStr);
        orden = buscarOrdenCancelable(idEquipo, numFase);
        orden.cancelarOrden(motivo);
        guardarOrdenesPreventivo();
    
        // Limpiar campos
        txtMotivo.setText("");
        //Campo final para revisar todo.
        JOptionPane.showMessageDialog(null, 
            "Orden #" + orden.getIdOrden() + " cancelada correctamente\n" +
            "Motivo: " + motivo + "\n" +
            "Fecha de cancelación: " + orden.getFechaCancelacion(),
            "Orden Cancelada", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /*
    Función para buscar ordenes en estado PENDIENTE
    */
    private OrdenesTrabajoPreventivo buscarOrdenPendiente(int idEquipo, int numFase) {
        for (OrdenesTrabajoPreventivo orden : listaOrdenesPreventivo) {
            // Verificar que sea del equipo y fase correctos, y que esté PENDIENTE
            if (orden.getEquipo().getIdentificacion() == idEquipo &&
                orden.getFase().getNumFase() == numFase &&
                "PENDIENTE".equals(orden.getEstado())) {
                return orden;
            }
        }
        return null;
    }
    /*
    Función para buscar ordenes en estado EN_PROCESO
    */
    private OrdenesTrabajoPreventivo buscarOrdenEnProceso(int idEquipo, int numFase) {
    for (OrdenesTrabajoPreventivo orden : listaOrdenesPreventivo) {
        if (orden.getEquipo().getIdentificacion() == idEquipo &&
            orden.getFase().getNumFase() == numFase &&
            "EN_PROCESO".equals(orden.getEstado())) {
            return orden;
        }
    }
    return null;
    }
    /*
    Función para revisar si una orden es cancelable
    */
    private OrdenesTrabajoPreventivo buscarOrdenCancelable(int idEquipo, int numFase) {
        for (OrdenesTrabajoPreventivo orden : listaOrdenesPreventivo) {
            if (orden.getEquipo().getIdentificacion() == idEquipo &&
                orden.getFase().getNumFase() == numFase &&
                ("PENDIENTE".equals(orden.getEstado()) || "EN_PROCESO".equals(orden.getEstado()))) {
                return orden;
            }
        }
        return null;
    }
    /*
    Función para buscar cualquier orden sin importar el estado.
    */
    private OrdenesTrabajoPreventivo buscarOrdenPorEquipoFase(int idEquipo, int numFase) {
        for (OrdenesTrabajoPreventivo orden : listaOrdenesPreventivo) {
            if (orden.getEquipo().getIdentificacion() == idEquipo &&
                orden.getFase().getNumFase() == numFase) {
                return orden;
            }
        }
        return null;
    }
    /*
    Rellena el modelo de lista con las fallas observadas de una orden.
    */
    private void cargarFallasEnModelo(List<FallasObservadas> fallas) {
        if (modeloFallasObservadas == null) {
            modeloFallasObservadas = new DefaultListModel<>();
        }
        modeloFallasObservadas.removeAllElements();
        if (fallas != null) {
            for (FallasObservadas f : fallas) {
                modeloFallasObservadas.addElement(f);
            }
        }
    }
    /*
    Función para mostrar la ventana de mantenimiento preventivo con menú en grid.
    */
    private void ventanaMante(){
        
        // Se crea la ventana.
        JFrame ventanaMante = new JFrame("Mantenimiento preventivo");
        ventanaMante.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaMante.setSize(700, 500);
        ventanaMante.setLocationRelativeTo(null);
        
        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // === PANEL NORTE: TÍTULO ===
        JLabel titulo = new JLabel("Programa de Mantenimiento Preventivo", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        
        // === PANEL CENTRAL: GRID DE BOTONES ===
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(2, 2, 20, 20));
        
        // Botones del menú
        JButton btnAgregarFase = new JButton("Agregar Fase");
        btnAgregarFase.setFont(new Font("Arial", Font.PLAIN, 14));
        btnAgregarFase.setPreferredSize(new Dimension(150, 80));
        btnAgregarFase.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaAgregarFase(ventanaMante);
            }
        });
        
        JButton btnCrearTarea = new JButton("Crear Tarea Nueva");
        btnCrearTarea.setFont(new Font("Arial", Font.PLAIN, 14));
        btnCrearTarea.setPreferredSize(new Dimension(150, 80));
        btnCrearTarea.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                crearTareaNueva();
            }
        });
        
        JButton btnConsultarFases = new JButton("Consultar Fases");
        btnConsultarFases.setFont(new Font("Arial", Font.PLAIN, 14));
        btnConsultarFases.setPreferredSize(new Dimension(150, 80));
        btnConsultarFases.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaConsultarFases(ventanaMante);
            }
        });
        
        JButton btnVolver = new JButton("Volver");
        btnVolver.setFont(new Font("Arial", Font.PLAIN, 14));
        btnVolver.setPreferredSize(new Dimension(150, 80));
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaMante.dispose();
                ventanaPrinci();
            }
        });
        
        // Agregar botones al grid
        panelBotones.add(btnAgregarFase);
        panelBotones.add(btnCrearTarea);
        panelBotones.add(btnConsultarFases);
        panelBotones.add(btnVolver);
        
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        
        ventanaMante.add(panelPrincipal);
        ventanaMante.setVisible(true);
    }
    
    /*
    Función para la ventana de agregar fase (accesible desde el menú).
    */
    private void ventanaAgregarFase(JFrame ventanaParent){
        // Se crea una nueva ventana para agregar fase
        JFrame ventanaFase = new JFrame("Agregar Fase");
        ventanaFase.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventanaFase.setSize(500, 700);
        ventanaFase.setLocationRelativeTo(null);

        // Inicializa la lista de tareas seleccionadas para esta ventana
        modeloTareasSeleccionadas = new DefaultListModel<>();
        listaTareasSeleccionadas = new JList<>(modeloTareasSeleccionadas);
        listaTareasSeleccionadas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scrollTareas = new JScrollPane(listaTareasSeleccionadas);
        scrollTareas.setPreferredSize(new Dimension(300, 140));
        
        // Panel principal
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Título
        JLabel titulo = new JLabel("Agregar Nueva Fase", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(titulo);
        panelPrincipal.add(Box.createVerticalStrut(15));
        
        // --- Identificación del equipo ---
        JLabel label1 = new JLabel("Identificación del equipo");
        label1.setFont(new Font("Arial", Font.BOLD, 12));
        label1.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtIdent = new JTextField(20);
        txtIdent.setMaximumSize(new Dimension(300, 25));
        txtIdent.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label1);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtIdent);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // --- Tipo de frecuencia ---
        JLabel label2 = new JLabel("Tipo de frecuencia");
        label2.setFont(new Font("Arial", Font.BOLD, 12));
        label2.setAlignmentX(Component.CENTER_ALIGNMENT);
        String[] tipoFrecu = {"DÍA", "SEMANA", "MES", "AÑO"};
        JComboBox<String> comboTipoFre = new JComboBox<>(tipoFrecu);
        comboTipoFre.setMaximumSize(new Dimension(300, 25));
        comboTipoFre.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label2);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(comboTipoFre);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // --- Medidor ---
        JLabel label3 = new JLabel("Medidor");
        label3.setFont(new Font("Arial", Font.BOLD, 12));
        label3.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtMedidor = new JTextField(20);
        txtMedidor.setMaximumSize(new Dimension(300, 25));
        txtMedidor.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label3);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtMedidor);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // --- Ciclos ---
        JLabel label4 = new JLabel("Ciclos (0 = infinito)");
        label4.setFont(new Font("Arial", Font.BOLD, 12));
        label4.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtCiclos = new JTextField(20);
        txtCiclos.setMaximumSize(new Dimension(300, 25));
        txtCiclos.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label4);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtCiclos);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // --- Partes ---
        JLabel label5 = new JLabel("Partes");
        label5.setFont(new Font("Arial", Font.BOLD, 12));
        label5.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtPartes = new JTextField(20);
        txtPartes.setMaximumSize(new Dimension(300, 25));
        txtPartes.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label5);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtPartes);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // --- Herramientas ---
        JLabel label6 = new JLabel("Herramientas");
        label6.setFont(new Font("Arial", Font.BOLD, 12));
        label6.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtHerramientas = new JTextField(20);
        txtHerramientas.setMaximumSize(new Dimension(300, 25));
        txtHerramientas.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label6);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtHerramientas);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // --- Personal ---
        JLabel label7 = new JLabel("Personal");
        label7.setFont(new Font("Arial", Font.BOLD, 12));
        label7.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtPersonal = new JTextField(20);
        txtPersonal.setMaximumSize(new Dimension(300, 25));
        txtPersonal.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label7);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtPersonal);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // --- Horas estimadas ---
        JLabel label8 = new JLabel("Horas estimadas");
        label8.setFont(new Font("Arial", Font.BOLD, 12));
        label8.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtHoras = new JTextField(20);
        txtHoras.setMaximumSize(new Dimension(300, 25));
        txtHoras.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(label8);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtHoras);
        panelPrincipal.add(Box.createVerticalStrut(15));

        // --- Tareas disponibles / seleccionadas ---
        JLabel labelTareas = new JLabel("Tareas disponibles");
        labelTareas.setFont(new Font("Arial", Font.BOLD, 12));
        labelTareas.setAlignmentX(Component.CENTER_ALIGNMENT);
        Tareas[] tareasArray = listaTareas.toArray(new Tareas[0]);
        JComboBox<Tareas> comboTareas = new JComboBox<>(tareasArray);
        comboTareas.setMaximumSize(new Dimension(300, 25));
        comboTareas.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton btnAgregarTarea = new JButton("Agregar tarea a fase");
        btnAgregarTarea.setEnabled(!listaTareas.isEmpty());
        btnAgregarTarea.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                asignarTarea(comboTareas);
            }
        });

        JButton btnEliminarTarea = new JButton("Eliminar Tarea Seleccionada");
        btnEliminarTarea.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminarTareaSeleccionada();
            }
        });

        JPanel panelBotonesTareas = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelBotonesTareas.add(btnAgregarTarea);
        panelBotonesTareas.add(btnEliminarTarea);

        JLabel labelTareasSel = new JLabel("Tareas Seleccionadas");
        labelTareasSel.setFont(new Font("Arial", Font.BOLD, 12));
        labelTareasSel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollTareas.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelPrincipal.add(labelTareas);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(comboTareas);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(panelBotonesTareas);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(labelTareasSel);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(scrollTareas);
        panelPrincipal.add(Box.createVerticalStrut(15));
        
        // Botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
        
        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarFase(txtIdent, txtMedidor, comboTipoFre, txtCiclos, txtPartes, 
                           txtHerramientas, txtPersonal, txtHoras);
                ventanaFase.dispose();
            }
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaFase.dispose();
            }
        });
        
        panelBotones.add(btnAceptar);
        panelBotones.add(btnCancelar);
        
        panelPrincipal.add(panelBotones);
        
        // ScrollPane para el contenido
        JScrollPane scrollPane = new JScrollPane(panelPrincipal);
        ventanaFase.add(scrollPane);
        ventanaFase.setVisible(true);
    }
    
    /*
    Función para consultar fases de un equipo.
    */
    private void ventanaConsultarFases(JFrame ventanaParent){
        // Se crea una nueva ventana para consultar fases
        JFrame ventanaConsulta = new JFrame("Consultar Fases");
        ventanaConsulta.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventanaConsulta.setSize(500, 400);
        ventanaConsulta.setLocationRelativeTo(null);
        
        // Panel principal
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Título
        JLabel titulo = new JLabel("Consultar Fases del Equipo", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(titulo);
        panelPrincipal.add(Box.createVerticalStrut(15));
        
        // Campo de ID
        JLabel labelId = new JLabel("ID del equipo");
        labelId.setFont(new Font("Arial", Font.BOLD, 12));
        labelId.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField txtId = new JTextField(20);
        txtId.setMaximumSize(new Dimension(300, 25));
        txtId.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(labelId);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(txtId);
        panelPrincipal.add(Box.createVerticalStrut(15));
        
        // Lista de fases
        DefaultListModel<Fases> modeloFases = new DefaultListModel<>();
        JList<Fases> listaFasesUI = new JList<>(modeloFases);
        listaFasesUI.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollFases = new JScrollPane(listaFasesUI);
        scrollFases.setPreferredSize(new Dimension(450, 200));
        scrollFases.setBorder(BorderFactory.createTitledBorder("Fases encontradas"));
        panelPrincipal.add(scrollFases);
        panelPrincipal.add(Box.createVerticalStrut(10));
        
        // Botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
        
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String idStr = txtId.getText().trim();
                modeloFases.removeAllElements();
                
                if (idStr.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaConsulta, 
                        "Ingrese un ID de equipo", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (!esNumero(idStr)) {
                    JOptionPane.showMessageDialog(ventanaConsulta, 
                        "El ID debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int id = Integer.parseInt(idStr);
                for (Fases fase : listaFases) {
                    if (fase.getEquipo().getIdentificacion() == id) {
                        modeloFases.addElement(fase);
                    }
                }
                
                if (modeloFases.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaConsulta, 
                        "No se encontraron fases para este equipo", "Info", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        
        JButton btnDetalles = new JButton("Ver Detalles");
        btnDetalles.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Fases faseSeleccionada = listaFasesUI.getSelectedValue();
                if (faseSeleccionada == null) {
                    JOptionPane.showMessageDialog(ventanaConsulta, 
                        "Seleccione una fase", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                StringBuilder detalles = new StringBuilder();
                detalles.append("Fase #").append(faseSeleccionada.getNumFase()).append("\n");
                detalles.append("Equipo: ").append(faseSeleccionada.getEquipo().getDescripcion()).append("\n");
                detalles.append("Frecuencia: ").append(faseSeleccionada.getTipoFrecuencia())
                        .append(" cada ").append(faseSeleccionada.getMedidor()).append("\n");
                detalles.append("Ciclos: ").append(faseSeleccionada.getCiclos() == 0 ? "Infinito" : faseSeleccionada.getCiclos()).append("\n");
                detalles.append("Horas: ").append(faseSeleccionada.getHorasMante()).append("\n");
                detalles.append("Partes: ").append(faseSeleccionada.getPartes()).append("\n");
                detalles.append("Herramientas: ").append(faseSeleccionada.getHerramientas()).append("\n");
                detalles.append("Personal: ").append(faseSeleccionada.getPersonal()).append("\n");
                detalles.append("\nTareas:\n");
                for (Tareas tarea : faseSeleccionada.getTareas()) {
                    detalles.append("  - ").append(tarea.toString()).append("\n");
                }
                
                JOptionPane.showMessageDialog(ventanaConsulta, detalles.toString(), 
                    "Detalles de Fase", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaConsulta.dispose();
            }
        });
        
        panelBotones.add(btnBuscar);
        panelBotones.add(btnDetalles);
        panelBotones.add(btnCerrar);
        panelPrincipal.add(panelBotones);
        
        ventanaConsulta.add(new JScrollPane(panelPrincipal));
        ventanaConsulta.setVisible(true);
    }
    
    /*
    Función para agregar una falla a la lista de fallas
    */
    private void agregarFallaObservada(JComboBox<Fallas> comboFallas, 
                                  JTextField txtCausas, 
                                  JTextField txtAcciones) {
    Fallas fallaSeleccionada = (Fallas) comboFallas.getSelectedItem();
    String causas = txtCausas.getText().trim();
    String acciones = txtAcciones.getText().trim();
    
    // Validaciones
    if (fallaSeleccionada == null) {
        JOptionPane.showMessageDialog(null, "Seleccione una falla", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    if (causas.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Ingrese las causas de la falla", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    if (acciones.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Ingrese las acciones tomadas", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // Crear y agregar la falla observada
    FallasObservadas nuevaFallaObs = new FallasObservadas(fallaSeleccionada, causas, acciones);
    modeloFallasObservadas.addElement(nuevaFallaObs);
    
    // Limpiar campos
    txtCausas.setText("");
    txtAcciones.setText("");
    
    JOptionPane.showMessageDialog(null, "Falla observada agregada correctamente");
    }
    /*
    Función para eliminar una falla de la lista de fallas.
    */
    private void eliminarFallaObservada() {
    int indiceSeleccionado = listaFallasObservadas.getSelectedIndex();
    if (indiceSeleccionado != -1) {
        modeloFallasObservadas.remove(indiceSeleccionado);
    } else {
        JOptionPane.showMessageDialog(null, "Seleccione una falla para eliminar", "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
    }
    /*
    Función para mostrar la ventana para Órdenes de trabajo para el mantenimiento preventivo
    */
    private void ventanaOrdenesPreve(){
        
        JFrame ventanaOrde1 = new JFrame("Órdenes de trabajo para el mantenimiento preventivo");
        ventanaOrde1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaOrde1.setSize(700, 500);
        ventanaOrde1.setLocationRelativeTo(null); 
        
        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // === PANEL NORTE: TÍTULO ===
        JLabel titulo = new JLabel("Órdenes para el Mantenimiento Preventivo", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        
        // === PANEL CENTRAL: GRID DE BOTONES ===
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(2, 3, 20, 20));
        
        // Botón Iniciar Orden
        JButton btnIniciar = new JButton("Iniciar Orden");
        btnIniciar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnIniciar.addActionListener(e -> ventanaIniciarOrden(ventanaOrde1));
        
        // Botón Terminar Orden
        JButton btnTerminar = new JButton("Terminar Orden");
        btnTerminar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnTerminar.addActionListener(e -> ventanaTerminarOrden(ventanaOrde1));
        
        // Botón Cancelar Orden
        JButton btnCancelar = new JButton("Cancelar Orden");
        btnCancelar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnCancelar.addActionListener(e -> ventanaCancelarOrden(ventanaOrde1));
        
        // Botón Consultar Órdenes
        JButton btnConsultar = new JButton("Consultar Órdenes");
        btnConsultar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnConsultar.addActionListener(e -> ventanaConsultarOrdenes(ventanaOrde1));
        
        // Botón Volver
        JButton btnVolver = new JButton("Volver");
        btnVolver.setFont(new Font("Arial", Font.PLAIN, 14));
        btnVolver.addActionListener(e -> {
            ventanaOrde1.dispose();
            ventanaPrinci();
        });
        
        // Agregar botones al grid
        panelBotones.add(btnIniciar);
        panelBotones.add(btnTerminar);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnVolver);
        
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        ventanaOrde1.add(panelPrincipal);
        ventanaOrde1.setVisible(true);
    }
    
    // Ventana modal para generar órdenes de trabajo
    private void ventanaGenerarOrdenes(JFrame parent) {
        JOptionPane.showMessageDialog(parent, 
            "Las órdenes se generan automáticamente al crear una fase.\n" +
            "Consulte las órdenes generadas en 'Consultar Órdenes'.", 
            "Generar Órdenes", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Ventana modal para iniciar una orden de trabajo
    private void ventanaIniciarOrden(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Iniciar Orden de Trabajo", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblIdent = new JLabel("Identificación del Equipo:");
        lblIdent.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtIdent = new JTextField(20);
        txtIdent.setMaximumSize(new Dimension(300, 25));
        txtIdent.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblFase = new JLabel("Número de Fase:");
        lblFase.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtFase = new JTextField(20);
        txtFase.setMaximumSize(new Dimension(300, 25));
        txtFase.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnIniciar = new JButton("Iniciar");
        btnIniciar.addActionListener(e -> {
            iniciarOrden(txtIdent, txtFase);
            dialog.dispose();
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnIniciar);
        panelBotones.add(btnCancelar);
        
        panel.add(lblIdent);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtIdent);
        panel.add(Box.createVerticalStrut(15));
        panel.add(lblFase);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtFase);
        panel.add(Box.createVerticalStrut(20));
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // Ventana modal para terminar una orden de trabajo
    private void ventanaTerminarOrden(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Terminar Orden de Trabajo", true);
        dialog.setSize(500, 700);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Identificación del equipo
        JLabel lblIdent = new JLabel("Identificación del Equipo:");
        JTextField txtIdent = new JTextField(20);
        txtIdent.setMaximumSize(new Dimension(400, 25));
        
        // Fase
        JLabel lblFase = new JLabel("Número de Fase:");
        JTextField txtFase = new JTextField(20);
        txtFase.setMaximumSize(new Dimension(400, 25));
        
        // Fecha de finalización
        JLabel lblFechaFin = new JLabel("Fecha de Finalización (yyyy-MM-dd):");
        JTextField txtFechaFin = new JTextField(20);
        txtFechaFin.setMaximumSize(new Dimension(400, 25));
        
        // Horas de trabajo
        JLabel lblHoras = new JLabel("Horas de Trabajo:");
        JTextField txtHoras = new JTextField(20);
        txtHoras.setMaximumSize(new Dimension(400, 25));
        
        // Costo de mano de obra
        JLabel lblCostoMano = new JLabel("Costo de Mano de Obra:");
        JTextField txtCostoMano = new JTextField(20);
        txtCostoMano.setMaximumSize(new Dimension(400, 25));
        
        // Costo de equipo y materiales
        JLabel lblCostoEqui = new JLabel("Costo de Equipo y Materiales:");
        JTextField txtCostoEqui = new JTextField(20);
        txtCostoEqui.setMaximumSize(new Dimension(400, 25));
        
        // Observaciones
        JLabel lblObserva = new JLabel("Observaciones:");
        JTextField txtObserva = new JTextField(20);
        txtObserva.setMaximumSize(new Dimension(400, 25));
        
        // Fallas observadas
        JLabel lblFalla = new JLabel("Falla:");
        JComboBox<Fallas> comboFallas = new JComboBox<>();
        for (Fallas falla : listaFallas) {
            comboFallas.addItem(falla);
        }
        comboFallas.setMaximumSize(new Dimension(400, 25));
        
        JLabel lblCausas = new JLabel("Causas de la Falla:");
        JTextField txtCaus = new JTextField(20);
        txtCaus.setMaximumSize(new Dimension(400, 25));
        
        JLabel lblAcciones = new JLabel("Acciones Tomadas:");
        JTextField txtAccio = new JTextField(20);
        txtAccio.setMaximumSize(new Dimension(400, 25));
        
        // Lista de fallas observadas
        modeloFallasObservadas = new DefaultListModel<>();
        listaFallasObservadas = new JList<>(modeloFallasObservadas);
        scrollFallasObservadas = new JScrollPane(listaFallasObservadas);
        scrollFallasObservadas.setPreferredSize(new Dimension(400, 100));
        scrollFallasObservadas.setMaximumSize(new Dimension(400, 100));
        scrollFallasObservadas.setBorder(BorderFactory.createTitledBorder("Fallas Observadas"));
        
        // Botones para fallas
        JPanel panelFallas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAgregarFalla = new JButton("Agregar Falla");
        btnAgregarFalla.addActionListener(e -> agregarFallaObservada(comboFallas, txtCaus, txtAccio));
        
        JButton btnEliminarFalla = new JButton("Eliminar Falla");
        btnEliminarFalla.addActionListener(e -> eliminarFallaObservada());
        
        panelFallas.add(btnAgregarFalla);
        panelFallas.add(btnEliminarFalla);
        
        // Botones principales
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnTerminar = new JButton("Terminar");
        btnTerminar.addActionListener(e -> {
            terminarOrden(txtIdent, txtFase, txtFechaFin, txtHoras, txtCostoMano, txtCostoEqui, txtObserva);
            dialog.dispose();
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnTerminar);
        panelBotones.add(btnCancelar);
        
        // Agregar componentes al panel
        panelPrincipal.add(lblIdent);
        panelPrincipal.add(txtIdent);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblFase);
        panelPrincipal.add(txtFase);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblFechaFin);
        panelPrincipal.add(txtFechaFin);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblHoras);
        panelPrincipal.add(txtHoras);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblCostoMano);
        panelPrincipal.add(txtCostoMano);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblCostoEqui);
        panelPrincipal.add(txtCostoEqui);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblObserva);
        panelPrincipal.add(txtObserva);
        panelPrincipal.add(Box.createVerticalStrut(15));
        panelPrincipal.add(lblFalla);
        panelPrincipal.add(comboFallas);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblCausas);
        panelPrincipal.add(txtCaus);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblAcciones);
        panelPrincipal.add(txtAccio);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelFallas);
        panelPrincipal.add(scrollFallasObservadas);
        panelPrincipal.add(Box.createVerticalStrut(15));
        panelPrincipal.add(panelBotones);
        
        JScrollPane scrollPane = new JScrollPane(panelPrincipal);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }
    
    // Ventana modal para cancelar una orden de trabajo
    private void ventanaCancelarOrden(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Cancelar Orden de Trabajo", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblIdent = new JLabel("Identificación del Equipo:");
        lblIdent.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtIdent = new JTextField(20);
        txtIdent.setMaximumSize(new Dimension(300, 25));
        txtIdent.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblFase = new JLabel("Número de Fase:");
        lblFase.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtFase = new JTextField(20);
        txtFase.setMaximumSize(new Dimension(300, 25));
        txtFase.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblMotivo = new JLabel("Motivo de Cancelación:");
        lblMotivo.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtMotivo = new JTextField(20);
        txtMotivo.setMaximumSize(new Dimension(300, 25));
        txtMotivo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnCancelarOrden = new JButton("Cancelar Orden");
        btnCancelarOrden.addActionListener(e -> {
            cancelarOrden(txtIdent, txtFase, txtMotivo);
            dialog.dispose();
        });
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnCancelarOrden);
        panelBotones.add(btnCerrar);
        
        panel.add(lblIdent);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtIdent);
        panel.add(Box.createVerticalStrut(15));
        panel.add(lblFase);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtFase);
        panel.add(Box.createVerticalStrut(15));
        panel.add(lblMotivo);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtMotivo);
        panel.add(Box.createVerticalStrut(20));
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // Ventana modal para consultar órdenes de trabajo
    private void ventanaConsultarOrdenes(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Consultar Órdenes de Trabajo", true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblIdent = new JLabel("Identificación del Equipo:");
        lblIdent.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtIdent = new JTextField(20);
        txtIdent.setMaximumSize(new Dimension(500, 25));
        txtIdent.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblFase = new JLabel("Número de Fase:");
        lblFase.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtFase = new JTextField(20);
        txtFase.setMaximumSize(new Dimension(500, 25));
        txtFase.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.addActionListener(e -> {
            // Crear campos temporales para la función consultarOrden existente
            JTextField txtFechaFin = new JTextField();
            JTextField txtHoras = new JTextField();
            JTextField txtCostoMano = new JTextField();
            JTextField txtCostoEqui = new JTextField();
            JTextField txtObserva = new JTextField();
            
            consultarOrden(txtIdent, txtFase, txtFechaFin, txtHoras, txtCostoMano, txtCostoEqui, txtObserva);
        });
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnConsultar);
        panelBotones.add(btnCerrar);
        
        panel.add(lblIdent);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtIdent);
        panel.add(Box.createVerticalStrut(15));
        panel.add(lblFase);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtFase);
        panel.add(Box.createVerticalStrut(15));
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // ==================== SISTEMA DE MANTENIMIENTO CORRECTIVO ====================
    
    /*
    Función para mostrar el menú principal de órdenes de mantenimiento correctivo
    */
    private void ventanaOrdenesCorrec(){
        JFrame ventanaOrdeC = new JFrame("Órdenes de trabajo para el mantenimiento correctivo");
        ventanaOrdeC.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaOrdeC.setSize(700, 500);
        ventanaOrdeC.setLocationRelativeTo(null); 
        
        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // === PANEL NORTE: TÍTULO ===
        JLabel titulo = new JLabel("Órdenes para el Mantenimiento Correctivo", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        
        // === PANEL CENTRAL: GRID DE BOTONES ===
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(2, 3, 20, 20));
        
        // Botón Crear Orden
        JButton btnCrear = new JButton("Crear Orden");
        btnCrear.setFont(new Font("Arial", Font.PLAIN, 14));
        btnCrear.addActionListener(e -> ventanaCrearOrdenCorrec(ventanaOrdeC));
        
        // Botón Iniciar Orden
        JButton btnIniciar = new JButton("Iniciar Orden");
        btnIniciar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnIniciar.addActionListener(e -> ventanaIniciarOrdenCorrec(ventanaOrdeC));
        
        // Botón Terminar Orden
        JButton btnTerminar = new JButton("Terminar Orden");
        btnTerminar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnTerminar.addActionListener(e -> ventanaTerminarOrdenCorrec(ventanaOrdeC));
        
        // Botón Cancelar Orden
        JButton btnCancelar = new JButton("Cancelar Orden");
        btnCancelar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnCancelar.addActionListener(e -> ventanaCancelarOrdenCorrec(ventanaOrdeC));
        
        // Botón Consultar Órdenes
        JButton btnConsultar = new JButton("Consultar Órdenes");
        btnConsultar.setFont(new Font("Arial", Font.PLAIN, 14));
        btnConsultar.addActionListener(e -> ventanaConsultarOrdenesCorrec(ventanaOrdeC));
        
        // Botón Volver
        JButton btnVolver = new JButton("Volver");
        btnVolver.setFont(new Font("Arial", Font.PLAIN, 14));
        btnVolver.addActionListener(e -> {
            ventanaOrdeC.dispose();
            ventanaPrinci();
        });
        
        // Agregar botones al grid
        panelBotones.add(btnCrear);
        panelBotones.add(btnIniciar);
        panelBotones.add(btnTerminar);
        panelBotones.add(btnCancelar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnVolver);
        
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        ventanaOrdeC.add(panelPrincipal);
        ventanaOrdeC.setVisible(true);
    }
    
    // Ventana modal para crear una orden de trabajo correctivo
    private void ventanaCrearOrdenCorrec(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Crear Orden de Trabajo Correctivo", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Identificación del equipo
        JLabel lblIdent = new JLabel("Identificación del Equipo:");
        JTextField txtIdent = new JTextField(20);
        txtIdent.setMaximumSize(new Dimension(400, 25));
        
        // Fecha de ejecución
        JLabel lblFechaEjec = new JLabel("Fecha de Ejecución (yyyy-MM-dd):");
        JTextField txtFechaEjec = new JTextField(20);
        txtFechaEjec.setMaximumSize(new Dimension(400, 25));
        
        // Observaciones iniciales
        JLabel lblObserva = new JLabel("Observaciones Iniciales:");
        JTextField txtObserva = new JTextField(20);
        txtObserva.setMaximumSize(new Dimension(400, 25));
        
        // Fallas iniciales
        JLabel lblFalla = new JLabel("Fallas Reportadas:");
        JComboBox<Fallas> comboFallas = new JComboBox<>();
        for (Fallas falla : listaFallas) {
            comboFallas.addItem(falla);
        }
        comboFallas.setMaximumSize(new Dimension(400, 25));
        
        // Nota: Las causas y acciones se llenarán cuando se termine la orden
        JLabel lblNota = new JLabel("(Las causas y acciones se registrarán al terminar la orden)");
        lblNota.setFont(new Font("Arial", Font.ITALIC, 10));
        
        // Lista de fallas reportadas
        modeloFallasObservadas = new DefaultListModel<>();
        listaFallasObservadas = new JList<>(modeloFallasObservadas);
        scrollFallasObservadas = new JScrollPane(listaFallasObservadas);
        scrollFallasObservadas.setPreferredSize(new Dimension(400, 100));
        scrollFallasObservadas.setMaximumSize(new Dimension(400, 100));
        scrollFallasObservadas.setBorder(BorderFactory.createTitledBorder("Fallas a Reportar"));
        
        // Botones para fallas
        JPanel panelFallas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAgregarFalla = new JButton("Agregar Falla");
        btnAgregarFalla.addActionListener(e -> {
            Fallas fallaSeleccionada = (Fallas) comboFallas.getSelectedItem();
            if (fallaSeleccionada == null) {
                JOptionPane.showMessageDialog(dialog, "Seleccione una falla", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // Crear falla observada temporal sin causas ni acciones (se llenarán al terminar)
            FallasObservadas nuevaFallaObs = new FallasObservadas(fallaSeleccionada, "", "");
            modeloFallasObservadas.addElement(nuevaFallaObs);
        });
        
        JButton btnEliminarFalla = new JButton("Eliminar Falla");
        btnEliminarFalla.addActionListener(e -> eliminarFallaObservada());
        
        panelFallas.add(btnAgregarFalla);
        panelFallas.add(btnEliminarFalla);
        
        // Botones principales
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnCrear = new JButton("Crear");
        btnCrear.addActionListener(e -> {
            crearOrdenCorrectivo(txtIdent, txtFechaEjec, txtObserva);
            dialog.dispose();
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnCrear);
        panelBotones.add(btnCancelar);
        
        // Agregar componentes al panel
        panelPrincipal.add(lblIdent);
        panelPrincipal.add(txtIdent);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblFechaEjec);
        panelPrincipal.add(txtFechaEjec);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblObserva);
        panelPrincipal.add(txtObserva);
        panelPrincipal.add(Box.createVerticalStrut(15));
        panelPrincipal.add(lblFalla);
        panelPrincipal.add(comboFallas);
        panelPrincipal.add(lblNota);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(panelFallas);
        panelPrincipal.add(scrollFallasObservadas);
        panelPrincipal.add(Box.createVerticalStrut(15));
        panelPrincipal.add(panelBotones);
        
        JScrollPane scrollPane = new JScrollPane(panelPrincipal);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }
    
    // Función para crear una orden correctiva
    private void crearOrdenCorrectivo(JTextField txtIdent, JTextField txtFechaEjec, JTextField txtObserva) {
        List<String> errores = new ArrayList<>();
        
        String idEquipoStr = txtIdent.getText().trim();
        String fechaEjecStr = txtFechaEjec.getText().trim();
        String observaciones = txtObserva.getText().trim();
        
        // Validaciones
        if (idEquipoStr.isEmpty()) {
            errores.add("Debe ingresar la identificación del equipo");
        } else if (!esNumero(idEquipoStr)) {
            errores.add("La identificación debe ser un número válido");
        }
        
        if (fechaEjecStr.isEmpty()) {
            errores.add("La fecha de ejecución es obligatoria");
        } else if (!esFechaValida(fechaEjecStr)) {
            errores.add("La fecha de ejecución debe tener formato válido (yyyy-MM-dd)");
        }
        
        if (observaciones.isEmpty()) {
            errores.add("Las observaciones son obligatorias");
        }
        
        if (!errores.isEmpty()) {
            String mensajeError = "Errores de validación:\n\n" + String.join("\n", errores);
            JOptionPane.showMessageDialog(null, mensajeError, "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int idEquipo = Integer.parseInt(idEquipoStr);
        Equipos equipo = buscarEquipoPorId(idEquipo);
        
        if (equipo == null) {
            JOptionPane.showMessageDialog(null, "No se encontró el equipo con ID: " + idEquipo, 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Obtener lista de fallas reportadas
        List<FallasObservadas> fallasReportadas = new ArrayList<>();
        for (int i = 0; i < modeloFallasObservadas.size(); i++) {
            fallasReportadas.add(modeloFallasObservadas.getElementAt(i));
        }
        
        // Generar ID único
        int nuevoId = calcularProximoIdOrdenCorrectivo();
        
        // Crear orden
        OrdenesTrabajoCorrectivo nuevaOrden = new OrdenesTrabajoCorrectivo(
            nuevoId,
            equipo,
            LocalDate.now(),
            LocalDate.parse(fechaEjecStr),
            observaciones,
            fallasReportadas
        );
        
        listaOrdenesCorrectivo.add(nuevaOrden);
        guardarOrdenesCorrectivo();
        modeloFallasObservadas.clear();
        
        JOptionPane.showMessageDialog(null, 
            "Orden #" + nuevoId + " creada correctamente\n" +
            "Equipo: " + equipo.getDescripcion() + "\n" +
            "Fecha de ejecución: " + fechaEjecStr,
            "Orden Creada", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Función para calcular el próximo ID de orden correctiva
    private int calcularProximoIdOrdenCorrectivo() {
        int maxId = 0;
        for (OrdenesTrabajoCorrectivo orden : listaOrdenesCorrectivo) {
            if (orden.getIdOrden() > maxId) {
                maxId = orden.getIdOrden();
            }
        }
        return maxId + 1;
    }
    
    // Función para buscar equipo por ID
    private Equipos buscarEquipoPorId(int id) {
        for (Equipos equipo : equipos) {
            if (equipo.getIdentificacion() == id) {
                return equipo;
            }
        }
        return null;
    }
    
    // Ventana modal para iniciar una orden correctiva
    private void ventanaIniciarOrdenCorrec(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Iniciar Orden de Trabajo Correctivo", true);
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblIdOrden = new JLabel("ID de la Orden:");
        lblIdOrden.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtIdOrden = new JTextField(20);
        txtIdOrden.setMaximumSize(new Dimension(300, 25));
        txtIdOrden.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnIniciar = new JButton("Iniciar");
        btnIniciar.addActionListener(e -> {
            iniciarOrdenCorrectivo(txtIdOrden);
            dialog.dispose();
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnIniciar);
        panelBotones.add(btnCancelar);
        
        panel.add(lblIdOrden);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtIdOrden);
        panel.add(Box.createVerticalStrut(20));
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // Función para iniciar orden correctiva
    private void iniciarOrdenCorrectivo(JTextField txtIdOrden) {
        String idOrdenStr = txtIdOrden.getText().trim();
        
        if (idOrdenStr.isEmpty() || !esNumero(idOrdenStr)) {
            JOptionPane.showMessageDialog(null, "Ingrese un ID de orden válido", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int idOrden = Integer.parseInt(idOrdenStr);
        OrdenesTrabajoCorrectivo orden = buscarOrdenCorrectivoPorId(idOrden);
        
        if (orden == null) {
            JOptionPane.showMessageDialog(null, "No se encontró la orden #" + idOrden, 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!"PENDIENTE".equals(orden.getEstado())) {
            JOptionPane.showMessageDialog(null, 
                "La orden debe estar en estado PENDIENTE para poder iniciarla.\nEstado actual: " + orden.getEstado(),
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        orden.iniciarOrden();
        guardarOrdenesCorrectivo();
        
        JOptionPane.showMessageDialog(null, 
            "Orden #" + orden.getIdOrden() + " iniciada correctamente\n" +
            "Equipo: " + orden.getEquipo().getDescripcion() + "\n" +
            "Fecha de inicio: " + orden.getFechaInicio() + "\n" +
            "Estado: " + orden.getEstado(), 
            "Orden Iniciada", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Función para buscar orden correctiva por ID
    private OrdenesTrabajoCorrectivo buscarOrdenCorrectivoPorId(int id) {
        for (OrdenesTrabajoCorrectivo orden : listaOrdenesCorrectivo) {
            if (orden.getIdOrden() == id) {
                return orden;
            }
        }
        return null;
    }
    
    // Ventana modal para terminar una orden correctiva
    private void ventanaTerminarOrdenCorrec(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Terminar Orden de Trabajo Correctivo", true);
        dialog.setSize(600, 800);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // ID de la orden
        JLabel lblIdOrden = new JLabel("ID de la Orden:");
        JTextField txtIdOrden = new JTextField(20);
        txtIdOrden.setMaximumSize(new Dimension(500, 25));
        
        // Fecha de finalización
        JLabel lblFechaFin = new JLabel("Fecha de Finalización (yyyy-MM-dd):");
        JTextField txtFechaFin = new JTextField(20);
        txtFechaFin.setMaximumSize(new Dimension(500, 25));
        
        // Horas de trabajo
        JLabel lblHoras = new JLabel("Horas de Trabajo:");
        JTextField txtHoras = new JTextField(20);
        txtHoras.setMaximumSize(new Dimension(500, 25));
        
        // Costo de mano de obra
        JLabel lblCostoMano = new JLabel("Costo de Mano de Obra:");
        JTextField txtCostoMano = new JTextField(20);
        txtCostoMano.setMaximumSize(new Dimension(500, 25));
        
        // Costo de equipo y materiales
        JLabel lblCostoEqui = new JLabel("Costo de Equipo y Materiales:");
        JTextField txtCostoEqui = new JTextField(20);
        txtCostoEqui.setMaximumSize(new Dimension(500, 25));
        
        // Observaciones finales
        JLabel lblObservaFinal = new JLabel("Observaciones Finales:");
        JTextField txtObservaFinal = new JTextField(20);
        txtObservaFinal.setMaximumSize(new Dimension(500, 25));
        
        // === SECCIÓN FALLAS REPORTADAS (completar causas y acciones) ===
        JLabel lblFallasReportadas = new JLabel("Fallas Reportadas - Completar Causas y Acciones:");
        lblFallasReportadas.setFont(new Font("Arial", Font.BOLD, 12));
        
        JComboBox<Fallas> comboFallasReport = new JComboBox<>();
        for (Fallas falla : listaFallas) {
            comboFallasReport.addItem(falla);
        }
        comboFallasReport.setMaximumSize(new Dimension(500, 25));
        
        JLabel lblCausasReport = new JLabel("Causas:");
        JTextField txtCausasReport = new JTextField(20);
        txtCausasReport.setMaximumSize(new Dimension(500, 25));
        
        JLabel lblAccionesReport = new JLabel("Acciones Tomadas:");
        JTextField txtAccionesReport = new JTextField(20);
        txtAccionesReport.setMaximumSize(new Dimension(500, 25));
        
        DefaultListModel<FallasObservadas> modeloFallasReportadas = new DefaultListModel<>();
        JList<FallasObservadas> listaFallasReportadas = new JList<>(modeloFallasReportadas);
        JScrollPane scrollFallasReportadas = new JScrollPane(listaFallasReportadas);
        scrollFallasReportadas.setPreferredSize(new Dimension(500, 80));
        scrollFallasReportadas.setMaximumSize(new Dimension(500, 80));
        scrollFallasReportadas.setBorder(BorderFactory.createTitledBorder("Fallas Reportadas"));
        
        JPanel panelBtnFallasReport = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAgregarFallaReport = new JButton("Agregar/Actualizar");
        btnAgregarFallaReport.addActionListener(e -> {
            Fallas f = (Fallas) comboFallasReport.getSelectedItem();
            String causas = txtCausasReport.getText().trim();
            String acciones = txtAccionesReport.getText().trim();
            
            if (f == null || causas.isEmpty() || acciones.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            modeloFallasReportadas.addElement(new FallasObservadas(f, causas, acciones));
            txtCausasReport.setText("");
            txtAccionesReport.setText("");
        });
        
        JButton btnEliminarFallaReport = new JButton("Eliminar");
        btnEliminarFallaReport.addActionListener(e -> {
            int idx = listaFallasReportadas.getSelectedIndex();
            if (idx != -1) modeloFallasReportadas.remove(idx);
        });
        
        panelBtnFallasReport.add(btnAgregarFallaReport);
        panelBtnFallasReport.add(btnEliminarFallaReport);
        
        // === SECCIÓN FALLAS ENCONTRADAS (nuevas) ===
        JLabel lblFallasEncontradas = new JLabel("Fallas Encontradas Durante el Trabajo:");
        lblFallasEncontradas.setFont(new Font("Arial", Font.BOLD, 12));
        
        JComboBox<Fallas> comboFallasEnc = new JComboBox<>();
        for (Fallas falla : listaFallas) {
            comboFallasEnc.addItem(falla);
        }
        comboFallasEnc.setMaximumSize(new Dimension(500, 25));
        
        JLabel lblCausasEnc = new JLabel("Causas:");
        JTextField txtCausasEnc = new JTextField(20);
        txtCausasEnc.setMaximumSize(new Dimension(500, 25));
        
        JLabel lblAccionesEnc = new JLabel("Acciones Tomadas:");
        JTextField txtAccionesEnc = new JTextField(20);
        txtAccionesEnc.setMaximumSize(new Dimension(500, 25));
        
        DefaultListModel<FallasObservadas> modeloFallasEncontradas = new DefaultListModel<>();
        JList<FallasObservadas> listaFallasEncontradas = new JList<>(modeloFallasEncontradas);
        JScrollPane scrollFallasEncontradas = new JScrollPane(listaFallasEncontradas);
        scrollFallasEncontradas.setPreferredSize(new Dimension(500, 80));
        scrollFallasEncontradas.setMaximumSize(new Dimension(500, 80));
        scrollFallasEncontradas.setBorder(BorderFactory.createTitledBorder("Fallas Encontradas"));
        
        JPanel panelBtnFallasEnc = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAgregarFallaEnc = new JButton("Agregar");
        btnAgregarFallaEnc.addActionListener(e -> {
            Fallas f = (Fallas) comboFallasEnc.getSelectedItem();
            String causas = txtCausasEnc.getText().trim();
            String acciones = txtAccionesEnc.getText().trim();
            
            if (f == null || causas.isEmpty() || acciones.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            modeloFallasEncontradas.addElement(new FallasObservadas(f, causas, acciones));
            txtCausasEnc.setText("");
            txtAccionesEnc.setText("");
        });
        
        JButton btnEliminarFallaEnc = new JButton("Eliminar");
        btnEliminarFallaEnc.addActionListener(e -> {
            int idx = listaFallasEncontradas.getSelectedIndex();
            if (idx != -1) modeloFallasEncontradas.remove(idx);
        });
        
        panelBtnFallasEnc.add(btnAgregarFallaEnc);
        panelBtnFallasEnc.add(btnEliminarFallaEnc);
        
        // Botones principales
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnTerminar = new JButton("Terminar");
        btnTerminar.addActionListener(e -> {
            terminarOrdenCorrectivo(txtIdOrden, txtFechaFin, txtHoras, txtCostoMano, 
                txtCostoEqui, txtObservaFinal, modeloFallasReportadas, modeloFallasEncontradas);
            dialog.dispose();
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnTerminar);
        panelBotones.add(btnCancelar);
        
        // Agregar todos los componentes
        panelPrincipal.add(lblIdOrden);
        panelPrincipal.add(txtIdOrden);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblFechaFin);
        panelPrincipal.add(txtFechaFin);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblHoras);
        panelPrincipal.add(txtHoras);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblCostoMano);
        panelPrincipal.add(txtCostoMano);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblCostoEqui);
        panelPrincipal.add(txtCostoEqui);
        panelPrincipal.add(Box.createVerticalStrut(10));
        panelPrincipal.add(lblObservaFinal);
        panelPrincipal.add(txtObservaFinal);
        panelPrincipal.add(Box.createVerticalStrut(15));
        
        // Fallas reportadas
        panelPrincipal.add(lblFallasReportadas);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(new JLabel("Falla:"));
        panelPrincipal.add(comboFallasReport);
        panelPrincipal.add(lblCausasReport);
        panelPrincipal.add(txtCausasReport);
        panelPrincipal.add(lblAccionesReport);
        panelPrincipal.add(txtAccionesReport);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(panelBtnFallasReport);
        panelPrincipal.add(scrollFallasReportadas);
        panelPrincipal.add(Box.createVerticalStrut(15));
        
        // Fallas encontradas
        panelPrincipal.add(lblFallasEncontradas);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(new JLabel("Falla:"));
        panelPrincipal.add(comboFallasEnc);
        panelPrincipal.add(lblCausasEnc);
        panelPrincipal.add(txtCausasEnc);
        panelPrincipal.add(lblAccionesEnc);
        panelPrincipal.add(txtAccionesEnc);
        panelPrincipal.add(Box.createVerticalStrut(5));
        panelPrincipal.add(panelBtnFallasEnc);
        panelPrincipal.add(scrollFallasEncontradas);
        panelPrincipal.add(Box.createVerticalStrut(15));
        
        panelPrincipal.add(panelBotones);
        
        JScrollPane scrollPane = new JScrollPane(panelPrincipal);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }
    
    // Función para terminar orden correctiva
    private void terminarOrdenCorrectivo(JTextField txtIdOrden, JTextField txtFechaFin,
                                         JTextField txtHoras, JTextField txtCostoMano,
                                         JTextField txtCostoEqui, JTextField txtObserva,
                                         DefaultListModel<FallasObservadas> modeloReportadas,
                                         DefaultListModel<FallasObservadas> modeloEncontradas) {
        List<String> errores = new ArrayList<>();
        
        String idOrdenStr = txtIdOrden.getText().trim();
        String fechaFin = txtFechaFin.getText().trim();
        String horas = txtHoras.getText().trim();
        String costoMano = txtCostoMano.getText().trim();
        String costoEqui = txtCostoEqui.getText().trim();
        String observa = txtObserva.getText().trim();
        
        // Validaciones
        if (idOrdenStr.isEmpty() || !esNumero(idOrdenStr)) {
            errores.add("Ingrese un ID de orden válido");
        }
        if (fechaFin.isEmpty() || !esFechaValida(fechaFin)) {
            errores.add("La fecha de finalización es obligatoria y debe ser válida");
        }
        if (horas.isEmpty() || !esNumeroDecimal(horas) || Float.parseFloat(horas) <= 0) {
            errores.add("Las horas de trabajo deben ser mayores a 0");
        }
        if (costoMano.isEmpty() || !esNumero(costoMano)) {
            errores.add("El costo de mano de obra debe ser un número válido");
        }
        if (costoEqui.isEmpty() || !esNumero(costoEqui)) {
            errores.add("El costo de equipo y materiales debe ser un número válido");
        }
        if (observa.isEmpty()) {
            errores.add("Las observaciones finales son obligatorias");
        }
        
        if (!errores.isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "Errores de validación:\n\n" + String.join("\n", errores),
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int idOrden = Integer.parseInt(idOrdenStr);
        OrdenesTrabajoCorrectivo orden = buscarOrdenCorrectivoPorId(idOrden);
        
        if (orden == null) {
            JOptionPane.showMessageDialog(null, "No se encontró la orden #" + idOrden,
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!"EN_PROCESO".equals(orden.getEstado())) {
            JOptionPane.showMessageDialog(null, 
                "La orden debe estar EN_PROCESO.\nEstado actual: " + orden.getEstado(),
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Obtener listas de fallas
        List<FallasObservadas> fallasReportadas = new ArrayList<>();
        for (int i = 0; i < modeloReportadas.size(); i++) {
            fallasReportadas.add(modeloReportadas.getElementAt(i));
        }
        
        List<FallasObservadas> fallasEncontradas = new ArrayList<>();
        for (int i = 0; i < modeloEncontradas.size(); i++) {
            fallasEncontradas.add(modeloEncontradas.getElementAt(i));
        }
        
        orden.finalizarOrden(
            LocalDate.parse(fechaFin),
            Float.parseFloat(horas),
            Integer.parseInt(costoMano),
            Integer.parseInt(costoEqui),
            observa,
            fallasReportadas,
            fallasEncontradas
        );
        
        guardarOrdenesCorrectivo();
        
        JOptionPane.showMessageDialog(null, 
            "Orden #" + orden.getIdOrden() + " terminada correctamente",
            "Orden Terminada", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Ventana modal para cancelar una orden correctiva
    private void ventanaCancelarOrdenCorrec(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Cancelar Orden de Trabajo Correctivo", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblIdOrden = new JLabel("ID de la Orden:");
        lblIdOrden.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtIdOrden = new JTextField(20);
        txtIdOrden.setMaximumSize(new Dimension(300, 25));
        txtIdOrden.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblMotivo = new JLabel("Motivo de Cancelación:");
        lblMotivo.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtMotivo = new JTextField(20);
        txtMotivo.setMaximumSize(new Dimension(300, 25));
        txtMotivo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnCancelarOrden = new JButton("Cancelar Orden");
        btnCancelarOrden.addActionListener(e -> {
            cancelarOrdenCorrectivo(txtIdOrden, txtMotivo);
            dialog.dispose();
        });
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnCancelarOrden);
        panelBotones.add(btnCerrar);
        
        panel.add(lblIdOrden);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtIdOrden);
        panel.add(Box.createVerticalStrut(15));
        panel.add(lblMotivo);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtMotivo);
        panel.add(Box.createVerticalStrut(20));
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // Función para cancelar orden correctiva
    private void cancelarOrdenCorrectivo(JTextField txtIdOrden, JTextField txtMotivo) {
        String idOrdenStr = txtIdOrden.getText().trim();
        String motivo = txtMotivo.getText().trim();
        
        if (idOrdenStr.isEmpty() || !esNumero(idOrdenStr)) {
            JOptionPane.showMessageDialog(null, "Ingrese un ID de orden válido",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (motivo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El motivo de cancelación es obligatorio",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int idOrden = Integer.parseInt(idOrdenStr);
        OrdenesTrabajoCorrectivo orden = buscarOrdenCorrectivoPorId(idOrden);
        
        if (orden == null) {
            JOptionPane.showMessageDialog(null, "No se encontró la orden #" + idOrden,
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if ("TERMINADA".equals(orden.getEstado()) || "CANCELADA".equals(orden.getEstado())) {
            JOptionPane.showMessageDialog(null, 
                "No se puede cancelar una orden " + orden.getEstado(),
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        orden.cancelarOrden(motivo);
        guardarOrdenesCorrectivo();
        
        JOptionPane.showMessageDialog(null, 
            "Orden #" + orden.getIdOrden() + " cancelada correctamente\n" +
            "Motivo: " + motivo + "\n" +
            "Fecha de cancelación: " + orden.getFechaCancelacion(),
            "Orden Cancelada", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Ventana modal para consultar órdenes correctivas
    private void ventanaConsultarOrdenesCorrec(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Consultar Órdenes de Trabajo Correctivo", true);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblIdOrden = new JLabel("ID de la Orden:");
        lblIdOrden.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField txtIdOrden = new JTextField(20);
        txtIdOrden.setMaximumSize(new Dimension(500, 25));
        txtIdOrden.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.addActionListener(e -> {
            String idStr = txtIdOrden.getText().trim();
            if (idStr.isEmpty() || !esNumero(idStr)) {
                JOptionPane.showMessageDialog(dialog, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int id = Integer.parseInt(idStr);
            OrdenesTrabajoCorrectivo orden = buscarOrdenCorrectivoPorId(id);
            
            if (orden == null) {
                JOptionPane.showMessageDialog(dialog, "No se encontró la orden #" + id, 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            StringBuilder detalle = new StringBuilder();
            detalle.append("Orden #").append(orden.getIdOrden()).append("\n");
            detalle.append("Equipo: ").append(orden.getEquipo().getDescripcion()).append("\n");
            detalle.append("Estado: ").append(orden.getEstado()).append("\n");
            detalle.append("Fecha orden: ").append(orden.getFechaOrden()).append("\n");
            detalle.append("Fecha ejecución: ").append(orden.getFechaEjecucion()).append("\n");
            detalle.append("Fecha inicio: ").append(orden.getFechaInicio()).append("\n");
            detalle.append("Fecha finalización: ").append(orden.getFechaFinalizacion()).append("\n");
            detalle.append("Horas: ").append(orden.getHorasTrabajo()).append("\n");
            detalle.append("Costo mano de obra: ").append(orden.getCostoManoObra()).append("\n");
            detalle.append("Costo materiales: ").append(orden.getCostoMateriales()).append("\n");
            detalle.append("Observaciones: ").append(orden.getObservaciones()).append("\n");
            detalle.append("Observaciones finales: ").append(orden.getObservacionesFinales()).append("\n");
            detalle.append("\nFallas reportadas: ").append(orden.getListaFallas().size()).append("\n");
            detalle.append("Fallas encontradas: ").append(orden.getFallasEncontradas().size()).append("\n");
            
            if (orden.getFechaCancelacion() != null) {
                detalle.append("\nCancelada el: ").append(orden.getFechaCancelacion()).append("\n");
                detalle.append("Motivo: ").append(orden.getMotivoCancelacion());
            }
            
            JOptionPane.showMessageDialog(dialog, detalle.toString(), 
                "Detalle de Orden", JOptionPane.INFORMATION_MESSAGE);
        });
        
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnConsultar);
        panelBotones.add(btnCerrar);
        
        panel.add(lblIdOrden);
        panel.add(Box.createVerticalStrut(5));
        panel.add(txtIdOrden);
        panel.add(Box.createVerticalStrut(15));
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void registrarFallaNueva(JTextField txtIdent, JTextField txtDescripcion){
    String identIngresado = txtIdent.getText().trim();
    String descripIngre = txtDescripcion.getText().trim();
    //Validaciones del número de tarea ingresado
    if (identIngresado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(identIngresado)) {
        JOptionPane.showMessageDialog(null, "La identificación debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Validaciones de la descripción
    if (descripIngre.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una descripción de falla","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    // Validar que no sea solo números
    if (descripIngre.matches("^[0-9]+$")) {
        JOptionPane.showMessageDialog(null, "La descripción debe ser con caracteres validos");
        return;
    }
    
    // Validar que no sea solo espacios
    if (descripIngre.matches("^\\s+$")) {
        JOptionPane.showMessageDialog(null,"La descripción debe ser con caracteres validos");
        return;
    }
    int ident = Integer.parseInt(identIngresado);
    boolean encontrado = false;
    // Validar que no exista ya una falla con la misma identificación
    for (Fallas falla : listaFallas) {
        if (falla.getIdentFalla() == ident) {
            encontrado = true;
            break;
        }
    }
    //Validar que no haya una tarea con ese número de tarea.
    if (encontrado){
        JOptionPane.showMessageDialog(null, "Ya hay una falla registrada con esa identificación","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    Fallas nuevaFalla = new Fallas(
        ident,                          
        descripIngre                               
    );
    
    listaFallas.add(nuevaFalla);
    guardarFallas();
    limpiarCamposTarea(txtIdent,txtDescripcion);
    }
    /*
    Función para consultar las tareas
    */
    private void consultarFalla(JTextField txtIdent, JTextField txtDescripcion){
    String ident = txtIdent.getText().trim();
    //Primero se valida que el campo no este vacio
    if (ident.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(ident)) {
        JOptionPane.showMessageDialog(null, "La identificación de la falla debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int identFalla = Integer.parseInt(ident);
    for (Fallas falla : listaFallas) {
        if (falla.getIdentFalla() == identFalla) {
            // Campos de texto
            txtIdent.setText(String.valueOf(falla.getIdentFalla()));
            txtDescripcion.setText(falla.getDescFalla());
            return;
    }       
        }
    JOptionPane.showMessageDialog(null, "No hay ninguna falla registrada con esa identificación","Error", JOptionPane.ERROR_MESSAGE);
    }
    /*
    Función para modificar una tarea.
    */
    private void modificarFalla(JTextField txtIdent, JTextField txtDescripcion){
    String ident = txtIdent.getText().trim();
    String descripIngre = txtDescripcion.getText().trim();
    //Validaciones del número de tarea ingresado
    if (ident.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!esNumero(ident)) {
        JOptionPane.showMessageDialog(null, "La identificación de la falla debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Validaciones de la descripción
    if (descripIngre.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una descripción de falla","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    // Validar que no sea solo números
    if (descripIngre.matches("^[0-9]+$")) {
        JOptionPane.showMessageDialog(null, "La descripción debe ser con caracteres validos");
        return;
    }
    
    // Validar que no sea solo espacios
    if (descripIngre.matches("^\\s+$")) {
        JOptionPane.showMessageDialog(null,"La descripción debe ser con caracteres validos");
        return;
    }
    //Validar que no sea con caracteres especiales.
    if (!descripIngre.matches(".*[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ].*")) {
        JOptionPane.showMessageDialog(null,"La descripción debe ser con caracteres validos");
        return;
    }
    int numIdent = Integer.parseInt(ident);
    boolean encontrado = false;
    //Primero se eliminan los datos actuales de ese equipo.
    for (Fallas falla : listaFallas) {
        if (falla.getIdentFalla() == numIdent) {
            listaFallas.remove(falla);
            guardarFallas();
            encontrado = true;
            break;
        }
    }
    //Validar que haya una tarea con ese número de tarea.
    if (!encontrado){
        JOptionPane.showMessageDialog(null, "No hay una falla registrada con ese número","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    Fallas nuevaFalla = new Fallas(
        numIdent,                          
        descripIngre                               
    );
    
    listaFallas.add(nuevaFalla);
    limpiarCamposTarea(txtIdent,txtDescripcion);
    }
    /*
    Función para eliminar la información de una tarea
    */
    private void eliminarFalla(JTextField txtIdent, JTextField txtDescripcion){
    
    String ident = txtIdent.getText().trim();
    //Primero se valida que el campo no este vacio
    if (ident.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor digite una identificación de falla","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    //Para evitar errores al pasarlo a int.
    if (!esNumero(ident)) {
        JOptionPane.showMessageDialog(null, "La identificación de la falla debe ser un número entero válido","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    int numIdent = Integer.parseInt(ident);
    for (Fallas falla : listaFallas) {
        if (falla.getIdentFalla() == numIdent) {
            listaFallas.remove(falla);
            guardarFallas();
            limpiarCamposTarea(txtIdent,txtDescripcion);
    }       return;
        }
    //Si el programa sigue significa que no se encontro ninguna tarea con ese número de tarea.
    JOptionPane.showMessageDialog(null, "No hay ninguna falla registrada con ese número","Error", JOptionPane.ERROR_MESSAGE);
    }
    /*
    Función que despliega una miniventana que permite hacer un pequeño CRUD de las tareas.
    */
    private void crearFallaNueva(){
    // Se crea la ventana
    JFrame ventanaFalla = new JFrame("Gestión de Fallas de los Equipos");
    ventanaFalla.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    ventanaFalla.setSize(400, 300);
    ventanaFalla.setLocationRelativeTo(null);
    
    // Panel principal
    JPanel panelCentral = new JPanel();
    panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
    
    // Título
    JLabel titulo = new JLabel("Fallas de los Equipos", JLabel.CENTER);
    titulo.setFont(new Font("Arial", Font.BOLD, 16));
    titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    // Campos de entrada
    JLabel label1 = new JLabel("Identificación de falla");
    label1.setFont(new Font("Arial", Font.BOLD, 12));
    label1.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JTextField txtIdent = new JTextField(20);
    txtIdent.setMaximumSize(new Dimension(300, 25));
    txtIdent.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel label2 = new JLabel("Descripción de la falla");
    label2.setFont(new Font("Arial", Font.BOLD, 12));
    label2.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JTextField txtDescripcion = new JTextField(20);
    txtDescripcion.setMaximumSize(new Dimension(300, 25));
    txtDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    // Panel para los botones
    JPanel panelBotones = new JPanel();
    panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
    
    // Crear botones
    JButton btnRegistrar = new JButton("Registrar");
    btnRegistrar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            registrarFallaNueva(txtIdent, txtDescripcion);
        }
    });
    JButton btnConsultar = new JButton("Consultar");
    btnConsultar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            consultarFalla(txtIdent, txtDescripcion);
        }
    });
    JButton btnModificar = new JButton("Modificar");
    btnModificar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            modificarFalla(txtIdent, txtDescripcion);
        }
    });
    JButton btnEliminar = new JButton("Eliminar");
    btnEliminar.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            eliminarFalla(txtIdent, txtDescripcion);
        }
    });
    JButton btnVolver = new JButton("Volver");
    btnVolver.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            ventanaFalla.dispose();
            ventanaPrinci();
        }
    });
    
    // Primera fila de botones (Registrar, Consultar, Modificar)
    JPanel panelFila1 = new JPanel();
    panelFila1.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
    panelFila1.add(btnRegistrar);
    panelFila1.add(btnConsultar);
    panelFila1.add(btnModificar);
    
    // Segunda fila de botones (Eliminar, Volver)
    JPanel panelFila2 = new JPanel();
    panelFila2.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
    panelFila2.add(btnEliminar);
    panelFila2.add(btnVolver);
    
    // Agregar paneles de botones al panel principal de botones
    panelBotones.add(panelFila1);
    panelBotones.add(Box.createVerticalStrut(10));
    panelBotones.add(panelFila2);
    
    // Agregar todos los componentes al panel central
    panelCentral.add(Box.createVerticalStrut(15));
    panelCentral.add(titulo);
    panelCentral.add(Box.createVerticalStrut(20));
    panelCentral.add(label1);
    panelCentral.add(Box.createVerticalStrut(5));
    panelCentral.add(txtIdent);
    panelCentral.add(Box.createVerticalStrut(15));
    panelCentral.add(label2);
    panelCentral.add(Box.createVerticalStrut(5));
    panelCentral.add(txtDescripcion);
    panelCentral.add(Box.createVerticalStrut(20));
    panelCentral.add(panelBotones);
    
    // Agregar panel principal a la ventana
    ventanaFalla.add(panelCentral);
    ventanaFalla.setVisible(true);
    }
    /*
    Función que crea la ventana principal
    Usada para tomarse como ejemplo en el resto de las ventanas, contiene los 
    botones para ejecutar las diferentes funciones.
    */
    
    // ==================== SISTEMA DE REPORTES ====================
    
    /*
    Ventana principal para seleccionar el tipo de reporte a generar
    */
    private void ventanaReportes() {
        JFrame ventanaRep = new JFrame("Generar Reportes");
        ventanaRep.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaRep.setSize(700, 550);
        ventanaRep.setLocationRelativeTo(null);
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("Generador de Reportes", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 1, 20, 20));
        
        JButton btnGeneral = new JButton("Reporte General");
        btnGeneral.setFont(new Font("Arial", Font.PLAIN, 14));
        btnGeneral.addActionListener(e -> {
            ventanaRep.dispose();
            ReporteDoblePanel reporte = new ReporteDoblePanel(
                equipos, listaFases, listaOrdenesPreventivo,
                listaOrdenesCorrectivo, listaTareas, listaFallas
            );
            reporte.mostrarReporte();
            ventanaPrinci();
        });
        
        JButton btnInventario = new JButton("Reporte de Inventario de Equipos");
        btnInventario.setFont(new Font("Arial", Font.PLAIN, 14));
        btnInventario.addActionListener(e -> ventanaReporteInventario(ventanaRep));
        
        JButton btnOperaciones = new JButton("Reporte de Operaciones de Mantenimiento");
        btnOperaciones.setFont(new Font("Arial", Font.PLAIN, 14));
        btnOperaciones.addActionListener(e -> ventanaReporteOperaciones(ventanaRep));
        
        JButton btnOrdenes = new JButton("Reporte de Órdenes de Trabajo");
        btnOrdenes.setFont(new Font("Arial", Font.PLAIN, 14));
        btnOrdenes.addActionListener(e -> ventanaReporteOrdenes(ventanaRep));
        
        JButton btnVolver = new JButton("Volver");
        btnVolver.setFont(new Font("Arial", Font.PLAIN, 14));
        btnVolver.addActionListener(e -> {
            ventanaRep.dispose();
            ventanaPrinci();
        });
        
        panelBotones.add(btnGeneral);
        panelBotones.add(btnInventario);
        panelBotones.add(btnOperaciones);
        panelBotones.add(btnOrdenes);
        
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        
        JPanel panelVolver = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelVolver.add(btnVolver);
        panelPrincipal.add(panelVolver, BorderLayout.SOUTH);
        
        ventanaRep.add(panelPrincipal);
        ventanaRep.setVisible(true);
    }
    
    // Ventana para seleccionar opciones del reporte de inventario
    private void ventanaReporteInventario(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Reporte de Inventario", true);
        dialog.setSize(500, 350);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblOpcion = new JLabel("Seleccione opción de impresión:");
        JRadioButton rb1 = new JRadioButton("Un equipo (sin componentes)", true);
        JRadioButton rb2 = new JRadioButton("Un equipo (con tareas del sistema)");
        JRadioButton rb3 = new JRadioButton("Todos los equipos (con tareas del sistema)");
        
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rb1);
        grupo.add(rb2);
        grupo.add(rb3);
        
        // ComboBox para seleccionar equipo
        JLabel lblEquipo = new JLabel("Seleccione un equipo:");
        JComboBox<Equipos> comboEquipos = new JComboBox<>();
        for (Equipos e : equipos) {
            comboEquipos.addItem(e);
        }
        comboEquipos.setEnabled(true);
        
        // Listener para habilitar/deshabilitar el combo
        ItemListener listenerOpcion = e -> {
            boolean habilitarCombo = rb1.isSelected() || rb2.isSelected();
            comboEquipos.setEnabled(habilitarCombo);
            lblEquipo.setEnabled(habilitarCombo);
        };
        rb1.addItemListener(listenerOpcion);
        rb2.addItemListener(listenerOpcion);
        rb3.addItemListener(listenerOpcion);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnGenerar = new JButton("Generar PDF");
        btnGenerar.addActionListener(e -> {
            int opcion = rb1.isSelected() ? 1 : rb2.isSelected() ? 2 : 3;
            
            if ((opcion == 1 || opcion == 2) && equipos.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "No hay equipos registrados", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (opcion == 1 || opcion == 2) {
                List<Equipos> equipoSeleccionado = new ArrayList<>();
                equipoSeleccionado.add((Equipos) comboEquipos.getSelectedItem());
                generarReporteInventario(opcion, equipoSeleccionado);
            } else {
                generarReporteInventario(opcion, equipos);
            }
            dialog.dispose();
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnGenerar);
        panelBotones.add(btnCancelar);
        
        panel.add(lblOpcion);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rb1);
        panel.add(rb2);
        panel.add(rb3);
        panel.add(Box.createVerticalStrut(15));
        panel.add(lblEquipo);
        panel.add(comboEquipos);
        panel.add(Box.createVerticalGlue());
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // Ventana para seleccionar opciones del reporte de operaciones
    private void ventanaReporteOperaciones(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Reporte de Operaciones", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblOpcion = new JLabel("Seleccione opción de impresión:");
        JRadioButton rb1 = new JRadioButton("Un equipo (sin componentes)", true);
        JRadioButton rb2 = new JRadioButton("Un equipo (con tareas del sistema)");
        JRadioButton rb3 = new JRadioButton("Todos los equipos (con tareas del sistema)");
        
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rb1);
        grupo.add(rb2);
        grupo.add(rb3);
        
        // ComboBox para seleccionar equipo
        JLabel lblEquipo = new JLabel("Seleccione un equipo:");
        JComboBox<Equipos> comboEquipos = new JComboBox<>();
        for (Equipos e : equipos) {
            comboEquipos.addItem(e);
        }
        comboEquipos.setEnabled(true);
        
        // Listener para habilitar/deshabilitar el combo
        ItemListener listenerOpcion = e -> {
            boolean habilitarCombo = rb1.isSelected() || rb2.isSelected();
            comboEquipos.setEnabled(habilitarCombo);
            lblEquipo.setEnabled(habilitarCombo);
        };
        rb1.addItemListener(listenerOpcion);
        rb2.addItemListener(listenerOpcion);
        rb3.addItemListener(listenerOpcion);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnGenerar = new JButton("Generar PDF");
        btnGenerar.addActionListener(e -> {
            int opcion = rb1.isSelected() ? 1 : rb2.isSelected() ? 2 : 3;
            
            if ((opcion == 1 || opcion == 2) && equipos.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "No hay equipos registrados", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (opcion == 1 || opcion == 2) {
                List<Equipos> equipoSeleccionado = new ArrayList<>();
                equipoSeleccionado.add((Equipos) comboEquipos.getSelectedItem());
                generarReporteOperaciones(opcion, equipoSeleccionado);
            } else {
                generarReporteOperaciones(opcion, equipos);
            }
            dialog.dispose();
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnGenerar);
        panelBotones.add(btnCancelar);
        
        panel.add(lblOpcion);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rb1);
        panel.add(rb2);
        panel.add(rb3);
        panel.add(Box.createVerticalStrut(15));
        panel.add(lblEquipo);
        panel.add(comboEquipos);
        panel.add(Box.createVerticalGlue());
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // Ventana para seleccionar opciones del reporte de órdenes
    private void ventanaReporteOrdenes(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Reporte de Órdenes de Trabajo", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(parent);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Estado de órdenes
        JLabel lblEstado = new JLabel("Estado de las órdenes:");
        JRadioButton rbEstadoPendientes = new JRadioButton("Pendientes", true);
        JRadioButton rbEstadoTerminadas = new JRadioButton("Terminadas");
        JRadioButton rbEstadoCanceladas = new JRadioButton("Canceladas");
        JRadioButton rbEstadoTodas = new JRadioButton("Todas");
        
        ButtonGroup grupoEstado = new ButtonGroup();
        grupoEstado.add(rbEstadoPendientes);
        grupoEstado.add(rbEstadoTerminadas);
        grupoEstado.add(rbEstadoCanceladas);
        grupoEstado.add(rbEstadoTodas);
        
        // Tipo de órdenes
        JLabel lblTipo = new JLabel("Órdenes incluidas:");
        JRadioButton rbTipoPreventivo = new JRadioButton("Mantenimiento preventivo", true);
        JRadioButton rbTipoCorrectivo = new JRadioButton("Mantenimiento correctivo");
        JRadioButton rbTipoAmbos = new JRadioButton("Ambos");
        
        ButtonGroup grupoTipo = new ButtonGroup();
        grupoTipo.add(rbTipoPreventivo);
        grupoTipo.add(rbTipoCorrectivo);
        grupoTipo.add(rbTipoAmbos);
        
        // Fechas
        JLabel lblFechas = new JLabel("Fechas (yyyy-MM-dd):");
        JTextField txtDesde = new JTextField("2020-01-01", 20);
        JTextField txtHasta = new JTextField("2099-12-31", 20);
        
        JPanel panelFechas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFechas.add(new JLabel("Desde:"));
        panelFechas.add(txtDesde);
        panelFechas.add(new JLabel("Hasta:"));
        panelFechas.add(txtHasta);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnGenerar = new JButton("Generar PDF");
        btnGenerar.addActionListener(e -> {
            int opcionEstado = rbEstadoPendientes.isSelected() ? 1 : 
                              rbEstadoTerminadas.isSelected() ? 2 :
                              rbEstadoCanceladas.isSelected() ? 3 : 4;
            int opcionTipo = rbTipoPreventivo.isSelected() ? 1 :
                            rbTipoCorrectivo.isSelected() ? 2 : 3;
            
            try {
                LocalDate desde = LocalDate.parse(txtDesde.getText().trim());
                LocalDate hasta = LocalDate.parse(txtHasta.getText().trim());
                generarReporteOrdenes(opcionEstado, opcionTipo, desde, hasta);
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error en formato de fechas. Use yyyy-MM-dd", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());
        
        panelBotones.add(btnGenerar);
        panelBotones.add(btnCancelar);
        
        panel.add(lblEstado);
        panel.add(rbEstadoPendientes);
        panel.add(rbEstadoTerminadas);
        panel.add(rbEstadoCanceladas);
        panel.add(rbEstadoTodas);
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblTipo);
        panel.add(rbTipoPreventivo);
        panel.add(rbTipoCorrectivo);
        panel.add(rbTipoAmbos);
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblFechas);
        panel.add(panelFechas);
        panel.add(Box.createVerticalGlue());
        panel.add(panelBotones);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    // Funciones para generar reportes
    private void generarReporteInventario(int opcion, List<Equipos> equiposAMostrar) {
        try {
            String rutaSalida = System.getProperty("user.home") + "/ReporteInventario.pdf";
            GeneradorReportes generador = new GeneradorReportes();
            generador.generarReporteInventario(rutaSalida, equiposAMostrar, opcion, listaTareas);
            JOptionPane.showMessageDialog(null, "Reporte generado en:\n" + rutaSalida, 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al generar el reporte: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void generarReporteOperaciones(int opcion, List<Equipos> equiposAMostrar) {
        try {
            String rutaSalida = System.getProperty("user.home") + "/ReporteOperaciones.pdf";
            GeneradorReportes generador = new GeneradorReportes();
            generador.generarReporteOperacionesMantenimiento(rutaSalida, equiposAMostrar, listaTareas, listaFases,
                listaOrdenesPreventivo, listaOrdenesCorrectivo, opcion);
            JOptionPane.showMessageDialog(null, "Reporte generado en:\n" + rutaSalida,
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al generar el reporte: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void generarReporteOrdenes(int estadoOpcion, int tipoOpcion, LocalDate desde, LocalDate hasta) {
        try {
            String rutaSalida = System.getProperty("user.home") + "/ReporteOrdenes.pdf";
            GeneradorReportes generador = new GeneradorReportes();
            generador.generarReporteOrdenesTrabajo(rutaSalida, listaOrdenesPreventivo, 
                listaOrdenesCorrectivo, estadoOpcion, tipoOpcion, desde, hasta);
            JOptionPane.showMessageDialog(null, "Reporte generado en:\n" + rutaSalida,
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al generar el reporte: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void ventanaPrinci() {
        // Se crea la ventana.
        JFrame ventana = new JFrame("Sistema de Mantenimiento de Equipos");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(900, 500);
        ventana.setLocationRelativeTo(null); 
        
        // Sea crea un panel principal para agregar los elementos.
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Se crea el label del titulo
        JLabel titulo = new JLabel("Sistema de Mantenimiento de Equipos", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        
        
        // Se crea el panel de los botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(2, 3, 20, 20));
        
        // Se crean los 7 botones correspondientes a las funciones del sistema.
        JButton btnRegistrarEquipo = new JButton("Registro de equipos");
        JButton btnProgramaMantenimiento = new JButton("Programa de Mantenimiento Preventivo");
        JButton btnOrdenesMantePreve = new JButton("Órdenes para el mantenimiento preventivo");
        JButton btnAgregarFallas = new JButton("Fallas de los equipos");
        JButton btnOrdenesManteCorrec = new JButton("Órdenes para el mantenimiento correctivo");
        JButton btnReportes = new JButton("Generar Reportes");

        // Se agregan los ActionListener, uno por cada botón.
        btnRegistrarEquipo.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            ventana.dispose();
            registroEquipos(); 
        }
        });
        
        btnProgramaMantenimiento.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventana.dispose();
                ventanaMante(); 
            }
        });
        btnOrdenesMantePreve.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventana.dispose();
                ventanaOrdenesPreve(); 
            }
        });
        btnAgregarFallas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventana.dispose();
                crearFallaNueva();
            }
        });
        btnOrdenesManteCorrec.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventana.dispose();
                ventanaOrdenesCorrec();
            }
        });
        btnReportes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventana.dispose();
                ventanaReportes();
            }
        });
        //Se agregan los botones al panel de botones
        panelBotones.add(btnRegistrarEquipo);
        panelBotones.add(btnProgramaMantenimiento);
        panelBotones.add(btnOrdenesMantePreve);
        panelBotones.add(btnAgregarFallas);
        panelBotones.add(btnOrdenesManteCorrec);
        panelBotones.add(btnReportes);
        
        // Se agrega el label y el panel de botones al panel principal
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        panelPrincipal.add(panelBotones, BorderLayout.CENTER);
        
        //Se agrega el panel principal a los botones
        ventana.add(panelPrincipal);
        
        // La ventana se hace visible
        ventana.setVisible(true);

    }
    /*
    Función para cargar los datos de cada archivo.
    */
    private void cargarTodosLosDatos() {
    cargarTiposEquipo();
    cargarEquipos();
    cargarTareas();
    cargarFallas();
    cargarFases();
    cargarOrdenesPreventivo();
    cargarOrdenesCorrectivo();
    
    System.out.println("Todos los datos cargados correctamente");
    }
    /*
    Función principal
    Llama a la función que muestra la ventana principal.
    */
    public static void main(String[] args) {
    
    SwingUtilities.invokeLater(new Runnable() {
        public void run() {
            Programa2MantenimientoDeEquipos app = new Programa2MantenimientoDeEquipos();
            app.cargarUltimoId();   
            app.cargarTiposEquipo();  
            app.ventanaPrinci(); 
            app.cargarTodosLosDatos();
        }
    });
    }
}
