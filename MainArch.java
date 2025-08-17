
//Main, guardar, leer, VerificarNoVacío y try-catch 
public class Main {
    public static void main(String[] args) {
        GestorDeArchivo gestor = new GestorDeArchivo();
        ValidadorArchivo validador = new ValidadorArchivo();
        String nombreArchivo = "archivo.txt";
        String contenido = "Primera línea
Segunda línea";

        try {
            // Escribir contenido en el archivo
            gestor.guardar(nombreArchivo, contenido);

            // Leer el contenido del archivo
            String leido = gestor.leer(nombreArchivo);
            System.out.println("Contenido leído:");
            System.out.print(leido);

            // Verificar si el archivo está vacío
            validador.verificarNoVacio(nombreArchivo);
            System.out.println("El archivo no está vacío.");

        } catch (ArchivoVacioException ave) {
            System.out.println("Error: el archivo está vacío.");
            System.out.println(ave.getMessage());
        } catch (java.io.IOException ioe) {
            System.out.println("Error de E/S: " + ioe.getMessage());
        } catch (RuntimeException re) {
            System.out.println("Error de ejecución: " + re.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}

