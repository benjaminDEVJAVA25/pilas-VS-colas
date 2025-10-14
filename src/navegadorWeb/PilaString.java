package navegadorWeb;

import java.util.NoSuchElementException;

public class PilaString {
     private static class Node {
        String value;
        Node next;
        Node(String v) { value = v; }
    }
    private Node top;
    private int size = 0;

    public void push(String val) {
        Node n = new Node(val);
        n.next = top;
        top = n;
        size++;
    }

    public String pop() {
        if (isEmpty()) throw new NoSuchElementException("Pila vacía");
        String val = top.value;
        top = top.next;
        size--;
        return val;
    }

    public String peek() {
        if (isEmpty()) throw new NoSuchElementException("Pila vacía");
        return top.value;
    }

    public boolean isEmpty() { return top == null; }
    public int size() { return size; }

    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node cur = top;
        while (cur != null) {
            sb.append(cur.value);
            cur = cur.next;
            if (cur != null) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}


