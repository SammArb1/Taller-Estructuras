import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Integer> lista = new Stack<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);
        System.out.println(lista.peek());
        lista.pop();
        System.out.println(lista.peek());


    }
}