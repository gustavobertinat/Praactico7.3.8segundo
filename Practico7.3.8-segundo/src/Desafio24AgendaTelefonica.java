import java.util.HashMap;
import java.util.Map;

public class Desafio24AgendaTelefonica {

    public static void main(String[] args) {

        // 1. Declaración e inicialización del HashMap
        // Clave (Key): String (Nombre del contacto)
        // Valor (Value): String (Número de teléfono, se usa String para preservar formatos como '+' o guiones)
        HashMap<String, String> agenda = new HashMap<>();

        System.out.println("--- AGENDA TELEFÓNICA (Desafío 24) ---");

        // 2. Agregar contactos a la agenda
        // El método put(clave, valor) agrega un nuevo contacto.
        agenda.put("Ana Torres", "099-123456");
        agenda.put("Luis Méndez", "098-987654");
        agenda.put("Sofía Castro", "+598-234567");
        agenda.put("Juan Pérez", "094-555111");

        System.out.println("Contactos añadidos a la agenda: " + agenda.size());

        // 3. Mostrar todos los contactos (Nombre y Teléfono)
        System.out.println("\n--- LISTADO DE CONTACTOS ---");

        // Iteramos usando entrySet() para acceder al nombre (clave) y al teléfono (valor)
        for (Map.Entry<String, String> contacto : agenda.entrySet()) {

            // contacto.getKey() obtiene el nombre
            // contacto.getValue() obtiene el teléfono
            System.out.println("Nombre: " + contacto.getKey() + " | Teléfono: " + contacto.getValue());
        }

        // 4. Ejemplo opcional: Obtener un teléfono específico por clave
        String contactoBuscado = "Ana Torres";
        String telefono = agenda.get(contactoBuscado);

        System.out.println("\n--- BÚSQUEDA RÁPIDA ---");
        System.out.println("Teléfono de " + contactoBuscado + ": " + telefono);
    }
}