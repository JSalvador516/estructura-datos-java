public class DobleLista<T> {

    private NodoDoble<T> cabeza;
    private NodoDoble<T> cola;
    private int size;

    public DobleLista() {
        cabeza = null;
        cola = null;
        size = 0;
    }

    public void agregarInicio(T valor) {

        NodoDoble<T> nuevo = new NodoDoble<>(valor);

        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }

        size++;
    }

    public void agregarFinal(T valor) {

        NodoDoble<T> nuevo = new NodoDoble<>(valor);

        if (cola == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }

        size++;
    }

    public T removerFinal() {

        if (cola == null) {
            throw new RuntimeException("Lista vacía");
        }

        T valor = cola.dato;

        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cola = cola.anterior;
            cola.siguiente = null;
        }

        size--;

        return valor;
    }

    public int size() {
        return size;
    }

    public String imprimir() {

        String resultado = "[";
        NodoDoble<T> actual = cabeza;

        while (actual != null) {

            resultado += actual.dato;

            if (actual.siguiente != null) {
                resultado += " <-> ";
            }

            actual = actual.siguiente;
        }

        resultado += "]";

        return resultado;
    }
}