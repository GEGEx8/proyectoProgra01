/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.event.ActionListener;
import modulo.Actividad;
import modulo.Actividades.ActividadRespuestaCorta;
import modulo.Actividades.ActividadSeleccionUnica;
import modulo.Actividades.ActividadVerdadFalso;
import modulo.Libro;
import modulo.dia;

public class GUI_Libro extends javax.swing.JFrame {

    private javax.swing.ButtonGroup grupoOpciones;
    private Libro modeloLibro;

    public void libroListener(ActionListener listener) {
        btnEvaluar.setActionCommand("Evaluar");
        btnSiguiente.setActionCommand("Siguiente");
        btnRegresar.setActionCommand("Regresar");

        btnEvaluar.addActionListener(listener);
        btnSiguiente.addActionListener(listener);
        btnRegresar.addActionListener(listener);
    }

    public GUI_Libro() {
        this.setSize(970, 470);          // Ancho y alto suficientes para preguntas largas
    this.setMinimumSize(new java.awt.Dimension(970, 333)); // Evita que se encoja de más
    this.setLocationRelativeTo(null); // Centra la ventana en la pantalla
        initComponents();
    }

    public void setModeloLibro(Libro modeloLibro) {
        this.modeloLibro = modeloLibro;
        actualizarPantalla();
    }

    private void inicializarGrupoOpciones() {
        if (grupoOpciones == null) {
            grupoOpciones = new javax.swing.ButtonGroup();
            grupoOpciones.add(rbOpcion0);
            grupoOpciones.add(rbOpcion1);
            grupoOpciones.add(rbOpcion2);
        }
    }

    public void actualizarPantalla() {
        if (modeloLibro == null) {
            return;
        }
        inicializarGrupoOpciones();

        dia diaActual = modeloLibro.getDiaActualObj();
        Actividad actividadActual = modeloLibro.obtenerActividadActual();

        lblDia.setText(diaActual.getNombreDia());
        lblObjetivo.setText(diaActual.getObjetivoAprendizaje());
        txtNarracion.setText(diaActual.getNarracion());
        lblProgreso.setText("Actividad " + (modeloLibro.getActividadActualIndex() + 1)
                + " de " + diaActual.getActividades().size());

        txtEnunciado.setText(actividadActual.getEnunciado());
        txtRetroalimentacion.setText("");
        grupoOpciones.clearSelection();

        if (actividadActual instanceof ActividadSeleccionUnica) {
            ActividadSeleccionUnica su = (ActividadSeleccionUnica) actividadActual;
            String[] opciones = su.getOpciones();

            txtRetroalimentacion.setEditable(false);
            rbOpcion0.setVisible(opciones.length > 0);
            rbOpcion1.setVisible(opciones.length > 1);
            rbOpcion2.setVisible(opciones.length > 2);

            if (opciones.length > 0) {
                rbOpcion0.setText(opciones[0]);
            }
            if (opciones.length > 1) {
                rbOpcion1.setText(opciones[1]);
            }
            if (opciones.length > 2) {
                rbOpcion2.setText(opciones[2]);
            }
        } else if (actividadActual instanceof ActividadVerdadFalso) {
            txtRetroalimentacion.setEditable(false);
            rbOpcion0.setVisible(true);
            rbOpcion1.setVisible(true);
            rbOpcion2.setVisible(false);

            rbOpcion0.setText("Verdadero");
            rbOpcion1.setText("Falso");
        } else if (actividadActual instanceof ActividadRespuestaCorta) {
            rbOpcion0.setVisible(false);
            rbOpcion1.setVisible(false);
            rbOpcion2.setVisible(false);

            txtRetroalimentacion.setEditable(true);
            txtRetroalimentacion.setText("");
            txtRetroalimentacion.requestFocusInWindow();
        }
    }

    public boolean tieneSeleccionUnica() {
        if (modeloLibro != null && modeloLibro.obtenerActividadActual()
                instanceof ActividadRespuestaCorta) {
            return !txtRetroalimentacion.getText().trim().isEmpty();
        }
        return rbOpcion0.isSelected() || rbOpcion1.isSelected() || rbOpcion2.isSelected();
    }

    public String obtenerRespuestaSeleccionUnica() {
        if (modeloLibro != null && modeloLibro.obtenerActividadActual()
                instanceof ActividadRespuestaCorta) {
            return txtRetroalimentacion.getText().trim();
        }

        if (modeloLibro != null && modeloLibro.obtenerActividadActual()
                instanceof ActividadVerdadFalso) {
            if (rbOpcion0.isSelected()) {
                return "Verdadero";
            }
            if (rbOpcion1.isSelected()) {
                return "Falso";
            }
            return "";
        }

        if (rbOpcion0.isSelected()) {
            return "0";
        }
        if (rbOpcion1.isSelected()) {
            return "1";
        }
        if (rbOpcion2.isSelected()) {
            return "2";
        }
        return "";
    }

    public void mostrarRetroalimentacion(String mensaje) {
        txtRetroalimentacion.setEditable(false);
        txtRetroalimentacion.setText(mensaje);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBack = new javax.swing.JPanel();
        lblDia = new javax.swing.JLabel();
        lblObjetivo = new javax.swing.JLabel();
        lblProgreso = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtNarracion = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtEnunciado = new javax.swing.JTextArea();
        rbOpcion0 = new javax.swing.JRadioButton();
        rbOpcion1 = new javax.swing.JRadioButton();
        rbOpcion2 = new javax.swing.JRadioButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtRetroalimentacion = new javax.swing.JTextArea();
        btnEvaluar = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        lblFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(540, 580));

        pnlBack.setBackground(new java.awt.Color(105, 160, 187));
        pnlBack.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDia.setBackground(new java.awt.Color(255, 255, 255));
        lblDia.setFont(new java.awt.Font("Rockwell", 2, 18)); // NOI18N
        lblDia.setForeground(new java.awt.Color(0, 0, 0));
        lblDia.setText("Nombre dia");
        lblDia.setOpaque(true);
        pnlBack.add(lblDia, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        lblObjetivo.setBackground(new java.awt.Color(255, 255, 255));
        lblObjetivo.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lblObjetivo.setForeground(new java.awt.Color(0, 0, 0));
        lblObjetivo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblObjetivo.setText("Objetivo");
        lblObjetivo.setOpaque(true);
        pnlBack.add(lblObjetivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 20, -1, 20));

        lblProgreso.setBackground(new java.awt.Color(255, 255, 255));
        lblProgreso.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblProgreso.setForeground(new java.awt.Color(0, 0, 0));
        lblProgreso.setText("Progreso");
        lblProgreso.setOpaque(true);
        pnlBack.add(lblProgreso, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, -1, -1));

        txtNarracion.setEditable(false);
        txtNarracion.setBackground(new java.awt.Color(255, 255, 255));
        txtNarracion.setColumns(20);
        txtNarracion.setForeground(new java.awt.Color(0, 0, 0));
        txtNarracion.setLineWrap(true);
        txtNarracion.setText("Narracion");
        txtNarracion.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtNarracion);

        pnlBack.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, 920, 80));

        txtEnunciado.setEditable(false);
        txtEnunciado.setBackground(new java.awt.Color(255, 255, 255));
        txtEnunciado.setColumns(20);
        txtEnunciado.setForeground(new java.awt.Color(0, 0, 0));
        txtEnunciado.setLineWrap(true);
        txtEnunciado.setText("Enunciado");
        txtEnunciado.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txtEnunciado);

        pnlBack.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 920, 70));

        rbOpcion0.setBackground(new java.awt.Color(255, 255, 255));
        rbOpcion0.setForeground(new java.awt.Color(0, 0, 0));
        rbOpcion0.setText("Opcion 0");
        rbOpcion0.setOpaque(true);
        pnlBack.add(rbOpcion0, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, -1, -1));

        rbOpcion1.setBackground(new java.awt.Color(255, 255, 255));
        rbOpcion1.setForeground(new java.awt.Color(0, 0, 0));
        rbOpcion1.setText("Opcion 1");
        rbOpcion1.setOpaque(true);
        pnlBack.add(rbOpcion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, -1, -1));

        rbOpcion2.setBackground(new java.awt.Color(255, 255, 255));
        rbOpcion2.setForeground(new java.awt.Color(0, 0, 0));
        rbOpcion2.setText("Opcion 2");
        rbOpcion2.setOpaque(true);
        pnlBack.add(rbOpcion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, -1, -1));

        txtRetroalimentacion.setBackground(new java.awt.Color(255, 255, 255));
        txtRetroalimentacion.setColumns(20);
        txtRetroalimentacion.setForeground(new java.awt.Color(0, 0, 0));
        txtRetroalimentacion.setLineWrap(true);
        txtRetroalimentacion.setText("Retroalimentacion o Respuesta Corta");
        txtRetroalimentacion.setWrapStyleWord(true);
        jScrollPane3.setViewportView(txtRetroalimentacion);

        pnlBack.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 210, 260, 80));

        btnEvaluar.setBackground(new java.awt.Color(255, 255, 255));
        btnEvaluar.setForeground(new java.awt.Color(0, 0, 0));
        btnEvaluar.setText("Evaluar");
        pnlBack.add(btnEvaluar, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 310, -1, -1));

        btnSiguiente.setBackground(new java.awt.Color(255, 255, 255));
        btnSiguiente.setForeground(new java.awt.Color(0, 0, 0));
        btnSiguiente.setText("Siguiente");
        pnlBack.add(btnSiguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 310, -1, -1));

        btnRegresar.setBackground(new java.awt.Color(255, 255, 255));
        btnRegresar.setForeground(new java.awt.Color(0, 0, 0));
        btnRegresar.setText("Regresar");
        pnlBack.add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/estu.jpg"))); // NOI18N
        lblFondo.setMaximumSize(new java.awt.Dimension(970, 333));
        lblFondo.setMinimumSize(new java.awt.Dimension(970, 333));
        pnlBack.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(-430, -1100, 2770, 2220));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(pnlBack, javax.swing.GroupLayout.PREFERRED_SIZE, 970, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBack, javax.swing.GroupLayout.PREFERRED_SIZE, 598, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEvaluar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblDia;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblObjetivo;
    private javax.swing.JLabel lblProgreso;
    private javax.swing.JPanel pnlBack;
    private javax.swing.JRadioButton rbOpcion0;
    private javax.swing.JRadioButton rbOpcion1;
    private javax.swing.JRadioButton rbOpcion2;
    private javax.swing.JTextArea txtEnunciado;
    private javax.swing.JTextArea txtNarracion;
    private javax.swing.JTextArea txtRetroalimentacion;
    // End of variables declaration//GEN-END:variables
}
