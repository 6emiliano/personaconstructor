import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ListarPersonasVazquez {

    public static void main(String[] args) {

        // Crear 5 objetos Persona y asignar nombre y apellido con setters
        Persona p1 = new Persona();
        p1.setNombre("Carlos");
        p1.setApellido("García");

        Persona p2 = new Persona();
        p2.setNombre("María");
        p2.setApellido("López");

        Persona p3 = new Persona();
        p3.setNombre("Andrés");
        p3.setApellido("Martínez");

        Persona p4 = new Persona();
        p4.setNombre("Sofía");
        p4.setApellido("Fernández");

        Persona p5 = new Persona();
        p5.setNombre("Lucía");
        p5.setApellido("Rodríguez");

        // Agregar los objetos a una lista
        List<Persona> personas = new ArrayList<>();
        personas.add(p1);
        personas.add(p2);
        personas.add(p3);
        personas.add(p4);
        personas.add(p5);

        // --- Ordenar alfabéticamente por NOMBRE ---
        Collections.sort(personas, Comparator.comparing(Persona::getNombre));
        System.out.println("=== Ordenado por Nombre (A-Z) ===");
        for (Persona p : personas) {
            System.out.println(p);
        }

        // --- Ordenar alfabéticamente por APELLIDO ---
        Collections.sort(personas, Comparator.comparing(Persona::getApellido));
        System.out.println("\n=== Ordenado por Apellido (A-Z) ===");
        for (Persona p : personas) {
            System.out.println(p);
        }

        // --- Ordenar inversamente por APELLIDO ---
        Collections.sort(personas, Comparator.comparing(Persona::getApellido).reversed());
        System.out.println("\n=== Ordenado por Apellido (Z-A) ===");
        for (Persona p : personas) {
            System.out.println(p);
        }
    }
}
