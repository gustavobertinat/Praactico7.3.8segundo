import java.util.ArrayList;
import java.util.Scanner;

public class Desafio17ListaNombres {

    public static void main(String[] args) {
        // 1. Inicialización de Scanner para la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // 2. Declaración e inicialización del ArrayList para almacenar los nombres
        ArrayList<String> listaNombres = new ArrayList<>();

        // Variable de control para el bucle
        String nombre;

        System.out.println("--- GESTOR DE NOMBRES (Desafío 17) ---");
        System.out.println("Ingrese los nombres. Escriba 'FIN' para terminar.");

        // 3. Bucle para ingresar nombres
        do {
            System.out.print("Ingrese nombre: ");
            nombre = scanner.nextLine();

            // Verificar si el usuario desea terminar (ignora mayúsculas/minúsculas)
            if (!nombre.equalsIgnoreCase("FIN")) {
                // Añadir el nombre al ArrayList
                listaNombres.add(nombre);
            }

        } while (!nombre.equalsIgnoreCase("FIN"));

        // 4. Mostrar los resultados
        System.out.println("\n--- NOMBRES ALMACENADOS ---");

        if (listaNombres.isEmpty()) {
            System.out.println("No se ingresó ningún nombre.");
        } else {
            // Recorrer el ArrayList y mostrar cada nombre
            for (int i = 0; i < listaNombres.size(); i++) {
                System.out.println((i + 1) + ". " + listaNombres.get(i));
            }

            // Opcional: Mostrar la cantidad total de nombres
            System.out.println("\nTotal de nombres ingresados: " + listaNombres.size());
        }

        // 5. Cerrar el Scanner
        scanner.close();
    }
}