package Taller;

import java.util.Scanner;
import java.util.Stack;

public class EditorTexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> pila = new Stack<>();

        System.out.println("Introduce el número de operaciones:");
        int n = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer tras leer el número

        for (int i = 0; i < n; i++) {
            String operacion = sc.nextLine().trim();

            if (operacion.equalsIgnoreCase("DESHACER")) {
                if (!pila.isEmpty()) {
                    pila.pop(); // Eliminamos la última palabra
                }
            } else {
                pila.push(operacion); // Añadimos la palabra
            }
        }

        // Paso 4: Mostrar el resultado
        System.out.println("\nTexto final:");
        mostrarTextoFinal(pila);

        sc.close();
    }

    // Metodo para mostrar el texto en orden original
    public static void mostrarTextoFinal(Stack<String> pila) {
        // En Java, el for-each en una Stack recorre desde el fondo hacia arriba
        for (String palabra : pila) {
            System.out.print(palabra + " ");
        }
    }
}