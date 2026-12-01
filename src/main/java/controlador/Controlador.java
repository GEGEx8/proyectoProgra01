/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import modulo.*;
import vista.*;

/**
 *
 * @author Dell
 */
public class Controlador implements ActionListener {

    private GUI_MenuPrincipal vista = new GUI_MenuPrincipal();
    private GUI_Personaje per = new GUI_Personaje();
    private GUI_Registro re = new GUI_Registro();
    private GUI_MenuNiveles ni = new GUI_MenuNiveles();
    private ControladorLibro controladorLibro = new ControladorLibro();
    private Jugador jugadorActual;

    public Controlador() {
        vista.menucinListener(this);
        per.perListener(this);
        re.ponerNombreListener(this);
        ni.selectorListener(this);
        actualizarProgresoPersonaje();
    }

    public void iniciar() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    public void salida() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(false);
    }

    public void nuevin() {
        vista.setVisible(false);
        re.setLocationRelativeTo(per);
        re.setVisible(true);
    }

    public void continua() {
        vista.setVisible(false);
        if (jugadorActual != null) {
            per.setNombrePersonaje(jugadorActual.getNombre());
        }
        actualizarProgresoPersonaje();
        per.setLocationRelativeTo(null);
        per.setVisible(true);
    }

    public void regresarMenu() {
        per.setVisible(false);
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    public void aceptarNombre() {
        String nombre = re.getTextoNombre();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(re, "Por favor, inserte un nombre.");
            return;
        }

        if (jugadorActual == null) {
            jugadorActual = new Jugador(nombre);
        } else {
            jugadorActual.setNombre(nombre);
        }

        per.setNombrePersonaje(jugadorActual.getNombre());
        re.limpiar();
        re.setVisible(false);
        ni.setLocationRelativeTo(null);
        ni.setVisible(true);
    }

    public void reRegresar() {
        ni.setVisible(false);
        if (jugadorActual != null) {
            per.setNombrePersonaje(jugadorActual.getNombre());
        }
        actualizarProgresoPersonaje();
        per.setLocationRelativeTo(null);
        per.setVisible(true);
    }

    public void continuar() {
        per.setVisible(false);
        ni.setLocationRelativeTo(null);
        ni.setVisible(true);
    }

    public void abrirLunes() {
        controladorLibro.abrirDiaDesdeMenu(ni, jugadorActual, 0);
    }

    public void abrirMartes() {
        controladorLibro.abrirDiaDesdeMenu(ni, jugadorActual, 1);
    }

    public void abrirMiercoles() {
        controladorLibro.abrirDiaDesdeMenu(ni, jugadorActual, 2);
    }

    public void abrirJueves() {
        controladorLibro.abrirDiaDesdeMenu(ni, jugadorActual, 3);
    }

    public void abrirViernes() {
        controladorLibro.abrirDiaDesdeMenu(ni, jugadorActual, 4);
    }

    private Libro obtenerLibroActivo() {
        if (controladorLibro == null) {
            return null;
        }
        return controladorLibro.getModeloLibro();
    }

    private void actualizarProgresoPersonaje() {
        Libro libro = obtenerLibroActivo();
        if (libro == null) {
            per.actualizarProgresoDia(0, 100, "0%");
            per.setTextoProgresoDia("Lunes");
            return;
        }

        int totalActividades = 0;
        int respondidas = 0;
        int maxRespondidasDia = 0;
        String nombreDiaDestacado = libro.getDiaActualObj() != null
                ? libro.getDiaActualObj().getNombreDia() : "Lunes";

        for (int i = 0; i < 5; i++) {
            dia d = libro.getDia(i);
            if (d != null && d.getActividades() != null) {
                int respondidasEnDia = 0;
                totalActividades += d.getActividades().size();
                for (Actividad act : d.getActividades()) {
                    if (act.isRespondida()) {
                        respondidas++;
                        respondidasEnDia++;
                    }
                }
                if (respondidasEnDia > maxRespondidasDia && d.getNombreDia() != null) {
                    maxRespondidasDia = respondidasEnDia;
                    nombreDiaDestacado = d.getNombreDia();
                }
            }
        }

        if (totalActividades == 0) {
            per.actualizarProgresoDia(0, 100, "0%");
            per.setTextoProgresoDia(nombreDiaDestacado);
            return;
        }

        int porcentaje = (respondidas * 100) / totalActividades;
        per.actualizarProgresoDia(porcentaje, 100, porcentaje + "%");
        per.setTextoProgresoDia(nombreDiaDestacado);
    }

    private void consultarProgreso() {
        Libro libro = obtenerLibroActivo();
        if (libro == null) {
            per.mostrarMensaje("Progreso", "Aún no has iniciado actividades en la semana.");
            return;
        }

        String nombre = jugadorActual != null ? jugadorActual.getNombre()
                : (libro.getJugadorActual() != null ? libro.getJugadorActual().getNombre() : "Jugador");
        int aciertos = libro.getAciertos();
        int errores = libro.getErrores();
        double efectividad = libro.calcularPorcentaje();

        String resumen = "Jugador: " + nombre + "\n"
                + "Aciertos: " + aciertos + "\n"
                + "Errores: " + errores + "\n"
                + String.format("Efectividad: %.1f%%", efectividad) + "\n\n"
                + libro.obtenerResumenAgenda();

        per.mostrarMensaje("Consultar progreso", resumen);
    }

    private void mostrarHistorial() {
        Libro libro = obtenerLibroActivo();
        if (libro == null) {
            per.mostrarMensaje("Historial", "Aún no hay historial disponible.");
            return;
        }

        ArrayList<String> historial = libro.getHistorialDecisiones();
        if (historial == null || historial.isEmpty()) {
            per.mostrarMensaje("Historial", "Aún no has evaluado ninguna actividad.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== HISTORIAL DE ACTIVIDADES ===\n\n");
        for (String entrada : historial) {
            sb.append("• ").append(entrada).append("\n");
        }

        per.mostrarMensaje("Historial", sb.toString());
    }

    private void reiniciarAventura() {
        Libro libro = obtenerLibroActivo();
        if (libro == null) {
            per.mostrarMensaje("Reiniciar aventura", "No hay una partida activa para reiniciar.");
            return;
        }

        if (per.confirmarReinicio()) {
            libro.reiniciarIntento();
            actualizarProgresoPersonaje();
            per.mostrarMensaje("Aventura reiniciada", "El progreso y el historial se reiniciaron.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String opi = e.getActionCommand();
        if (opi == null) {
            return;
        }

        switch (opi) {
            case "Iniciar":
                iniciar();
                break;
            case "Nuevo":
                nuevin();
                break;
            case "Continuar":
                continua();
                break;
            case "Salir":
                salida();
                break;
            case "Menu":
                regresarMenu();
                break;
            case "Aceptar":
                aceptarNombre();
                break;
            case "Regresar":
                reRegresar();
                break;
            case "CoContinuar":
                continuar();
                break;
            case "Progreso":
                consultarProgreso();
                break;
            case "Historial":
                mostrarHistorial();
                break;
            case "Reiniciar":
                reiniciarAventura();
                break;
            case "Lunes":
                abrirLunes();
                break;
            case "Martes":
                abrirMartes();
                break;
            case "Miércoles":
                abrirMiercoles();
                break;
            case "Jueves":
                abrirJueves();
                break;
            case "Viernes":
                abrirViernes();
                break;
        }
    }
}