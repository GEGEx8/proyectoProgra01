/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import modulo.Actividad;
import modulo.Libro;
import modulo.dia;
import vista.*;

public class ControladorPersonaje implements ActionListener {

    private GUI_Personaje per;
    private GUI_MenuPrincipal vista;
    private Libro modeloLibro;

    public ControladorPersonaje(Libro modeloLibro) {
        this.modeloLibro = modeloLibro;
        this.per = new GUI_Personaje();
        this.vista = new GUI_MenuPrincipal();

        per.perListener(this);
        vista.menucinListener(this);
        actualizarBarraProgreso();
    }

    public void mostrarPantallaPersonaje() {
        if (modeloLibro != null && modeloLibro.getJugadorActual() != null) {
            per.setNombrePersonaje(modeloLibro.getJugadorActual().getNombre());
        }
        actualizarBarraProgreso();
        per.setVisible(true);
    }

    private void actualizarBarraProgreso() {
        if (modeloLibro == null) {
            per.actualizarProgresoDia(0, 100, "0%");
            return;
        }

        int totalActividades = 0;
        int respondidas = 0;

        for (int i = 0; i < 5; i++) {
            dia d = modeloLibro.getDia(i);
            if (d != null && d.getActividades() != null) {
                totalActividades += d.getActividades().size();
                for (Actividad act : d.getActividades()) {
                    if (act.isRespondida()) {
                        respondidas++;
                    }
                }
            }
        }

        if (totalActividades == 0) {
            per.actualizarProgresoDia(0, 100, "0%");
            return;
        }

        int porcentaje = (respondidas * 100) / totalActividades;
        per.actualizarProgresoDia(porcentaje, 100, porcentaje + "%");
    }

    private void consultarProgreso() {
        if (modeloLibro == null) {
            per.mostrarMensaje("Progreso", "No hay un libro cargado.");
            return;
        }

        String nombre = modeloLibro.getJugadorActual() != null
                ? modeloLibro.getJugadorActual().getNombre() : "Jugador";
        int aciertos = modeloLibro.getAciertos();
        int errores = modeloLibro.getErrores();
        double porcentajeAciertos = modeloLibro.calcularPorcentaje();

        String resumen = "Jugador: " + nombre + "\n"
                + "Aciertos: " + aciertos + "\n"
                + "Errores: " + errores + "\n"
                + String.format("Efectividad: %.1f%%", porcentajeAciertos) + "\n"
                + modeloLibro.obtenerResumenAgenda();

        per.mostrarMensaje("Consultar progreso", resumen);
    }

    private void mostrarHistorial() {
        if (modeloLibro == null) {
            per.mostrarMensaje("Historial", "No hay historial disponible.");
            return;
        }

        ArrayList<String> historial = modeloLibro.getHistorialDecisiones();
        if (historial.isEmpty()) {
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
        if (modeloLibro == null) {
            return;
        }
        if (per.confirmarReinicio()) {
            modeloLibro.reiniciarIntento();
            actualizarBarraProgreso();
            per.mostrarMensaje("Aventura reiniciada", "El progreso y el historial se reiniciaron.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String op = e.getActionCommand();
        switch (op) {
            case "Progreso":
                consultarProgreso();
                break;
            case "Historial":
                mostrarHistorial();
                break;
            case "Reiniciar":
                reiniciarAventura();
                break;
            case "Menu":
                per.setVisible(false);
                vista.setVisible(true);
                break;
            case "CoContinuar":
                per.setVisible(false);
                break;
            default:
                break;
        }
    }
}
