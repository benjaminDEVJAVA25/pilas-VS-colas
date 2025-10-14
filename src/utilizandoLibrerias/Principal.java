package utilizandoLibrerias;

public class Principal {

    public static void main(String[] args) {
        // === PILA (usando Stack) ===
        System.out.println("=== DEMO DE PILA (Stack) ===");
        PilaConStack pilaLibros = new PilaConStack();

        pilaLibros.push("📘 Matemáticas");
        pilaLibros.push("📗 Programación");
        pilaLibros.push("📙 Física");

        System.out.println("Pila de libros: " + pilaLibros);
        System.out.println("Libro en el tope: " + pilaLibros.peek());
        System.out.println("Sacando: " + pilaLibros.pop());
        System.out.println("Pila ahora: " + pilaLibros);
        System.out.println();

        // === COLA (usando Queue) ===
        System.out.println("=== DEMO DE COLA (Queue) ===");
        ColaConQueue colaClientes = new ColaConQueue();

        colaClientes.enqueue("👩 Ana");
        colaClientes.enqueue("👨 Luis");
        colaClientes.enqueue("👩‍🦰 María");

        System.out.println("Cola de clientes: " + colaClientes);
        System.out.println("Atendiendo: " + colaClientes.dequeue());
        System.out.println("Siguiente en fila: " + colaClientes.peek());
        System.out.println("Cola ahora: " + colaClientes);
    }

}
