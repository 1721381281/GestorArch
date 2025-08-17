
//Archivo Vacío Excepción
// Excepción personalizada para mostrar que un archivo está vacío
public class ArchivoVacioException extends Exception {
    public ArchivoVacioException(String mensaje) {
        super(mensaje);
    }

    public ArchivoVacioException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}


import java.io.*;

/**
 * Clase encargada de ejecutar operaciones básicas de archivos.
 * Brinda métodos para guardar y leer el contenido de archivos de texto.
 */
public class GestorDeArchivo {

    /**
     * Escribe el contenido recibido en un archivo de texto.
     *
     * @param nombreArchivo ruta del archivo
     * @param contenido     contenido a escribir
     * @throws IOException si ocurre un error de E/S
     */
    public void guardar(String nombreArchivo, String contenido) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
            writer.write(contenido != null ? contenido : "");
        }
    }

    /**
     * Lee el contenido de un archivo y lo devuelve como una cadena.
     * Cada línea leída se añade con un salto de línea al final.
     *
     * @param nombreArchivo ruta del archivo
     * @return contenido del archivo (con saltos de línea)
     * @throws IOException si ocurre un error de E/S
     */
    public String leer(String nombreArchivo) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append(linea).append(System.lineSeparator());
            }
        }
        return sb.toString();
    }
}

