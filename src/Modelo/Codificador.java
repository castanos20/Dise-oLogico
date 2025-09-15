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

    public Codificador() {
        int min=13312;
        int max=min+4096;
        for(int i=10;i<4097;i++){
            mapa.put(i,(char)min);
            min=min+1;
        }
    }



    public int convertirCharUnicode(char caracter) {
        int numero = (int) caracter;
        return numero;
    }
// Devuelve la lista de residuos (útil si quieres manipularlos después)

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

// Devuelve la conversión directamente como String (ejemplo binario)
    public String Divisordebase(int numero) {
        int base = 2; // fijo a binario
        if (numero == 0) {
            return "0";
        }

        ArrayList<Integer> residuos = new ArrayList<>();
        int n = numero;

        while (n > 0) {
            int residuo = n % base;
            residuos.add(residuo);
            n = n / base;
        }

        Collections.reverse(residuos);

        StringBuilder conversion = new StringBuilder();
        for (int r : residuos) {
            conversion.append(r);
        }

        String modificable = conversion.toString();
        int lenth = modificable.length();
        if (lenth < 12) {
            int faltante = 12 - lenth;
            for (int i = 0; i < faltante; i++) {
                modificable = "0" + modificable;
            }
        }
        System.out.print(modificable);
        return modificable;
    }

    public String convertir_2_Pers(String cambiar_base) {
        int suma = 0;
        int suma_exponentes = 0;
        int exponente = 2;
        int u = 0;
        for (int i = cambiar_base.length() - 1; i >= 0; i--) {
            int numero;
            numero = Character.getNumericValue(cambiar_base.charAt(i));
            suma_exponentes = suma_exponentes + (numero * (int) Math.pow(2, u));
            u++;

        }
        if (suma_exponentes >= 10) {
            System.out.println(suma_exponentes);
            String sumaExponente = Character.toString(mapa.get(suma_exponentes));
            return sumaExponente;
        }
        if (suma_exponentes > 63) {
            System.out.println("Error en la funcion 'convertir_2_Pers' ");
        }
        return Integer.toString(suma_exponentes);
    }

    public ArrayList<String> bloquesBitsCrudo(String bits, int division) {
        ArrayList<String> bloques = new ArrayList<>();
        int e = 0;
        String bloque = "";
        for (int i = bits.length() - 1; i >= 0; i--) {
            if (i == 0) {
                bloque = Character.toString(bits.charAt(i))+bloque;
                bloques.add(bloque);
                
            }
            else{
                bloque=Character.toString(bits.charAt(i))+bloque;
                e++;
            }
            if(e==division){
                bloques.add(bloque);
                e = 0;
                bloque = "";
            }

        }
        Collections.reverse(bloques);
        
        return bloques;
    }

    public static String formatear(Object[] datos) {
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < datos.length; i++) {
            resultado.append("["); // abre cada item del vector

            ArrayList<ArrayList<String>> listaNivel2 = (ArrayList<ArrayList<String>>) datos[i];

            for (int j = 0; j < listaNivel2.size(); j++) {
                resultado.append("("); // abre cada arraylist

                ArrayList<String> bloques = listaNivel2.get(j);

                for (int k = 0; k < bloques.size(); k++) {
                    resultado.append(bloques.get(k));
                    if (k < bloques.size() - 1) {
                        resultado.append(","); // separa con coma
                    }
                }

                resultado.append(")"); // cierra cada arraylist
            }

            resultado.append("]" + "\n"); // cierra cada item del vector
        }

        return resultado.toString();
    }

}
