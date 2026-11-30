/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modulo;

/**
 *
 * @author arlen
 */
public abstract class Actividad implements Evaluacion {

    private String enunciado;
    private String explicacionEducativa;
    private boolean respondida;
    private boolean acierto;

    public Actividad(String enunciado, String explicacionEducativa) {
        this.enunciado = enunciado;
        this.explicacionEducativa = explicacionEducativa;
        this.respondida = false;
        this.acierto = false;
    }

    @Override
    public abstract boolean evaluar(String respuestaUsuario);

    @Override
    public String obtenerRetroalimentacion() {
        if (acierto) {
            return "¡Buena decisión! " + explicacionEducativa;
        } else {
            return "Cuidado con procrastinar: " + explicacionEducativa;
        }
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public String getExplicacionEducativa() {
        return explicacionEducativa;
    }

    public void setExplicacionEducativa(String explicacionEducativa) {
        this.explicacionEducativa = explicacionEducativa;
    }

    public boolean isRespondida() {
        return respondida;
    }

    public void setRespondida(boolean respondida) {
        this.respondida = respondida;
    }

    public boolean isAcierto() {
        return acierto;
    }

    public void setAcierto(boolean acierto) {
        this.acierto = acierto;
    }

    

}
