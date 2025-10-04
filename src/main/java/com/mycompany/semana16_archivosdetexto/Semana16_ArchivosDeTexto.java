

package com.mycompany.semana16_archivosdetexto;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Semana16_ArchivosDeTexto {

    public static void main(String[] args) {

        // Se define el nombre del archivo donde se guardarán las notas
        String nombreArchivo = "mis_notas.txt";

        // ===================== ESCRITURA DEL ARCHIVO =====================
        try {
            // Se crea un objeto FileWriter para permitir la escritura en el archivo
            FileWriter escritorArchivo = new FileWriter(nombreArchivo);

            // Se utiliza PrintWriter para facilitar la escritura de líneas de texto
            PrintWriter impresor = new PrintWriter(escritorArchivo);

            // Se agregan varias líneas de notas al archivo
            impresor.println("Hoy aprendi a manejar archivos de texto en Java.");
            impresor.println("Con los aprendisajes de programacion e agarrado mas cariño a esta carrera.");
            impresor.println("Con los conocimientos adquiridos en programacion se me an ocurrido ciertos proyectos de software.");

            // Se cierra el escritor para liberar los recursos
            impresor.close();
            System.out.println("Archivo escrito correctamente.\n");

        } catch (IOException e) {
            // Se muestra un mensaje en caso de que ocurra un error al escribir
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }

        // ===================== LECTURA DEL ARCHIVO =====================
        try {
            // Se crea un FileReader para acceder al contenido del archivo
            FileReader lectorArchivo = new FileReader(nombreArchivo);

            // Se usa BufferedReader para leer el archivo línea por línea
            BufferedReader lectorBuffer = new BufferedReader(lectorArchivo);

            String lineaLeida; // Variable temporal para almacenar cada línea

            System.out.println("Leyendo el contenido del archivo:\n");

            // Se recorre el archivo y se muestra cada línea en la consola
            while ((lineaLeida = lectorBuffer.readLine()) != null) {
                System.out.println("Nota: " + lineaLeida);
            }

            // Se cierra el lector para evitar fugas de memoria
            lectorBuffer.close();

        } catch (IOException e) {
            // Se muestra un mensaje en caso de error al leer
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

    }
}

