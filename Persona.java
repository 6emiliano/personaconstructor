// Clase Persona con atributos nombre y apellido
public class Persona {

    // Atributos de la clase
    private String nombre;
    private String apellido;

    // Getter para nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para apellido
    public String getApellido() {
        return apellido;
    }

    // Setter para apellido
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // Representación en texto de la persona
    @Override
    public String toString() {
        return nombre + " " + apellido;
    }
}
