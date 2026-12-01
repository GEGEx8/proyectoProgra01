/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modulo;

import java.util.ArrayList;

/**
 *
 * @author gomez
 */
public class Libro {

    // Arreglo 1D: los 5 capítulos/días
    private dia[] dias;

    // Arreglo 2D: agenda de 5 días x 2 bloques 
    private String[][] agenda;

    // ArrayList: bitácora dinámica de decisiones tomadas
    private ArrayList<String> historialDecisiones;

    private Jugador jugadorActual;
    private int diaActual;
    private int actividadActual;
    private int aciertos;
    private int errores;

    public Libro(Jugador jugadorActual) {
        this.jugadorActual = jugadorActual;
        this.dias = new dia[5];
        this.agenda = new String[5][2];
        this.historialDecisiones = new ArrayList<>();

        cargarCapitulos();
        reiniciarIntento();
    }

    private void cargarCapitulos() {
        BancoActividades banco = new BancoActividades();
        dias[0] = banco.crearLunes();
        dias[1] = banco.crearMartes();
        dias[2] = banco.crearMiercoles();
        dias[3] = banco.crearJueves();
        dias[4] = banco.crearViernes();
    }

    private void limpiarAgenda() {
        for (int i = 0; i < agenda.length; i++) {
            for (int j = 0; j < agenda[i].length; j++) {
                agenda[i][j] = "Libre";
            }
        }
    }

    public Actividad obtenerActividadActual() {
        return dias[diaActual].getActividades().get(actividadActual);
    }

    // Evalúa polimórficamente la actividad en curso y evita doble conteo
    public String evaluarRespuesta(String respuestaUsuario) {
        if (respuestaUsuario == null || respuestaUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar o seleccionar una respuesta antes de confirmar.");
        }

        Actividad act = obtenerActividadActual();

        if (act.isRespondida()) {
            return "Esta actividad ya fue evaluada. Presiona Siguiente para continuar.";
        }

        // Polimorfismo sobre la referencia padre Actividad
        boolean esCorrecta = act.evaluar(respuestaUsuario);

        if (esCorrecta) {
            aciertos++;
        } else {
            errores++;
        }

        String entradaHistorial = dias[diaActual].getNombreDia()
                + " - Actividad " + (actividadActual + 1) + ": "
                + (esCorrecta ? "Acierto" : "Error");
        historialDecisiones.add(entradaHistorial);

        return act.obtenerRetroalimentacion();
    }

    // Avanza a la siguiente actividad o capítulo; retorna false al terminar el viernes
    public boolean siguienteActividad() {
        if (actividadActual < dias[diaActual].getActividades().size() - 1) {
            actividadActual++;
            return true;
        } else if (diaActual < dias.length - 1) {
            diaActual++;
            actividadActual = 0;
            return true;
        }
        return false;
    }

    // Retrocede dentro del libro 
    public boolean anteriorActividad() {
        if (actividadActual > 0) {
            actividadActual--;
            return true;
        } else if (diaActual > 0) {
            diaActual--;
            actividadActual = dias[diaActual].getActividades().size() - 1;
            return true;
        }
        return false;
    }

    // Agenda 2D sin sobreescribir bloques ocupados[cite: 20, 26]
    public boolean asignarAgenda(int indiceDia, int bloque, String actividadTexto) {
        if (indiceDia < 0 || indiceDia >= 5 || bloque < 0 || bloque >= 2) {
            throw new IndexOutOfBoundsException("Día o bloque fuera de rango.");
        }
        if (actividadTexto == null || actividadTexto.trim().isEmpty()) {
            throw new IllegalArgumentException("Escriba una actividad para agendar.");
        }
        if (!agenda[indiceDia][bloque].equals("Libre")) {
            return false; // Ya está ocupado[cite: 26]
        }
        agenda[indiceDia][bloque] = actividadTexto.trim();
        return true;
    }

    public String obtenerResumenAgenda() {
        String[] nombres = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        String texto = "=== AGENDA SEMANAL ===\n";
        for (int i = 0; i < agenda.length; i++) {
            texto += nombres[i] + " | Mañana: " + agenda[i][0] + " | Tarde: " + agenda[i][1] + "\n";
        }
        return texto;
    }

    public double calcularPorcentaje() {
        int total = aciertos + errores;
        if (total == 0) {
            return 0.0;
        }
        return (aciertos * 100.0) / total;
    }

    public void reiniciarIntento() {
        this.diaActual = 0;
        this.actividadActual = 0;
        this.aciertos = 0;
        this.errores = 0;
        this.historialDecisiones.clear();
        limpiarAgenda();

        for (int i = 0; i < dias.length; i++) {
            if (dias[i] != null) {
                for (Actividad act : dias[i].getActividades()) {
                    act.setRespondida(false);
                }
            }
        }
    }
    
    public void iniciarEnDia(int indiceDia) {
        if (indiceDia < 0 || indiceDia >= dias.length) {
            throw new IllegalArgumentException("Día inválido: " + indiceDia);
        }
        reiniciarIntento();
        this.diaActual = indiceDia;
        this.actividadActual = 0;
    }
    
    
    
    

    public dia getDiaActualObj() {
        return dias[diaActual];
    }

    public int getDiaActual() {
        return diaActual;
    }

    public int getActividadActualIndex() {
        return actividadActual;
    }

    public int getAciertos() {
        return aciertos;
    }

    public int getErrores() {
        return errores;
    }

    public Jugador getJugadorActual() {
        return jugadorActual;
    }

    public ArrayList<String> getHistorialDecisiones() {
        return historialDecisiones;
    }
    
    public dia getDia(int indice) {
    if (indice < 0 || indice >= dias.length) {
        return null;
    }
    return dias[indice];
}
}
