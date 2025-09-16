/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author kraterice
 */
public class Decodificador {

    public HashMap<Character, Integer> mapa = new HashMap<>();

    public Decodificador() {

        int min = 13312;
        for (int i = 10; i < 4097; i++) {
            mapa.put((char) min, i);
            min = min + 1;
        }
    }

    public String[] separador(String texto) {//resive una linea con [] y devuelve un vector con los ()
        int limitantes = texto.indexOf(']');
        String limitacion = texto.substring(1, limitantes);
        String[] datos = limitacion.split(",");
        return datos;
    }

    public boolean esEntero(String texto) {
        return texto != null && texto.matches("\\d+");
    }

    public char transformador(String texto, int base) {
        String[] datos = this.separador(texto);
        char dato = this.Decodificador(datos, base);
        return dato;
    }

    public char Decodificador(String[] character, int base) {//ingresa una lista de caracteres y devuelve una letra
        ArrayList<Integer> unicodes = new ArrayList<Integer>();
        switch (base) {
            case 256: {
                for (int i = 0; i < character.length; i++) {
                    Integer unicode = 0;
                    System.out.println(character[i]);
                    if (this.esEntero(character[i])) { // verifica que solo tenga dígitos
                        int valor = Integer.parseInt(character[i]);
                        if (valor < 10) {
                            unicode = valor;
                        }
                    } else {
                        System.out.println((int) character[i].charAt(0));
                        unicode = (int) character[i].charAt(0) - 13312 + 10;
                        System.out.println(unicode);
                    }

                    unicodes.add(unicode);

                }
                break;
            }
            case 512: {
                for (int i = 0; i < character.length; i++) {
                    Integer unicode = 0;
                    System.out.println(character[i]);
                    if (this.esEntero(character[i])) { // verifica que solo tenga dígitos
                        int valor = Integer.parseInt(character[i]);
                        if (valor < 11) {
                            unicode = valor;
                        }
                    } else {
                        System.out.println((int) character[i].charAt(0));
                        unicode = (int) character[i].charAt(0) - 13312 + 9;
                        System.out.println(unicode);
                    }

                    unicodes.add(unicode);

                }
                break;
            }
            case 1024:
                for (int i = 0; i < character.length; i++) {
                    Integer unicode = 0;
                    System.out.println(character[i]);
                    if (this.esEntero(character[i])) { // verifica que solo tenga dígitos
                        int valor = Integer.parseInt(character[i]);
                        if (valor < 12) {
                            unicode = valor;
                        }
                    } else {
                        System.out.println((int) character[i].charAt(0));
                        unicode = (int) character[i].charAt(0) - 13312 + 8;
                        System.out.println(unicode);
                    }

                    unicodes.add(unicode);

                }
                break;
            case 2048: {
                for (int i = 0; i < character.length; i++) {
                    Integer unicode = 0;
                    System.out.println(character[i]);
                    if (this.esEntero(character[i])) { // verifica que solo tenga dígitos
                        int valor = Integer.parseInt(character[i]);
                        if (valor < 13) {
                            unicode = valor;
                        }
                    } else {
                        System.out.println((int) character[i].charAt(0));
                        unicode = (int) character[i].charAt(0) - 13312 + 7;
                        System.out.println(unicode);
                    }

                    unicodes.add(unicode);

                }
                break;
            }
            case 4096: {
                for (int i = 0; i < character.length; i++) {
                    Integer unicode = 0;
                    System.out.println(character[i]);
                    if (this.esEntero(character[i])) { // verifica que solo tenga dígitos
                        int valor = Integer.parseInt(character[i]);
                        if (valor < 14) {
                            unicode = valor;
                        }
                    } else {
                        System.out.println((int) character[i].charAt(0));
                        unicode = (int) character[i].charAt(0) - 13312 + 6;
                        System.out.println(unicode);
                    }

                    unicodes.add(unicode);

                }
                break;
            }

        }
        int base10 = this.convertirABase10(unicodes, base);
        Herramientas.mostrarVector(unicodes);
        return (char) base10;
    }

    public int convertirABase10(ArrayList<Integer> unicodes, int baseOrigen) {
        int resultado = 0;

        for (int i = 0; i < unicodes.size(); i++) {
            System.out.println(unicodes.get(i));
            int digito = unicodes.get(i);
            int exp = unicodes.size() - 1 - i; // posición del dígito
            resultado += digito * Math.pow(baseOrigen, exp);
        }
        return resultado;
    }

    public String decodificarMensaje(String texto, int base_origen) {
        StringBuilder resultado = new StringBuilder();

        // Eliminar saltos de línea y espacios innecesarios
        texto = texto.replace("\n", " ").replace("\r", " ").trim();

        // Dividir en bloques [ ... ]
        String[] bloques = texto.split("(?<=\\])");

        for (int i = 0; i < bloques.length; i++) {
            String bloque = bloques[i].trim();
            if (!bloque.isEmpty()) {
                String[] datos = this.separador(bloque); // separa los caracteres de este bloque
                resultado.append(this.Decodificador(datos, base_origen)); // decodifica solo este bloque
            }
        }

        return resultado.toString();
    }

}
