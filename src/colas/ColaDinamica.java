package colas;

public class ColaDinamica {

    private NodoCola frente, fin;

    public ColaDinamica() {
        frente = fin = null;
    }

    public void insertar(Object elemento) {
        NodoCola aux;
        aux = new NodoCola(elemento);
        if (colaVacia()) {
            frente = fin = aux;

        } else {
            fin.setEnlace(aux);
            fin = aux;
        }
    }

    public Object quitar() throws Exception {
        Object aux;
        if (!colaVacia()) {
            aux = frente.getElemento();
            frente = frente.getEnlace();
            if(frente == null){
                fin = null;
            }
        } else {
            throw new Exception("No se puede eliminar de una cola vacia");
        }
        return aux;
    }

    public void borrarCola() {
        for (; frente != null;) {
            frente = frente.getEnlace();
        }
        System.gc();
    }

    public Object frenteCola() throws Exception {
        if (colaVacia()) {
            throw new Exception("Cola vacia");
        }
        return (frente.getElemento());
    }

    public boolean colaVacia() {
        return (frente == null);
    }

}
