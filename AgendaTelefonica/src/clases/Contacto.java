package clases;

/**
 *
 * @author informatica
 */
public class Contacto {
    private int codigo;
    private String nombre;
    private String apellido;
    private String telefono; // Un solo teléfono directo

    // Constructor vacío
    public Contacto() {
    }

    // Constructor completo para crear contactos fácil
    public Contacto(int codigo, String nombre, String apellido, String telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
    }

    // --- GETTERS Y SETTERS ---

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getTelefono() {
        return telefono;
    }

    // ¡CORREGIDO AQUÍ! Recibe telefono y asigna telfono
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // VITAL: Convierte el objeto a una línea para guardar en el archivo (.txt)
    @Override
    public String toString() {
        return telefono + ";" + nombre + ";" + apellido;
    }
}