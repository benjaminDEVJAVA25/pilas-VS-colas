package navegadorWeb;

import java.util.NoSuchElementException;

public class ColaString {

    private static class Node {

        String value;
        Node next;

        Node(String v) {
            value = v;
        }
    }
    private Node head, tail;
    private int size = 0;

    public void enqueue(String val) {
        Node n = new Node(val);
        if (tail != null) {
            tail.next = n;
        }
        tail = n;
        if (head == null) {
            head = n;
        }
        size++;
    }

    public String dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cola vacía");
        }
        String val = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return val;
    }

    public String peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cola vacía");
        }
        return head.value;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node cur = head;
        while (cur != null) {
            sb.append(cur.value);
            cur = cur.next;
            if (cur != null) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
