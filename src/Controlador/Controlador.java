/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ArchivoManager;
import Modelo.Codificador;
import Modelo.Herramientas;
import Vista.formulario;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 *
 * @author pc
 */
public class Controlador implements ActionListener {

    formulario vis;
    Codificador mod;
    ArchivoManager arc;

    public Controlador() {
        mod = new Codificador();
        vis = new formulario();
        arc=new ArchivoManager();
        vis.setVisible(true);
        vis.getBoton().addActionListener(this);
        vis.getRb512().addActionListener(this);
        vis.getRb256().addActionListener(this);
        vis.getRb1024().addActionListener(this);
        vis.getRb2048().addActionListener(this);
        vis.getRb4096().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent a) {
        int base = 10;
        int division = 100;
        if (a.getSource() == vis.getBoton()) {
            if (vis.getRb256().isSelected()) {
                base = 256;
                division = 2;
            } else if (vis.getRb512().isSelected()) {
                base = 512;
                division = 3;
            } else if (vis.getRb1024().isSelected()) {
                base = 1024;
                division = 4;
            } else if (vis.getRb2048().isSelected()) {
                base = 2048;
                division = 5;
            } else if (vis.getRb4096().isSelected()) {
                base = 4096;
                division = 6;
            }
            System.out.println("Base seleccionada: " + base + ", división: " + division);
            String texto = arc.leerArchivo("C:\\Users\\pc\\OneDrive\\Documentos\\NetBeansProjects\\DiseñoLogico-2\\textoOriginal.txt");
            vis.getTxtTextoOriginal().setText(texto);
            
            int char_unicode[] = new int[texto.length()];
            for (int i = 0; i < texto.length(); i++) {
                int numero_unicode = texto.codePointAt(i);
                char_unicode[i] = numero_unicode;
                System.out.println("numero char ser:" + char_unicode[i]);
            }
            ArrayList<ArrayList<String>> caracteres=new ArrayList<ArrayList<String>>();//arraylist principal
            for (int i = 0; i < char_unicode.length; i++) {
                ArrayList<Integer> residuosDiv=mod.Divisordebase(base,char_unicode[i]);
                ArrayList<String> transformado=mod.convertirAbasPer(residuosDiv, base);
                caracteres.add(transformado);
            }
            String codificado=Codificador.formatear(caracteres);
            vis.getTxtTextoCodificado().setText(codificado);
            arc.escribirArchivo("C:\\Users\\pc\\OneDrive\\Documentos\\NetBeansProjects\\DiseñoLogico-2\\textoCodificado.txt", codificado);
        }

    }

}
