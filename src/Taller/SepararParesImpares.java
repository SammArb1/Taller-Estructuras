package Taller;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class SepararParesImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce n:");
        int n = sc.nextInt();

        Queue<Integer> original = new LinkedList<>();
        Queue<Integer> pares = new LinkedList<>();
        Queue<Integer> impares = new LinkedList<>();

        System.out.println("Introduce los números:");
        for (int i = 0; i < n; i++) {
            original.add(sc.nextInt());
        }

        // Proceso de separación
        while (!original.isEmpty()) {
            int num = original.poll();
            if (num % 2 == 0) {
                pares.add(num);
            } else {
                impares.add(num);
            }
        }

        // Mostrar resultado: Primero pares, luego impares
        StringBuilder resultado = new StringBuilder();

        while (!pares.isEmpty()) {
            resultado.append(pares.poll()).append(" ");
        }

        while (!impares.isEmpty()) {
            resultado.append(impares.poll()).append(" ");
        }

        System.out.println("Salida:");
        System.out.println(resultado.toString().trim());

        sc.close();
    }
}
