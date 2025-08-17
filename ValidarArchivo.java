
//Validar Archivo 
import java.io.*;

/**
 * Validador encargado de verificar que un archivo no esté vacío.
 * Lanza ArchivoVacioException cuando el archivo no contiene contenido.
 */
public class ValidadorArchivo {

    /**
     * Verifica que el archivo no esté vacío.
     * Lee todo el contenido con BufferedReader y, si no hay
     * contenido (tras eliminar espacios en blanco), lanza
     * ArchivoVacioException.
     *
     * @param nombreArchivo ruta del archivo a verificar
     * @throws ArchivoVacioException si el archivo está vacío
     */
    public void verificarNoVacio(String nombreArchivo) throws ArchivoVacioException {
        StringBuilder contenido = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                contenido.append(linea).append(System.lineSeparator());
            }
        } catch (IOException e) {
            // En caso de error de E/S, envolvemos en una excepción de ejecución
            throw new RuntimeException("Error al leer el archivo: " + e.getMessage(), e);
        }

        if (contenido.toString().trim().isEmpty()) {
            throw new ArchivoVacioException("El archivo '" + nombreArchivo + "' está vacío.");
        }
    }
}




