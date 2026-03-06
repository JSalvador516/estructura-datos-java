public class Pila<T> {

    private Nodo<T> cima;
    private int size;

    public Pila() {
        cima = null;
        size = 0;
    }

    public void push(T valor) {

        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = cima;
        cima = nuevo;

        size++;
    }

    public T pop() {

        if (isEmpty()) {
            throw new RuntimeException("Pila vacía");
        }

        T valor = cima.dato;
        cima = cima.siguiente;
        size--;

        return valor;
    }

    public T peek() {

        if (isEmpty()) {
            throw new RuntimeException("Pila vacía");
        }

        return cima.dato;
    }

    public boolean isEmpty() {
        return cima == null;
    }

    public int size() {
        return size;
    }

    public String imprimir() {

        String resultado = "[";
        Nodo<T> actual = cima;

        while (actual != null) {

            resultado += actual.dato;

            if (actual.siguiente != null) {
                resultado += " -> ";
            }

            actual = actual.siguiente;
        }

        resultado += "]";

        return resultado;
    }
}