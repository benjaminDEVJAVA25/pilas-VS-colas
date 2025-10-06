package pilas;

public class NodoPila {

    public int dato;
    public NodoPila enlace;

    public NodoPila(int dato, NodoPila enlace) {
        this.dato = dato;
        this.enlace = enlace;
    }

}
