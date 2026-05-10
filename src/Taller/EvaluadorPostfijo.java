package Taller;

import java.util.Stack;
import java.util.Scanner;

public class EvaluadorPostfijo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la expresión postfija:");
        String entrada = sc.nextLine();

        System.out.println("Resultado: " + evaluar(entrada));
    }

    public static int evaluar(String expresion) {
        Stack<Integer> pila = new Stack<>();
        String[] elementos = expresion.split(" ");

        for (String e : elementos) {
            // Si es un operador
            if (e.equals("+") || e.equals("-") || e.equals("*") || e.equals("/")) {
                // Sacamos los dos operandos (OJO: el orden importa en resta y división)
                int operando2 = pila.pop();
                int operando1 = pila.pop();

                switch (e) {
                    case "+": pila.push(operando1 + operando2); break;
                    case "-": pila.push(operando1 - operando2); break;
                    case "*": pila.push(operando1 * operando2); break;
                    case "/": pila.push(operando1 / operando2); break;
                }
            } else {
                // Si es un número, lo convertimos y lo apilamos
                pila.push(Integer.parseInt(e));
            }
        }
        return pila.pop(); // El último elemento en la pila es el resultado final
    }
}
