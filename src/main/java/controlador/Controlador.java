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
public class Controlador implements ActionListener {

    private GUI_MenuPrincipal vista = new GUI_MenuPrincipal();
    private GUI_Personaje per = new GUI_Personaje();
    private GUI_Registro re = new GUI_Registro();
    private GUI_MenuNiveles ni = new GUI_MenuNiveles();
    private jugador jugadorActual;

    public Controlador() {
        vista.menucinListener(this);
        per.perListener(this);
        re.ponerNombreListener(this);
        ni.selectorListener(this);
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
            javax.swing.JOptionPane.showMessageDialog(re, "Por favor, inserte un nombre.");
            return;
        }

        if (jugadorActual == null) {
            jugadorActual = new jugador(nombre);
        } else {
            jugadorActual.setNombre(nombre);
        }

        per.setNombrePersonaje(jugadorActual.getNombre());
        re.limpiar();
        re.setVisible(false);
        ni.setLocationRelativeTo(null);
        ni.setVisible(true);
    }
    
    public void reRegresar(){
        ni.setVisible(false);
        per.setLocationRelativeTo(null);
        per.setVisible(true);
    }
    
    public void continuar(){
        per.setVisible(false);
        ni.setLocationRelativeTo(null);
        ni.setVisible(true);
    }
    

    @Override
    public void actionPerformed(ActionEvent e) {
        String opi = e.getActionCommand();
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
        }
    }

}
