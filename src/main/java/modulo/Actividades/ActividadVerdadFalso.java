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
public class ActividadVerdadFalso extends Actividad {

    private boolean respuestaCorrecta;

    public ActividadVerdadFalso(String enunciado, String explicacionEducativa, boolean respuestaCorrecta) {
        super(enunciado, explicacionEducativa);
        this.respuestaCorrecta = respuestaCorrecta;
    }

    @Override
    public boolean evaluar(String respuestaUsuario) {
        boolean seleccion = Boolean.parseBoolean(respuestaUsuario.trim());
        boolean correcto = (seleccion == respuestaCorrecta);
        setAcierto(correcto);
        setRespondida(true);
        return correcto;
    }
}
