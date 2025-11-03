Packagpublic class ABB {
    private Nodo raiz;

    public ABB() {
        this.raiz = null;
    }

    /* ---------- INSERTAR ---------- */
    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo insertarRec(Nodo actual, int valor) {
        if (actual == null) return new Nodo(valor);

        if (valor < actual.getValor()) {
            actual.setIzquierdo(insertarRec(actual.getIzquierdo(), valor));
        } else if (valor > actual.getValor()) {
            actual.setDerecho(insertarRec(actual.getDerecho(), valor));
        }
        // si es igual, no hace nada (sin duplicados)
        return actual;
    }

    public Nodo getRaiz() {
        return raiz;
    }

    /* ---------- ELIMINAR ---------- */
    public void eliminar(int valor) {
        raiz = eliminarRec(raiz, valor);
    }

    private Nodo eliminarRec(Nodo actual, int valor) {
        if (actual == null) return null;

        if (valor < actual.getValor()) {
            actual.setIzquierdo(eliminarRec(actual.getIzquierdo(), valor));
        } else if (valor > actual.getValor()) {
            actual.setDerecho(eliminarRec(actual.getDerecho(), valor));
        } else {
            // Encontrado

            // Caso 0 hijos (hoja)
            if (actual.getIzquierdo() == null && actual.getDerecho() == null) {
                return null;
            }
            // Caso 1 hijo (solo derecho)
            if (actual.getIzquierdo() == null) {
                return actual.getDerecho();
            }
            // Caso 1 hijo (solo izquierdo)
            if (actual.getDerecho() == null) {
                return actual.getIzquierdo();
            }
            // Caso 2 hijos → usar sucesor (mínimo del subárbol derecho)
            int sucesor = minValor(actual.getDerecho());
            actual.setValor(sucesor);
            actual.setDerecho(eliminarRec(actual.getDerecho(), sucesor));
        }
        return actual;
    }

    private int minValor(Nodo n) {
        Nodo cur = n;
        while (cur.getIzquierdo() != null) {
            cur = cur.getIzquierdo();
        }
        return cur.getValor();
    }

    /* ---------- RECORRIDO PARA PROBAR ---------- */
    public void inOrden() {
        inOrdenRec(raiz);
        System.out.println();
    }

    private void inOrdenRec(Nodo n) {
        if (n == null) return;
        inOrdenRec(n.getIzquierdo());
        System.out.print(n.getValor() + " ");
        inOrdenRec(n.getDerecho());
    }

    /* Contar nodos del arbol*/

    public int contarNodos() {
        return contarNodosRec(raiz);
    }

    private int contarNodosRec(Nodo n) {
        if (n == null) return 0;
        return 1 + contarNodosRec(n.getIzquierdo() + contarNodosRec(n.getDerecho));
    }

    /* Recorrido en ancho */





}
