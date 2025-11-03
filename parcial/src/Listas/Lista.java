package Listas;

public class Lista {
    private Nodo inicio;

    public Lista() {
        this.inicio = null;
    }

    public void alta(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            Nodo actual = inicio;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public void baja(int dato){
        if (inicio == null) {
            return;
        }

        if (inicio.dato == dato) {
            inicio = inicio.siguiente;
            return;
        }

        Nodo actual = inicio;
        while (actual.siguiente != null && actual.siguiente.dato != dato)
                actual = actual.siguiente;

        if (actual.siguiente != null)
            actual.siguiente = actual.siguiente.siguiente;

    }

    private Nodo copiarCadena(Nodo cabeza){
        if (cabeza == null) {
            return null;
        }

        Nodo nuevaCabeza = new Nodo(cabeza.dato);
        Nodo actualNuevo = nuevaCabeza;
        Nodo actualOriginal = cabeza.siguiente;

        while (actualOriginal != null) {
            actualNuevo.siguiente = new Nodo(actualOriginal.dato);
            actualNuevo = actualNuevo.siguiente;
            actualOriginal = actualOriginal.siguiente;
        }
        return nuevaCabeza;
    }

    // Unir dos listas
    /*
     * PRE: lista no nula
     * POST: Agrega al final de esta lista una copia de los elementos de la lista parametro
     * No modifica la lista parametro
     * Complejidad: O(n + m)
     */

    public void unir(Lista lista){
        if (lista == null || lista.inicio == null) {
            return;
        }

        if (this.inicio == null) {
            this.inicio = copiarCadena(lista.inicio);
            return;
        }

        Nodo actual = this.inicio;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }

        actual.siguiente = copiarCadena(lista.inicio);
    }

    // Unir que CREA una nueva lista
    /*
     * PRE: lista no nula
     * POST: Retorna una nueva lista con los elementos de la lista parametro y de esta lista
     * No modifica la lista parametro, ni esta misma.
     * Complejidad: O(n + m)
     */

    public Lista unirYDevolver(Lista lista) {
        Lista nueva = new Lista();

        Nodo actual = this.inicio;
        while (actual != null) {
            nueva.alta(actual.dato);
            actual = actual.siguiente;
        }

        // copiamos los elementos de la lista parametro
        if (lista != null && lista.inicio != null) {
            actual = lista.inicio;
            while (actual != null) {
                nueva.alta(actual.dato);
                actual = actual.siguiente;
            }
        }

        return nueva;
    }
}
