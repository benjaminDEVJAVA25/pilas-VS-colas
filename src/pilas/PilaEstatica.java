package pilas;

public class PilaEstatica {
    //creamos dos atributos que nos permitan  declarar un arreglo y una variable q sirva como indice 

    private int[] pila;
    private int top;

    public PilaEstatica(int tamanio) {
        this.pila = new int[tamanio];
        top = -1;
    }

    //metodo para ver si la pila esta llena
    public boolean estaLlena() {
        return pila.length - 1 == top;
    }

    //metodo para saber si la pila esta vacia
    public boolean estaVacia() {
        return top == -1;
    }

    //metodo para ingresar dato a la pila
    public void insertarAlaPila(int dato) {
        if (!estaLlena()) {
            pila[++top] = dato;
        } else {
            System.out.println("Pila completamente llena");
        }
    }

    //metodo para sacar elementos de la pila
    public int sacarDeLaPila() {
        if (!estaVacia()) {
            int fuera = pila[top];
            top--;
            return fuera;
        } else {
            System.out.println("Pila completamente vacia");
            return -1;
        }
    }

    //metodo para saber el tamaño de la pila
    public int tamanio() {
        return pila.length;
    }

    //metodo para saber el elemento top
    public int topDato() {
        if (!estaVacia()) {
            return pila[top];
        } else {
            System.out.println("Pila completamente vacia");
            return -1;
        }
    }

    //metodo para saber en q posicion esta top
    public int topPosicion() {
        return top;
    }

}
