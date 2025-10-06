package colas;

public class Principal {

    public static void main(String[] args) {
        try {

            System.out.println("=== COLA CON ARRAYS (LINEAL) ===");
            ColaConArrays colaArray = new ColaConArrays();
            colaArray.insertar("1");
            colaArray.insertar("2");
            colaArray.insertar("3");

            System.out.println("Frente colaArray: " + colaArray.frenteCola());
            System.out.println("Quitar: " + colaArray.quitar());
            System.out.println("Nuevo frente: " + colaArray.frenteCola());

            colaArray.borrarCola();
            System.out.println("¿Vacía? " + colaArray.colaVacia());


            System.out.println("\n=== COLA CON ARRAY CIRCULAR ===");
            ColaConArrayCircular colaCirc = new ColaConArrayCircular(); 
            colaCirc.insertar("A");
            colaCirc.insertar("B");
            colaCirc.insertar("C");

            System.out.println("Frente colaCirc: " + colaCirc.frenteCola());
            System.out.println("Quitar: " + colaCirc.quitar());
            System.out.println("Nuevo frente: " + colaCirc.frenteCola());

            colaCirc.borrarCola();
            System.out.println("¿Vacía? " + colaCirc.colaVacia());


            System.out.println("\n=== COLA DINÁMICA ===");
            ColaDinamica colaDin = new ColaDinamica();
            colaDin.insertar("Uno");
            colaDin.insertar("Dos");
            colaDin.insertar("Tres");

            System.out.println("Frente colaDin: " + colaDin.frenteCola());
            System.out.println("Quitar: " + colaDin.quitar());
            System.out.println("Nuevo frente: " + colaDin.frenteCola());

            colaDin.borrarCola();
            System.out.println("¿Vacía? " + colaDin.colaVacia());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
