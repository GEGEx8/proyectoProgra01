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
public class ActividadRespuestaCorta extends Actividad {

    private String[] palabrasClave;

    public ActividadRespuestaCorta(String enunciado, String explicacionEducativa, String[] palabrasClave) {
        super(enunciado, explicacionEducativa);
        this.palabrasClave = palabrasClave;
    }

    @Override
    public boolean evaluar(String respuestaUsuario) {
        String limpio = respuestaUsuario.trim().toLowerCase();
        boolean correcto = false;

        for (int i = 0; i < palabrasClave.length; i++) {
            if (limpio.contains(palabrasClave[i].toLowerCase())) {
                correcto = true;
                break;
            }
        }

        setAcierto(correcto);
        setRespondida(true);
        return correcto;
    }
}
