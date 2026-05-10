package Taller;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RotarCola {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer n y k
        System.out.println("Introduce n (tamaño) y k (rotaciones):");
        int n = sc.nextInt();
        int k = sc.nextInt();

        Queue<Integer> cola = new LinkedList<>();

        // Leer los n elementos
        System.out.println("Introduce los " + n + " elementos:");
        for (int i = 0; i < n; i++) {
            cola.add(sc.nextInt());
        }

        // Realizar la rotación k veces
        // Optimizamos: k = k % n (si n=5 y k=7, rotar 7 es lo mismo que rotar 2)
        if (n > 0) {
            k = k % n;
            for (int i = 0; i < k; i++) {
                int frente = cola.poll(); // Saca el primero
                cola.add(frente);         // Lo pone al final
            }
        }

        // Mostrar resultado
        System.out.println("Cola rotada:");
        while (!cola.isEmpty()) {
            System.out.print(cola.poll() + " ");
        }

        sc.close();
    }
}