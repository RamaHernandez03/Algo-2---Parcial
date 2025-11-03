Package ArbolBinario;

public class Nodo {
    int dato;
    private Nodo izquierdo;
    private Nodo derecho;

    public Nodo(int dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }

    public int getValor() {
        return dato;
    }
    public Nodo getIzquierdo() {
        return izquierdo;
    }
    public Nodo getDerecho() {
        return derecho;
    }

    public void setValor(int valor) {
        this.dato = valor
    }
    public void setIzquierdo(Nodo izquierdo) {
        this.izquierdo = izquierdo;
    }
    public void setDerecho(Nodo derecho) {
        this.derecho = derecho;
    }
}
