/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.math.BigInteger;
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
        String parentesis = texto.substring(1, limitantes);
        String[] datos = parentesis.split("\\)");
        for (int i = 0; i < datos.length; i++) {
            datos[i] = datos[i].trim() + ")";
        }
        return datos;
    }

    public boolean esEntero(String texto) {
        return texto != null && texto.matches("\\d+");
    }

   public int decBasePers(String character) {
    int decimal = 0;

    // Si es número entero (ejemplo "0", "1", "25")
    if (character.matches("-?\\d+")) {
        decimal = Integer.parseInt(character);
    } else {
        char c = character.charAt(0); // tomamos el primer carácter
        Integer valor = mapa.get(c);  // buscamos como Character
        if (valor != null) {
            decimal = valor;
        } else {
            System.out.println("Caracter no reconocido: " + character + " (Unicode: " + (int)c + ")");
            decimal = -1; // o lanza excepción
        }
    }
    return decimal;
}

    public int convertirABase10(int[] numero, int baseOrigen) {
        int resultado = 0;

        for (int i = 0; i < numero.length; i++) {
            int digito = numero[i];
            int exp = numero.length - 1 - i; // posición del dígito
            resultado += digito * Math.pow(baseOrigen, exp);
        }
        return resultado;
    }

    public int convertirCharInt(String texto) {//coge los datos puros dentro del parentesis y lo transforma a decimal
        Codificador cod = new Codificador();
        int fin = texto.indexOf(')');
        String datos = texto.substring(1, fin);
        String[] partes = datos.split(",");
        String binarioConcat = "";
        for (int i = 0; i < partes.length; i++) {
            int decimal = this.decBasePers(partes[i]);
            String binario = cod.converitBinario(decimal);
            binarioConcat = binarioConcat + binario;
        }
        int decimal = Integer.parseInt(binarioConcat, 2);
        return decimal;
    }

    public String transformador(String texto, int base_origen) {
        String[] parentesis = this.separador(texto);
        int[] numeros = new int[parentesis.length];
        for (int i = 0; i < parentesis.length; i++) {
            String datos = parentesis[i];
            numeros[i] = this.convertirCharInt(datos);
        }
        int dato = this.convertirABase10(numeros, base_origen);
        String letra = Character.toString((char) dato);
        return letra;
    }

    public String decodificarMensaje(String texto, int base_origen) {
        StringBuilder resultado = new StringBuilder();

        // Eliminar saltos de línea y espacios innecesarios
        texto = texto.replace("\n", " ").replace("\r", " ").trim();

        // Dividir en bloques [ ... ]
        String[] bloques = texto.split("(?<=\\])");

        for (String bloque : bloques) {
            bloque = bloque.trim();
            if (!bloque.isEmpty()) {
                resultado.append(this.transformador(bloque, base_origen));
            }
        }

        return resultado.toString();
    }

}
