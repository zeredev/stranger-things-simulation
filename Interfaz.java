/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Interfaz;

import Eventos.GeneradorEventos;
import Mundos.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
/**
 *
 * @author zerep
 */
public class Interfaz extends JFrame {

    // --- REFERENCIAS AL MOTOR DE LA SIMULACIÓN ---
    private Hawkins hawkins;
    private UpsideDown upsideDown;

    // --- COLORES Y FUENTES RETRO ---
    private final Color COLOR_FONDO = new Color(10, 30, 10); // Verde súper oscuro
    private final Color COLOR_TEXTO = new Color(50, 255, 50); // Verde neón
    private final Font FUENTE_TERMINAL = new Font("Monospaced", Font.BOLD, 14);

    // --- COMPONENTES QUE SE VAN A ACTUALIZAR ---
    // Hawkins
    private JTextArea txtCallePrincipal;
    private JTextArea txtSotano;
    private JTextArea txtRadio;
    private JLabel lblSangre;
    
    // Portales (He puesto 4 como en la foto, asumiendo que tienes una lista)
    private JTextArea[] txtPortalesHawkins = new JTextArea[4];
    private JTextArea[] txtPortalesUpsideDown = new JTextArea[4];
    
    // Upside Down
    private JTextArea txtBosque;
    private JTextArea txtLaboratorio;
    private JTextArea txtCentroComercial;
    private JTextArea txtAlcantarillado;
    
    // Colmena
    private JLabel lblColmenaNinos;

    // --- CONSTRUCTOR ---
    public Interfaz(Hawkins hawkins, UpsideDown upsideDown) {
        this.hawkins = hawkins;
        this.upsideDown = upsideDown;

        // Configuración de la ventana principal
        setTitle("STRANGER THINGS - PANEL DE CONTROL");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new GridLayout(1, 4, 15, 15)); // 4 columnas

        // Construir el puzle visual
        add(crearColumnaHawkins());
        add(crearColumnaPortales());
        add(crearColumnaUpsideDown());
        add(crearColumnaColmena());

        // ¡Arrancar el motor gráfico!
        iniciarReloj();
    }

    // =========================================================
    // EL MOTOR DE ACTUALIZACIÓN (SE EJECUTA 2 VECES POR SEGUNDO)
    // =========================================================
    private void iniciarReloj() {
        Timer timer = new Timer(500, e -> actualizarPantalla());
        timer.start();
    }

    private void actualizarPantalla() {
        // NOTA: Asegúrate de tener el método obtenerIdsPresentes() en tu clase Zona
        // Si tus métodos get de Hawkins y UpsideDown se llaman distinto, cámbialos aquí.

        try {
            // 1. Actualizar Hawkins
            txtCallePrincipal.setText(hawkins.getCallePrincipal().obtenerIdsPresentes());
            txtSotano.setText(hawkins.getSotanoByers().obtenerIdsPresentes());
            txtRadio.setText(hawkins.getRadioWSQK().obtenerIdsPresentes());
            lblSangre.setText(String.valueOf(hawkins.getSangreRecolectada()));
            

            // 2. Actualizar Upside Down
            txtBosque.setText(upsideDown.getBosque().obtenerIdsPresentes());
            txtLaboratorio.setText(upsideDown.getLaboratorio().obtenerIdsPresentes());
            txtCentroComercial.setText(upsideDown.getCentroComercial().obtenerIdsPresentes());
            txtAlcantarillado.setText(upsideDown.getAlcantarillado().obtenerIdsPresentes());
            

            // 3. Actualizar Colmena
            lblColmenaNinos.setText(String.valueOf(upsideDown.getColmena().getNinosAtrapados()));

            // 4. Efectos visuales de Eventos
            if (GeneradorEventos.isHayApagon()) {
                getContentPane().setBackground(Color.BLACK); // Todo se vuelve negro profundo
            } else {
                getContentPane().setBackground(COLOR_FONDO); // Vuelve al verde oscuro
            }
            
            // ¡Importante! Obliga a repintar la ventana con los nuevos colores/textos
            repaint(); 

        } catch (Exception ex) {
            // Si algo es null al principio, lo ignoramos para que no pete la interfaz
        }
    }

    // =========================================================
    // CONSTRUCCIÓN VISUAL (MÉTODOS PRIVADOS DE DIBUJO)
    // =========================================================

    private JPanel crearColumnaHawkins() {
        JPanel panel = crearPanelBase("HAWKINS");
        panel.setLayout(new GridLayout(3, 1, 5, 10));

        // Calle Principal
        JPanel pnlCalle = crearPanelBase("CALLE PRINCIPAL");
        txtCallePrincipal = crearAreaTexto();
        pnlCalle.add(new JScrollPane(txtCallePrincipal));

        // Sótano
        JPanel pnlSotano = crearPanelBase("SOTANO BYERS");
        txtSotano = crearAreaTexto();
        pnlSotano.add(new JScrollPane(txtSotano));

        // Radio WSQK y Sangre (Layout mixto)
        JPanel pnlRadioGlobal = crearPanelBase("RADIO WSQK");
        pnlRadioGlobal.setLayout(new BorderLayout());
        
        txtRadio = crearAreaTexto();
        pnlRadioGlobal.add(new JScrollPane(txtRadio), BorderLayout.CENTER);

        // Panelito rojo para la sangre
        JPanel pnlSangre = crearPanelBase("");
        pnlSangre.setBorder(crearBordeRetro("SANGRE", Color.RED));
        lblSangre = new JLabel("0", SwingConstants.CENTER);
        lblSangre.setForeground(Color.RED);
        lblSangre.setFont(new Font("Monospaced", Font.BOLD, 24));
        pnlSangre.add(lblSangre);
        
        pnlRadioGlobal.add(pnlSangre, BorderLayout.EAST);

        panel.add(pnlCalle);
        panel.add(pnlSotano);
        panel.add(pnlRadioGlobal);
        return panel;
    }

    private JPanel crearColumnaPortales() {
        JPanel panel = crearPanelBase("PORTALES");
        panel.setLayout(new GridLayout(4, 1, 5, 10));

        // Bucle para crear los 4 pares de cajitas de los portales
        for (int i = 0; i < 4; i++) {
            JPanel pnlPortal = new JPanel(new GridLayout(1, 2, 10, 0));
            pnlPortal.setBackground(COLOR_FONDO);
            
            txtPortalesHawkins[i] = crearAreaTexto();
            txtPortalesHawkins[i].setBorder(BorderFactory.createLineBorder(COLOR_TEXTO));
            
            txtPortalesUpsideDown[i] = crearAreaTexto();
            txtPortalesUpsideDown[i].setBorder(BorderFactory.createLineBorder(COLOR_TEXTO));

            pnlPortal.add(txtPortalesHawkins[i]);
            pnlPortal.add(txtPortalesUpsideDown[i]);
            panel.add(pnlPortal);
        }
        return panel;
    }

    private JPanel crearColumnaUpsideDown() {
        JPanel panel = crearPanelBase("UPSIDE DOWN");
        panel.setLayout(new GridLayout(4, 1, 5, 10));

        txtBosque = crearAreaTexto();
        panel.add(crearSubPanelUpside("BOSQUE", txtBosque));

        txtLaboratorio = crearAreaTexto();
        panel.add(crearSubPanelUpside("LABORATORIO", txtLaboratorio));

        txtCentroComercial = crearAreaTexto();
        panel.add(crearSubPanelUpside("CENTRO COMERCIAL", txtCentroComercial));

        txtAlcantarillado = crearAreaTexto();
        panel.add(crearSubPanelUpside("ALCANTARILLADO", txtAlcantarillado));

        return panel;
    }

    private JPanel crearSubPanelUpside(String titulo, JTextArea txtArea) {
        JPanel p = crearPanelBase(titulo);
        // En el Upside Down hay niños y monstruos, la foto muestra un recuadro.
        txtArea.setBorder(BorderFactory.createLineBorder(COLOR_TEXTO));
        p.add(new JScrollPane(txtArea));
        return p;
    }

    private JPanel crearColumnaColmena() {
        JPanel panel = crearPanelBase("NIÑOS CAPTURADOS");
        panel.setLayout(new BorderLayout());

        lblColmenaNinos = new JLabel("0", SwingConstants.CENTER);
        lblColmenaNinos.setForeground(Color.RED);
        lblColmenaNinos.setFont(new Font("Monospaced", Font.BOLD, 80)); // Número gigante

        panel.add(lblColmenaNinos, BorderLayout.CENTER);
        return panel;
    }

    // =========================================================
    // HERRAMIENTAS DE DIBUJO RETRO
    // =========================================================

    private JPanel crearPanelBase(String titulo) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        if (!titulo.isEmpty()) {
            panel.setBorder(crearBordeRetro(titulo, COLOR_TEXTO));
        }
        return panel;
    }

    private TitledBorder crearBordeRetro(String titulo, Color colorLinea) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(colorLinea, 1), titulo);
        border.setTitleColor(colorLinea);
        border.setTitleFont(FUENTE_TERMINAL);
        border.setTitleJustification(TitledBorder.CENTER);
        return border;
    }

    private JTextArea crearAreaTexto() {
        JTextArea txt = new JTextArea();
        txt.setBackground(COLOR_FONDO);
        txt.setForeground(COLOR_TEXTO);
        txt.setFont(FUENTE_TERMINAL);
        txt.setEditable(false);
        txt.setLineWrap(true);
        txt.setWrapStyleWord(true);
        return txt;
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     *
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

