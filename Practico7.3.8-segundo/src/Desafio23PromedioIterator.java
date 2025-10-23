import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Desafio23PromedioIterator {

    public static void main(String[] args) {

        // 1. Declaración e inicialización del ArrayList de Double (precios)
        List<Double> precios = new ArrayList<>();

        // Agregar precios de ejemplo
        precios.add(15.50);
        precios.add(22.75);
        precios.add(5.00);
        precios.add(10.25);
        precios.add(30.00);

        // 2. Variables para el cálculo
        double sumaTotal = 0.0;
        int contador = 0; // Se usará para contar los elementos
        double promedio = 0.0;

        System.out.println("--- CÁLCULO DE PROMEDIO CON ITERATOR (Desafío 23) ---");
        System.out.println("Lista de precios: " + precios);

        // 3. Obtener el Iterator
        Iterator<Double> iterator = precios.iterator();

        // 4. Recorrer la lista usando el Iterator y calcular la suma
        // El método hasNext() verifica si hay más elementos.
        while (iterator.hasNext()) {
            // El método next() obtiene el siguiente elemento y avanza el puntero.
            double precioActual = iterator.next();
            sumaTotal += precioActual;
            contador++; // Incrementamos el contador por cada elemento visitado
        }

        // 5. Calcular el promedio
        if (contador > 0) {
            promedio = sumaTotal / contador;
        }

        // 6. Mostrar los resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.printf("Suma total de precios: $%.2f%n", sumaTotal);
        System.out.println("Cantidad de elementos: " + contador);
        System.out.printf("El promedio de los precios es: $%.2f%n", promedio);
    }
}
