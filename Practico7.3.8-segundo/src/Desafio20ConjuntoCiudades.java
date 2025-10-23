import java.util.HashSet;
import java.util.Set; // Utilizado para declarar el HashSet

public class Desafio20ConjuntoCiudades {

    public static void main(String[] args) {

        // 1. Declaración e inicialización del HashSet de String (Ciudades)
        // HashSet no permite elementos duplicados y no mantiene un orden de inserción.
        Set<String> ciudades = new HashSet<>();

        System.out.println("--- CONJUNTO DE CIUDADES (Desafío 20) ---");

        // 2. Agregar nombres de ciudades (String)
        ciudades.add("Montevideo");
        ciudades.add("Salto");
        ciudades.add("Maldonado");
        ciudades.add("Rocha");
        ciudades.add("Colonia"); // Ciudad que queremos verificar
        ciudades.add("Salto"); // Intento de duplicado (será ignorado por el HashSet)

        System.out.println("Ciudades añadidas al conjunto: " + ciudades.size());

        // 3. Mostrar todas las ciudades presentes
        System.out.println("\n--- LISTADO DE CIUDADES ---");
        // El bucle for-each es ideal para recorrer conjuntos
        for (String ciudad : ciudades) {
            System.out.println("- " + ciudad);
        }

        // 4. Verificar si "Colonia" está presente
        String ciudadBuscada = "Colonia";

        System.out.println("\n--- VERIFICACIÓN ---");

        // El método contains() es la forma más rápida de verificar la presencia
        // de un elemento en un HashSet.
        if (ciudades.contains(ciudadBuscada)) {
            System.out.println("✅ La ciudad \"" + ciudadBuscada + "\" SÍ está presente en el conjunto.");
        } else {
            System.out.println("❌ La ciudad \"" + ciudadBuscada + "\" NO está presente en el conjunto.");
        }
    }
}
