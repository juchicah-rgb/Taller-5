package clases;

import java.io.*;
import java.util.ArrayList;

public class ManejadorArchivo {
    private static final String RUTA_ARCHIVO = "contactos.txt";

    // GUARDAR TODO: Coge la lista de la memoria y la escribe en el archivo .txt
    public static void guardarArchivo(ArrayList<Contacto> contactos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA_ARCHIVO, false))) { 
            // Usamos 'false' para limpiar el archivo y escribir la lista actualizada
            for (Contacto c : contactos) {
                pw.println(c.toString()); // Usa el método toString() que configuramos antes
            }
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // CARGAR TODO: Lee el archivo .txt línea por línea al abrir el programa
    public static ArrayList<Contacto> cargarArchivo() {
        ArrayList<Contacto> contactos = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);
        
        // Si el archivo no existe todavía, devolvemos la lista vacía
        if (!archivo.exists()) {
            return contactos;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    // Rompemos la línea por los puntos y comas (;)
                    String[] datos = linea.split(";");
                    if (datos.length == 3) {
                        Contacto c = new Contacto();
                        c.setTelefono(datos[0]); // El teléfono quedó como identificador
                        c.setNombre(datos[1]);
                        c.setApellido(datos[2]);
                        contactos.add(c);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }
        return contactos;
    }
}