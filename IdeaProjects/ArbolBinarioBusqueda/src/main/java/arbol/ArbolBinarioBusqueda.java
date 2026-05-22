package arbol;

public class ArbolBinarioBusqueda {

    private Nodo raiz;

    private static class Nodo {
        int valor;
        Nodo izquierda;
        Nodo derecha;

        Nodo(int valor) {
            this.valor = valor;
        }
    }

    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo nodo, int valor) {

        if (nodo == null) {
            return new Nodo(valor);
        }

        if (valor < nodo.valor) {
            nodo.izquierda = insertarRecursivo(nodo.izquierda, valor);
        }

        else if (valor > nodo.valor) {
            nodo.derecha = insertarRecursivo(nodo.derecha, valor);
        }

        return nodo;
    }

    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(Nodo nodo, int valor) {

        if (nodo == null) {
            return false;
        }

        if (valor == nodo.valor) {
            return true;
        }

        if (valor < nodo.valor) {
            return buscarRecursivo(nodo.izquierda, valor);
        }

        return buscarRecursivo(nodo.derecha, valor);
    }

    public String recorridoInOrden() {

        StringBuilder resultado = new StringBuilder();

        recorridoInOrdenRecursivo(raiz, resultado);

        return resultado.toString().trim();
    }

    private void recorridoInOrdenRecursivo(Nodo nodo, StringBuilder resultado) {

        if (nodo != null) {

            recorridoInOrdenRecursivo(nodo.izquierda, resultado);

            resultado.append(nodo.valor).append(" ");

            recorridoInOrdenRecursivo(nodo.derecha, resultado);
        }
    }

    public boolean estaVacio() {
        return raiz == null;
    }
}