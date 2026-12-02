/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import vista.*;
import modulo.*;

/**
 *
 * @author Dell
 */
public class ControladorLibro implements ActionListener {

    private GUI_MenuNiveles nive;
    private GUI_Libro lili = new GUI_Libro();
    private Libro lilbro;

    public ControladorLibro() {
        lili.libroListener(this);
    }
    
    public Libro getModeloLibro() {
    return lilbro;
}

    public void abrirDiaDesdeMenu(GUI_MenuNiveles menuNiveles, Jugador jugador, int indiceDia) {
        this.nive = menuNiveles;
        Jugador jug = (jugador != null) ? jugador : new Jugador("Jugador");
        this.lilbro = new Libro(jug);

        lilbro.iniciarEnDia(indiceDia);
        nive.setVisible(false);
        lili.setModeloLibro(lilbro);
        lili.setLocationRelativeTo(null);
        lili.setVisible(true);
    }

    public void evaluarActividad() {
        if (lilbro == null || !lili.tieneSeleccionUnica()) {
            lili.mostrarRetroalimentacion("Selecciona una opción antes de evaluar.");
            return;
        }

        String resp = lili.obtenerRespuestaSeleccionUnica();
        String retro = lilbro.evaluarRespuesta(resp);
        lili.mostrarRetroalimentacion(retro);
    }

    public void avanzarActividad() {
        if (lilbro == null) {
            return;
        }
        if (lilbro.siguienteActividad()) {
            lili.actualizarPantalla();
            if(lilbro.getDiaActual() > 0){
                switch(lilbro.getDiaActual()){
                    case 1: //martes
                        nive.enableMartes();
                        break;
                    case 2: //miercoles
                        nive.enableMiercoles();
                        break;
                    case 3: //jueves
                        nive.enableJueves();
                        break;
                    case 4:
                        nive.enableViernes();
                        break;
                }
            }
        } else {
            lili.setVisible(false);
            GUI_resultados vistaResultados = new GUI_resultados();
            ControladorResultados controladorResultados = new ControladorResultados(vistaResultados, nive, lilbro);
            vistaResultados.setLocationRelativeTo(null);
            vistaResultados.setVisible(true);
        }
    }

    public void regresarMenu() {
        lili.setVisible(false);
        if (nive != null) {
            nive.setLocationRelativeTo(null);
            nive.setVisible(true);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        switch (s) {
            case "Evaluar":
                evaluarActividad();
                break;
            case "Siguiente":
                avanzarActividad();
                break;
            case "Regresar":
                regresarMenu();
                break;
        }
    }
}