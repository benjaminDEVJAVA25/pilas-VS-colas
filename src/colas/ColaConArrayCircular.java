package colas;

public class ColaConArrayCircular {

    private final int TAMACOLA = 19;
    private int frente, fin;
    private Object[] colaCircular;

    private int siguiente(int r) {
        return (r + 1) % TAMACOLA;
    }

    public ColaConArrayCircular() {
        frente = 0;
        fin = (TAMACOLA - 1);
        colaCircular = new Object[TAMACOLA];
    }

    //Operaciones de modificacion
    public void insertar(Object elemento) throws Exception {
        if (!colaLLena()) {
            fin = siguiente(fin);
            colaCircular[fin] = elemento;
        } else{
            throw new Exception("Cola llena");
        }
    }
    
    public Object quitar() throws Exception{
        if(!colaVacia()){
            Object aux = colaCircular[frente];
            frente = siguiente(frente);
            return aux;
        } else {
            throw new Exception("Cola vacia");
        }
    }
    
    public void borrarCola(){
        frente = 0;
        fin = TAMACOLA-1;
    }
    
    
    public Object frenteCola() throws Exception{
        if(!colaVacia()){
            return colaCircular[frente];
        } else {
            throw new Exception("No hay elemento en la cola");
        }
    }
    
    public boolean colaVacia(){
        return (frente == siguiente(fin));
    }

    public boolean colaLLena() {
        return (frente == siguiente(siguiente(fin)));
    }
}
