/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ArchivoManager;
import Modelo.Decodificador;
import Vista.Formulario_2;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author pc
 */
public class ControladorDecodificador implements ActionListener {

    Formulario_2 vis;
    Decodificador mod;
    ArchivoManager arc;
    public ControladorDecodificador() {
        arc=new ArchivoManager();
        mod = new Decodificador();
        vis = new Formulario_2();
        vis.setVisible(true);
        vis.getBoton().addActionListener(this);
        vis.getRb512().addActionListener(this);
        vis.getRb256().addActionListener(this);
        vis.getRb1024().addActionListener(this);
        vis.getRb2048().addActionListener(this);
        vis.getRb4096().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int base = 10;
        if (e.getSource() == vis.getBoton()) {
            if (vis.getRb256().isSelected()) {
                base = 256;

            } else if (vis.getRb512().isSelected()) {
                base = 512;

            } else if (vis.getRb1024().isSelected()) {
                base = 1024;

            } else if (vis.getRb2048().isSelected()) {
                base = 2048;

            } else if (vis.getRb4096().isSelected()) {
                base = 4096;

            }
            System.out.println("Base seleccionada: " + base);
            String texto = arc.leerArchivo("C:\\Users\\pc\\OneDrive\\Documentos\\NetBeansProjects\\DiseñoLogico-2\\textoCodificado.txt");
            vis.getTxtTextoOriginal().setText(texto);
            String respuesta=mod.decodificarMensaje(texto, base);
            arc.escribirArchivo("C:\\Users\\pc\\OneDrive\\Documentos\\NetBeansProjects\\DiseñoLogico-2\\textoDecodificado.txt", respuesta);
            vis.getTxtTextoDecodificado().setText(respuesta);
        }
    }
}
