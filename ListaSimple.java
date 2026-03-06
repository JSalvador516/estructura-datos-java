public class ListaSimple<T> {

    private Nodo<T> cabeza;
    private int size;

    public ListaSimple() {
        cabeza = null;
        size = 0;
    }

    public void agregarInicio(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        size++;
    }

    public void agregarFinal(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }

        size++;
    }

    public T removerInicio() {
        if (cabeza == null) {
            throw new RuntimeException("Lista vacía");
        }

        T valor = cabeza.dato;
        cabeza = cabeza.siguiente;
        size--;

        return valor;
    }

    public boolean buscarValor(T valor) {

        Nodo<T> actual = cabeza;

        while (actual != null) {

            if (actual.dato.equals(valor)) {
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    public int size() {
        return size;
    }

    public String imprimir() {

        String resultado = "[";
        Nodo<T> actual = cabeza;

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