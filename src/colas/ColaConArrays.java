package colas;

public class ColaConArrays {

    private final int MAXTAMA = 20;
    private Object[] datos;
    private int frente, fin;

    public ColaConArrays() {
        frente = 0;
        fin = -1;
        datos = new Object[MAXTAMA];
    }

    public void insertar(Object elemento) throws Exception {
        if (colaLLena()) {
            throw new Exception("Cola llena Overflow");
        }
        datos[++fin] = elemento;
    }

    public Object quitar() throws Exception {
        if (!colaVacia()) {
            return datos[frente++];
        } else {
            throw new Exception("Cola vacia");
        }

    }

    public Object frenteCola() throws Exception {
        if (!colaVacia()) {
            return datos[frente];
        } else {
            throw new Exception("Cola vacia ");
        }
    }

    public void borrarCola() {
        frente = 0;
        fin = -1;
    }

    public boolean colaVacia() {
        return frente > fin;
    }

    public boolean colaLLena() {
        return (fin == MAXTAMA - 1);
    }

}
