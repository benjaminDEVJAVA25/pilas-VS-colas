package pilas;

public class Principal {

    public static void main(String[] args) {

        //Pila dinamica
        PilaDinamica pd1 = new PilaDinamica();
        System.out.println(pd1.pilaVacia());
        System.out.println(pd1.elementoTop());
        System.out.println(pd1.sacarDeLaPila());
        System.out.println(pd1.tamanioPila());
        pd1.mostrarPila();
        pd1.insertarEnLaPila(12);
        pd1.insertarEnLaPila(1);
        pd1.insertarEnLaPila(3);
        pd1.insertarEnLaPila(-2);
        pd1.insertarEnLaPila(-15);
        pd1.insertarEnLaPila(31);
        pd1.mostrarPila();
        pd1.sacarDeLaPila();
        pd1.sacarDeLaPila();
        pd1.mostrarPila();
        System.out.println("\n");

        //Pila estatica 
        PilaEstatica p1 = new PilaEstatica(10);

        System.out.println(p1.estaLlena());
        System.out.println(p1.estaVacia());
        System.out.println(p1.sacarDeLaPila());
        System.out.println(p1.tamanio());
        System.out.println(p1.topDato());
        System.out.println(p1.topPosicion());
        p1.insertarAlaPila(12);
        p1.insertarAlaPila(-2);
        p1.insertarAlaPila(100);
        p1.insertarAlaPila(1);
        p1.insertarAlaPila(78);
        p1.insertarAlaPila(55);
        System.out.println(p1.estaLlena());
        System.out.println(p1.estaVacia());
        System.out.println(p1.sacarDeLaPila());
        System.out.println(p1.tamanio());
        System.out.println(p1.topDato());
        System.out.println(p1.topPosicion());
        p1.insertarAlaPila(12);
        p1.insertarAlaPila(8);
        p1.insertarAlaPila(89);
        p1.insertarAlaPila(16);
        p1.insertarAlaPila(21);
        p1.insertarAlaPila(23);
        System.out.println(p1.topPosicion());
        System.out.println(p1.topDato());
    }

}
