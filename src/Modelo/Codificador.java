/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/**
 *
 * @author pc
 */
public class Codificador {

    public HashMap<Integer, Character> mapa = new HashMap<>();
    public int min = 13312;

    public Codificador() {
        int max = min + 4096;
        for (int i = 10; i < 4097; i++) {
            mapa.put(i, (char) min);
            min = min + 1;
        }
    }

    public int convertirCharUnicode(char caracter) {
        int numero = (int) caracter;
        return numero;
    }

    public ArrayList<String> convertirAbasPer(ArrayList<Integer> lista, int base) {
        ArrayList<String> listaChar = new ArrayList<String>();
        switch (base) {
            case 256: {
                for (int i = 0; i < lista.size(); i++) {
                    int numeroUnicode = lista.get(i);
                    String letra = "";
                    if (numeroUnicode > 10) {
                        letra = Character.toString(mapa.get(numeroUnicode));
                    } else {
                        letra = Integer.toString(numeroUnicode);
                    }
                    listaChar.add(letra);
                }
                break;
            }
            case 512: {
                for (int i = 0; i < lista.size(); i++) {
                    int numeroUnicode = lista.get(i);
                    String letra = "";
                    if (numeroUnicode > 10) {
                        letra = Character.toString(mapa.get(numeroUnicode + 1));
                    } else {
                        letra = Integer.toString(numeroUnicode + 1);
                    }
                    listaChar.add(letra);
                }
                break;
            }
            case 1024: {
                for (int i = 0; i < lista.size(); i++) {
                    int numeroUnicode = lista.get(i);
                    String letra = "";
                    if (numeroUnicode > 10) {
                        letra = Character.toString(mapa.get(numeroUnicode + 2));
                    } else {
                        letra = Integer.toString(numeroUnicode + 2);
                    }
                    listaChar.add(letra);
                }
                break;
            }
            case 2048: {
                for (int i = 0; i < lista.size(); i++) {
                    int numeroUnicode = lista.get(i);
                    String letra = "";
                    if (numeroUnicode > 10) {
                        letra = Character.toString(mapa.get(numeroUnicode + 3));
                    } else {
                        letra = Integer.toString(numeroUnicode + 3);
                    }
                    listaChar.add(letra);
                }
                break;
            }
            case 4096: {
                for (int i = 0; i < lista.size(); i++) {
                    int numeroUnicode = lista.get(i);
                    String letra = "";
                    if (numeroUnicode > 10) {
                        letra = Character.toString(mapa.get(numeroUnicode + 4));
                    } else {
                        letra = Integer.toString(numeroUnicode + 4);
                    }
                    listaChar.add(letra);
                }
                break;
            }
        }
        return listaChar;
    }

    public ArrayList<Integer> Divisordebase(int base, int numero) {
        if (base <= 1) {
            throw new IllegalArgumentException("La base debe ser mayor que 1");
        }
        ArrayList<Integer> residuos = new ArrayList<>();
        int n = numero;

        while (n > 0) {
            int residuo = n % base;
            residuos.add(residuo);
            n = n / base;
        }
        Collections.reverse(residuos); // invertir para que quede en el orden correcto
        return residuos;
    }

    public static String formatear(ArrayList<ArrayList<String>> datos) {
        StringBuilder resultado = new StringBuilder();

        for (ArrayList<String> letra : datos) {
            resultado.append("["); // abre la letra

            for (int i = 0; i < letra.size(); i++) {
                resultado.append(letra.get(i));
                if (i < letra.size() - 1) {
                    resultado.append(","); // separa caracteres dentro de la letra
                }
            }

            resultado.append("]\n"); // cierra la letra
        }
        return resultado.toString();
    }
}
