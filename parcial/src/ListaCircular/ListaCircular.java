package ListaCircular;

public class ListaCircular<T> {
    private Nodo<T> inicio;
    private int tamanio;
    private int maximo;

    public ListaCircular(int maximo) {
        this.inicio = null;
        this.tamanio = 0;
        this.maximo = maximo;
    }

    public void alta(T dato){
        Nodo<T> nuevo = new Nodo<>(dato);

        if (inicio == null) {
            inicio = nuevo;
            inicio.siguiente = inicio;
            tamanio++;
            return;
        }

        if (tamanio < maximo) {
            Nodo<T> actual = inicio;
            while (actual.siguiente != inicio) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
            nuevo.siguiente = inicio;
            tamanio++;
        } else {
            Nodo<T> actual = inicio;
            while (actual.siguiente != inicio) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
            nuevo.siguiente = inicio;
            inicio = inicio.siguiente;
        }
    }




}
