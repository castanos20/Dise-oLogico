/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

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

    public Controlador() {
        mod = new Codificador();
        vis = new formulario();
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
                division = 8;
            } else if (vis.getRb512().isSelected()) {
                base = 512;
                division = 9;
            } else if (vis.getRb1024().isSelected()) {
                base = 1024;
                division = 10;
            } else if (vis.getRb2048().isSelected()) {
                base = 2048;
                division = 11;
            } else if (vis.getRb4096().isSelected()) {
                base = 4096;
                division = 12;
            }
            System.out.println("Base seleccionada: " + base + ", división: " + division);
            String texto = vis.getTxtTextoOriginal().getText();
            Object char_unicode[] = new Object[texto.length()];
            for (int i = 0; i < texto.length(); i++) {
                int numero_unicode = texto.codePointAt(i);
                char_unicode[i] = numero_unicode;
                System.out.println("numero char ser:" + char_unicode[i]);
            }
            for (int i = 0; i < char_unicode.length; i++) {
                ArrayList<ArrayList> ListaNivel2 = new ArrayList();
                ArrayList<Integer> codificado = new ArrayList();
                codificado = mod.Divisordebase(base, (int) char_unicode[i]);

                for (int e = 0; e < codificado.size(); e++) {
                    ArrayList<String> bloquesBinario = new ArrayList<>();
                    String temp = mod.Divisordebase(codificado.get(e));
                    ArrayList<String> temporal = mod.bloquesBitsCrudo(temp, division); // divide en bloques de 2
                    Herramientas.mostrarVector(temporal);
                    for (int u = 0; u < temporal.size(); u++) {
                        System.out.println("+" + temporal.get(u) + "+");
                        String convertido = mod.convertir_2_Pers(temporal.get(u));
                        System.out.println("-" + convertido + "-");
                        bloquesBinario.add(convertido);
                    }
                    ListaNivel2.add(bloquesBinario);
                }
                char_unicode[i] = ListaNivel2;
            }
            vis.getTxtTextoCodificado().setText(Codificador.formatear(char_unicode));
        }

    }

}
