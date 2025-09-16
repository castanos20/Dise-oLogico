/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ArchivoManager {

    // Escribir texto en un archivo (sobrescribe el contenido)
    public boolean escribirArchivo(String rutaArchivo, String contenido) {
        File archivo = new File(rutaArchivo);

        // Crear el archivo si no existe
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
                System.out.println("Archivo creado: " + rutaArchivo);
            } catch (IOException e) {
                System.out.println("❌ Error al crear el archivo: " + rutaArchivo);
                e.printStackTrace();
                return false;
            }
        }

        // Escribir el contenido
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo))) {
            escritor.write(contenido);
            return true;
        } catch (IOException e) {
            System.out.println("❌ Error al escribir en el archivo: " + rutaArchivo);
            e.printStackTrace();
            return false;
        }
    }


    // Leer un archivo completo y devolverlo como String
    public String leerArchivo(String rutaArchivo) {
        StringBuilder contenido = new StringBuilder();
        File archivo = new File(rutaArchivo);

        // Verificar si el archivo existe
        if (!archivo.exists()) {
            System.out.println("❌ El archivo no existe: " + rutaArchivo);
            return "";
        }

        // Leer el archivo
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                contenido.append(linea).append("\n");
            }
        } catch (IOException e) {
            System.out.println("❌ Error al leer el archivo: " + rutaArchivo);
            e.printStackTrace();
        }

        return contenido.toString();
    }

}
