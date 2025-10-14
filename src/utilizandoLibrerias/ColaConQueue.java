package utilizandoLibrerias;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class ColaConQueue {
        private final Queue<String> queue = new LinkedList<>();

    public void enqueue(String valor) {
        queue.offer(valor); // añade al final
    }

    public String dequeue() {
        return queue.poll(); // devuelve y elimina el frente, o null si está vacía
    }

    public String peek() {
        return queue.peek(); // solo mira el frente
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public void clear() {
        queue.clear();
    }

    @Override
    public String toString() {
        // Mostrar de frente -> final (orden FIFO)
        StringBuilder sb = new StringBuilder("[");
        Iterator<String> it = queue.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

}
