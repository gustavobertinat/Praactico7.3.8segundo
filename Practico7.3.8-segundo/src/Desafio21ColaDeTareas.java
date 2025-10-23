import java.util.LinkedList;
import java.util.Queue;

public class Desafio21ColaDeTareas {

    public static void main(String[] args) {

        // 1. Declaración e inicialización del LinkedList como una Queue (Cola)
        Queue<String> colaTareas = new LinkedList<>();

        System.out.println("--- COLA DE TAREAS PENDIENTES (Desafío 21) ---");

        // 2. Agregar tareas a la cola (offer() agrega al final)
        colaTareas.offer("Enviar informe mensual");
        colaTareas.offer("Revisar correos pendientes");
        colaTareas.offer("Llamar al proveedor A");
        colaTareas.offer("Organizar el escritorio");

        System.out.println("Cola de tareas inicial: " + colaTareas);
        System.out.println("Tareas pendientes: " + colaTareas.size());

        // 3. Extraer y procesar la primera tarea (poll() saca del frente)
        System.out.println("\n--- PROCESANDO TAREAS ---");

        String primeraTareaProcesada = colaTareas.poll();

        if (primeraTareaProcesada != null) {
            System.out.println("✅ Tarea completada (extraída): \"" + primeraTareaProcesada + "\"");
        } else {
            System.out.println("La cola estaba vacía.");
        }

        // 4. Mostrar la siguiente tarea en orden (peek() mira sin eliminar)
        System.out.println("\n--- SIGUIENTE TAREA EN LA COLA ---");

        String siguienteTarea = colaTareas.peek();

        if (siguienteTarea != null) {
            System.out.println("➡️ La siguiente tarea pendiente es: \"" + siguienteTarea + "\"");
        } else {
            System.out.println("La cola ha quedado vacía. ¡Buen trabajo!");
        }

        System.out.println("\nCola de tareas final: " + colaTareas);
        System.out.println("Tareas restantes: " + colaTareas.size());
    }
}