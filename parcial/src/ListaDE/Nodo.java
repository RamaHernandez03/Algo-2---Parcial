package ListaDE;

public class Nodo<T> {
    T dato;
    Nodo<T> and, sig;

    public Nodo(T dato) {
        this.dato = dato;
    }
}
