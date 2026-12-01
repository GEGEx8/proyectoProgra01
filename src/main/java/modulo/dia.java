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
public class dia {

    private String nombreDia;
    private String objetivoAprendizaje;
    private String narracion;
    private ArrayList<Actividad> actividades;

    public dia(String nombreDia, String objetivoAprendizaje, String narracion) {
        this.nombreDia = nombreDia;
        this.objetivoAprendizaje = objetivoAprendizaje;
        this.narracion = narracion;
        this.actividades = new ArrayList<>();
    }

    public void agregarActividad(Actividad actividad) {
        this.actividades.add(actividad);
    }

    public String getNombreDia() {
        return nombreDia;
    }

    public void setNombreDia(String nombreDia) {
        this.nombreDia = nombreDia;
    }

    public String getObjetivoAprendizaje() {
        return objetivoAprendizaje;
    }

    public void setObjetivoAprendizaje(String objetivoAprendizaje) {
        this.objetivoAprendizaje = objetivoAprendizaje;
    }

    public String getNarracion() {
        return narracion;
    }

    public void setNarracion(String narracion) {
        this.narracion = narracion;
    }

    public ArrayList<Actividad> getActividades() {
        return actividades;
    }

    public void setActividades(ArrayList<Actividad> actividades) {
        this.actividades = actividades;
    }
    
    

}
