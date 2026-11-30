/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import vista.*;

/**
 *
 * @author Dell
 */
public class ControladorPersonaje implements ActionListener{
    private GUI_Personaje per = new GUI_Personaje();
    private GUI_MenuPrincipal vista = new GUI_MenuPrincipal();

    public ControladorPersonaje() {
        per.perListener(this);
        vista.menucinListener(this);
    }
    
   
    @Override
    public void actionPerformed(ActionEvent e) {
        String op=e.getActionCommand();
        switch(op){
            
            
        }
    }
    
    
    
}
