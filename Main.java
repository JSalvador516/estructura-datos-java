public class Main {

    public static void main(String[] args) {

        System.out.println("=== LISTA SIMPLE ===");

        ListaSimple<Integer> lista = new ListaSimple<>();

        lista.agregarInicio(10);
        lista.agregarInicio(5);

        System.out.println(lista.imprimir());
        System.out.println("size=" + lista.size());

        lista.agregarFinal(20);

        System.out.println(lista.imprimir());

        System.out.println("buscar 10: " + lista.buscarValor(10));
        System.out.println("buscar 99: " + lista.buscarValor(99));

        System.out.println("remover: " + lista.removerInicio());

        System.out.println(lista.imprimir());

        System.out.println(lista.removerInicio());
        System.out.println(lista.removerInicio());

        System.out.println(lista.imprimir());


        System.out.println("\n=== LISTA DOBLE ===");

        DobleLista<String> listaDoble = new DobleLista<>();

        listaDoble.agregarFinal("A");
        listaDoble.agregarFinal("B");
        listaDoble.agregarInicio("Z");

        System.out.println(listaDoble.imprimir());

        System.out.println("removerFinal: " + listaDoble.removerFinal());

        System.out.println(listaDoble.imprimir());

        System.out.println(listaDoble.removerFinal());
        System.out.println(listaDoble.removerFinal());




        System.out.println("\n=== PILA ===");

        Pila<Integer> pila = new Pila<>();

        pila.push(1);
        pila.push(2);
        pila.push(3);

        System.out.println("peek: " + pila.peek());

        System.out.println("pop: " + pila.pop());
        System.out.println("pop: " + pila.pop());

        System.out.println("isEmpty: " + pila.isEmpty());

        System.out.println("pop: " + pila.pop());

        System.out.println("isEmpty: " + pila.isEmpty());

 
    }
}