package utilizandoLibrerias;

import java.util.Stack;

public class PilaConStack {

    private final Stack<String> pila;

    public PilaConStack() {
        pila = new Stack<>();
    }

    // Insertar elemento (push)
    public void push(String valor) {
        pila.push(valor);
    }

    // Sacar elemento (pop)
    public String pop() {
        if (pila.isEmpty()) {
            System.out.println("⚠️ La pila está vacía.");
            return null;
        }
        return pila.pop();
    }

    // Consultar el elemento en el tope
    public String peek() {
        if (pila.isEmpty()) {
            System.out.println("⚠️ La pila está vacía.");
            return null;
        }
        return pila.peek();
    }

    // Verificar si está vacía
    public boolean isEmpty() {
        return pila.isEmpty();
    }

    // Tamaño actual
    public int size() {
        return pila.size();
    }

    // Vaciar la pila
    public void clear() {
        pila.clear();
    }

    @Override
    public String toString() {
        return pila.toString();
    }

}
