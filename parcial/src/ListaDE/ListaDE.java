package ListaDE;

public class ListaDE<T> {
    private Nodo<T> inicio;
    private Nodo<T> fin;
    private int tamanio;

    public ListaDE() {
        inicio = fin = null;
        tamanio = 0;
    }

    public void alta(T dato){
        Nodo<T> nuevo = new Nodo<>(dato);

        // Lista vacia
        if (inicio == null) {
            inicio = fin = nuevo;
            tamanio++;
            return;
        }

        Nodo<T> actual = inicio;
        while(actual != null && actual.dato.compareTo(dato) < 0){
            actual = actual.sig;
        }

        // insertar al inicio si el dato es mas chico o igual al primero
        if (actual == inicio) {
            nuevo.sig = inicio;
            inicio.ant = nuevo;
            inicio = nuevo;

            // Insertar al final
        } else if (actual == null) {
            nuevo.ant = fin;
            fin.sig = inicio;
            fin = nuevo;
            // Insertar en el medio
        } else {
            Nodo<T> previo = actual.ant;
            nuevo.ant = previo;
            nuevo.sig = actual;
            previo.sig = nuevo;
            actual.ant = nuevo;
        }
        tamanio++;
    }

    public void baja(T dato) {
        if (inicio == null) {
            return;
        }

        Nodo<T> actual = inicio;

        while (actual != null && actual.dato.compareTo(dato) < 0) {
            actual = actual.sig;
        }

        // Si no existe.
        if (actual == null || actual.dato.compareTo(dato) != 0) {
            return;
        }

        if (actual == inicio && actual == fin) {
            inicio = fin = null;
        } else if (actual == inicio) {
            inicio = inicio.sig;
            inicio.ant = null;
        } else if (actual == fin) {
            fin = fin.ant;
            fin.sig = null;
        } else {
            actual.ant.sig = actual.sig;
            actual.sig.ant = actual.ant;
        }
        tamanio--;
    }



}

