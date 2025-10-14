package navegadorWeb;

public class Navegador {
    private String current;
    private final PilaString back;
    private final PilaString forward;
    private final ColaString history;

    public Navegador() {
        back = new PilaString();
        forward = new PilaString();
        history = new ColaString();
        current = null;
    }

    public void abrir(String url) {
        if (current != null) back.push(current);
        current = url;
        forward.clear();
        history.enqueue(url);
        System.out.println("Abriendo: " + url);
    }

    public void atras() {
        if (back.isEmpty()) {
            System.out.println("No hay página atrás.");
            return;
        }
        forward.push(current);
        current = back.pop();
        history.enqueue(current);
        System.out.println("Atrás -> " + current);
    }

    public void adelante() {
        if (forward.isEmpty()) {
            System.out.println("No hay página adelante.");
            return;
        }
        back.push(current);
        current = forward.pop();
        history.enqueue(current);
        System.out.println("Adelante -> " + current);
    }

    public String obtenerActual() { return current; }

    public void mostrarEstado() {
        System.out.println("=== Estado del Navegador ===");
        System.out.println("Back stack: " + back);
        System.out.println("Página actual: " + (current == null ? "—" : current));
        System.out.println("Forward stack: " + forward);
        System.out.println("Historial (FIFO): " + history);
        System.out.println("============================");
    }

    public void mostrarHistorial() {
        System.out.println("Historial (orden de visitas): " + history);
    }

    public static void main(String[] args) {
        Navegador nav = new Navegador();

        nav.abrir("https://www.google.com");
        nav.abrir("https://github.com");
        nav.abrir("https://stackoverflow.com");
        nav.mostrarEstado();

        nav.atras();           
        nav.mostrarEstado();

        nav.atras();           
        nav.adelante();        
        nav.mostrarEstado();

        nav.abrir("https://es.stackoverflow.com"); 
        nav.mostrarEstado();

        nav.mostrarHistorial();
    }
}
