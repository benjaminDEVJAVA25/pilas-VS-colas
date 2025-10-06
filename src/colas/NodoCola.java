package colas;

public class NodoCola {

    private Object elemento;
    private NodoCola enlace;

    public NodoCola(Object elemento) {
        this.elemento = elemento;
        this.enlace = null;
    }

    public Object getElemento() {
        return elemento;
    }

    public NodoCola getEnlace() {
        return enlace;
    }

    public void setElemento(Object elemento) {
        this.elemento = elemento;
    }

    public void setEnlace(NodoCola enlace) {
        this.enlace = enlace;
    }

}
