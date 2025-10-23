import java.util.Map;
import java.util.TreeMap;

public class Desafio22Diccionario {

    public static void main(String[] args) {

        // 1. Declaración e inicialización del TreeMap
        // Clave (Key): String (Palabra en inglés)
        // Valor (Value): String (Traducción al español)
        TreeMap<String, String> diccionario = new TreeMap<>();

        System.out.println("--- DICCIONARIO ORDENADO (Desafío 22) ---");

        // 2. Agregar palabras y traducciones
        // El TreeMap las ordenará automáticamente por la clave (inglés).
        diccionario.put("challenge", "desafío");
        diccionario.put("program", "programa");
        diccionario.put("code", "código");
        diccionario.put("solution", "solución");
        diccionario.put("java", "java");

        System.out.println("Palabras añadidas al diccionario: " + diccionario.size());

        // 3. Mostrar las palabras y sus traducciones en orden alfabético
        System.out.println("\n--- DICCIONARIO (Ordenado por inglés) ---");

        // Iteramos usando entrySet(). El TreeMap garantiza que la iteración
        // se haga en el orden natural de las claves (alfabético para Strings).
        for (Map.Entry<String, String> entrada : diccionario.entrySet()) {

            // entrada.getKey() es la palabra en inglés
            // entrada.getValue() es la traducción en español
            System.out.println(entrada.getKey() + " -> " + entrada.getValue());
        }
    }
}
