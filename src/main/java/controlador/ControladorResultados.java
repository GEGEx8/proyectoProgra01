/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
/**
 *
 * @author gomez
 */


import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import modulo.Libro;
import vista.GUI_MenuNiveles;
import vista.GUI_resultados;

public class ControladorResultados implements ActionListener {

    private GUI_resultados vistaResultados;
    private GUI_MenuNiveles vistaMenuNiveles;
    private Libro modeloLibro;

    public ControladorResultados(GUI_resultados vistaResultados, GUI_MenuNiveles vistaMenuNiveles, Libro modeloLibro) {
        this.vistaResultados = vistaResultados;
        this.vistaMenuNiveles = vistaMenuNiveles;
        this.modeloLibro = modeloLibro;

        // Conecta los botones de la vista con este controlador
        this.vistaResultados.resultadoListener(this);

        
        cargarDatosFinales();
    }

    // Método sobrescrito de ActionListener: solo contiene el switch con los Strings de los botones
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Volver al menú":
                volverAlMenu();
                break;

            case "Reiniciar todo":
                reiniciarTodo();
                break;
        }
    }

    // --- MÉTODOS SEPARADOS PARA CADA ACCIÓN ---

    private void volverAlMenu() {
        vistaResultados.dispose();
        vistaMenuNiveles.setVisible(true);
    }

    private void reiniciarTodo() {
        modeloLibro.reiniciarIntento();
        vistaResultados.dispose();
        vistaMenuNiveles.setVisible(true);
        JOptionPane.showMessageDialog(
            vistaMenuNiveles,
            "La semana ha sido reiniciada. Puedes comenzar nuevamente desde el Lunes."
        );
    }

   
    public void cargarDatosFinales() {
        vistaResultados.lblJugador.setText("Estudiante: " + modeloLibro.getJugadorActual().getNombre());

        int aciertos = modeloLibro.getAciertos();
        int errores = modeloLibro.getErrores();
        int totalRespondidas = aciertos + errores;
        double porcentaje = modeloLibro.calcularPorcentaje();

        String recomendacion;
        if (porcentaje >= 80.0) {
            recomendacion = "¡Excelente gestión del tiempo! Mantuviste constancia toda la semana y venciste la procrastinación.";
        } else if (porcentaje >= 50.0) {
            recomendacion = "Buen avance, pero aún cedes ante distracciones en algunos días. Refuerza tus bloques de enfoque.";
        } else {
            recomendacion = "La procrastinación ganó esta semana. Intenta dividir tus entregas desde el lunes usando bloques cortos.";
        }

        String reporte = "========================================\n"
                + "Actividades respondidas: " + totalRespondidas + " de 15\n"
                + "Decisiones acertadas (Aciertos): " + aciertos + "\n"
                + "Errores (Procrastinación): " + errores + "\n"
                + String.format("Porcentaje de desempeño: %.1f%%\n", porcentaje)
                + "========================================\n\n"
                + "RECOMENDACIÓN FINAL:\n" + recomendacion + "\n\n"
                + modeloLibro.obtenerResumenAgenda() + "\n"
                + "HISTORIAL DE DECISIONES:\n";

        if (modeloLibro.getHistorialDecisiones().isEmpty()) {
            reporte += "- Aún no has respondido actividades.\n";
        } else {
            for (String registro : modeloLibro.getHistorialDecisiones()) {
                reporte += "- " + registro + "\n";
            }
        }

        vistaResultados.txtResultados.setText(reporte);
        vistaResultados.txtResultados.setCaretPosition(0);
    }
}