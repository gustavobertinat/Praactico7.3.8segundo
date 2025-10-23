import java.util.HashMap;
import java.util.Map;

public class Desafio19CatalogoProductos {

    public static void main(String[] args) {

        // 1. Declaración e inicialización del HashMap
        // Clave (Key): Integer (Código) | Valor (Value): String (Nombre)
        HashMap<Integer, String> catalogo = new HashMap<>();

        System.out.println("--- CATÁLOGO DE PRODUCTOS (Desafío 19) ---");

        // 2. Agregar elementos al HashMap
        // El método put(clave, valor) inserta un par clave-valor.
        catalogo.put(101, "Mouse óptico");
        catalogo.put(205, "Teclado mecánico");
        catalogo.put(310, "Monitor LED 24\"");
        catalogo.put(400, "Webcam HD");
        catalogo.put(550, "Disco Duro SSD 1TB");

        System.out.println("Productos agregados al catálogo: " + catalogo.size());

        // 3. Mostrar todos los productos y sus claves (códigos)
        System.out.println("\n--- LISTADO COMPLETO DEL CATÁLOGO ---");

        // Se itera usando entrySet() para obtener la clave y el valor de cada par
        for (Map.Entry<Integer, String> producto : catalogo.entrySet()) {

            // Imprimir la clave (código) y el valor (nombre)
            System.out.println("Código: " + producto.getKey() + " | Nombre: " + producto.getValue());
        }

    }
}