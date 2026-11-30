/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modulo.Actividades;

import modulo.Actividad;

/**
 *
 * @author arlen
 */
public class ActividadSeleccionUnica extends Actividad {

    private String[] opciones;
    private int indiceCorrecto;

    public ActividadSeleccionUnica(String enunciado, String explicacionEducativa, String[] opciones, int indiceCorrecto) {
        super(enunciado, explicacionEducativa);
        this.opciones = opciones;
        this.indiceCorrecto = indiceCorrecto;
    }

    @Override
    public boolean evaluar(String respuestaUsuario) {
        int seleccion = Integer.parseInt(respuestaUsuario.trim());
        boolean correcto = (seleccion == indiceCorrecto);
        setAcierto(correcto);
        setRespondida(true);
        return correcto;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public int getIndiceCorrecto() {
        return indiceCorrecto;
    }

    public void setIndiceCorrecto(int indiceCorrecto) {
        this.indiceCorrecto = indiceCorrecto;
    }

}
