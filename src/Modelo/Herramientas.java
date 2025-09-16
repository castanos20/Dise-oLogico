/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;

/**
 *
 * @author kraterice
 */
public class Herramientas {
    public static void mostrarVector(ArrayList<Integer> vector) {
        System.out.println("╔═══════════════════════════╗");
        System.out.println("║        CONTENIDO         ║");
        System.out.println("╠═══════════════════════════╣");

        for (int i = 0; i < vector.size(); i++) {
            System.out.printf("║ %2d → %-20s ║%n", i + 1, vector.get(i));
        }

        System.out.println("╚═══════════════════════════╝");
    }
}
