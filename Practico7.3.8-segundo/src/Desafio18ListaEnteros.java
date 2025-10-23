import java.util.ArrayList;
import java.util.Arrays;

public class Desafio18ListaEnteros {

    public static void main(String[] args) {

        // 1. Creación e inicialización del ArrayList de enteros (Integer)
        // Usamos Arrays.asList para una inicialización rápida de la lista de números.
        ArrayList<Integer> numeros = new ArrayList<>(
                Arrays.asList(10, 20, 35, 40, 50, 75, 10)
        );

        // 2. Variables para el cálculo
        int suma = 0;
        int cantidad = numeros.size();

        // El promedio se guarda como double para incluir decimales
        double promedio = 0.0;

        System.out.println("--- CÁLCULO DE PROMEDIO (Desafío 18) ---");
        System.out.println("Lista de valores: " + numeros);

        // 3. Calcular la suma de los valores
        // Se usa un bucle for-each para simplificar la iteración
        for (int numero : numeros) {
            suma += numero;
        }

        // 4. Calcular el promedio
        if (cantidad > 0) {
            // Se realiza un 'cast' (conversión) de 'suma' a double antes de la división
            // para asegurar que el resultado sea un número decimal preciso.
            promedio = (double) suma / cantidad;
        }

        // 5. Mostrar los resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Suma total de los números: " + suma);
        System.out.println("Cantidad de elementos: " + cantidad);
        System.out.printf("El promedio de los valores es: %.2f%n", promedio);
    }
}
