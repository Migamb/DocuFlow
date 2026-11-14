package estructuras;

import modelo.Documento;

public class NodoDocumento {

    private Documento dato;
    private NodoDocumento siguiente;

    public NodoDocumento(Documento dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Documento getDato() {
        return dato;
    }

    public void setDato(Documento dato) {
        this.dato = dato;
    }

    public NodoDocumento getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDocumento siguiente) {
        this.siguiente = siguiente;
    }
}