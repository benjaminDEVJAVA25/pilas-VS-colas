package pilas;

public class PilaDinamica {

    private NodoPila top;
    private int tama;

    public PilaDinamica() {
        top = null;
        tama = 0;
    }

    //metodo para saber si la pila esta vacia
    public boolean pilaVacia() {
        return top == null;
    }

    //metodo para insertar elementos a la pila
    public void insertarEnLaPila(int dato) {
        top = new NodoPila(dato, top);
        tama++;
    }

    //metodo para sacer elementos de la pila 
    public int sacarDeLaPila() {
        if (!pilaVacia()) {
            int fuera = top.dato;
            top = top.enlace;
            tama--;
            return fuera;
        } else {
            System.out.println("Pila completamente vacia ");
            return -1;
        }
    }

    //metodo para saber el tamaño de la pila
    public int tamanioPila() {
        return tama;
    }

    //metodo para saber el elemento top de la pila
    public int elementoTop() {
        if (!pilaVacia()) {
            return top.dato;
        } else {
            System.out.println("Pila completamente vacia ");
            return -1;
        }
    }

    //mostrar pila
    public void mostrarPila() {
        NodoPila aux = top;
        while (aux != null) {
            System.out.print("[" + aux.dato + "]--> ");
            aux = aux.enlace;
        }
        System.out.println();
    }

}
