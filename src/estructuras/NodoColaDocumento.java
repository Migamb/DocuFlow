package estructuras;

import modelo.Documento;

public class NodoColaDocumento {

    private Documento dato;
    private NodoColaDocumento siguiente;

    public NodoColaDocumento(Documento dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Documento getDato() {
        return dato;
    }

    public void setDato(Documento dato) {
        this.dato = dato;
    }

    public NodoColaDocumento getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoColaDocumento siguiente) {
        this.siguiente = siguiente;
    }
}