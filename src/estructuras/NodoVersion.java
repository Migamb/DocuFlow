package estructuras;

import modelo.VersionDocumento;

public class NodoVersion {

    private VersionDocumento dato;
    private NodoVersion anterior;
    private NodoVersion siguiente;

    public NodoVersion(VersionDocumento dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }

    public VersionDocumento getDato() {
        return dato;
    }

    public void setDato(VersionDocumento dato) {
        this.dato = dato;
    }

    public NodoVersion getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoVersion anterior) {
        this.anterior = anterior;
    }

    public NodoVersion getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoVersion siguiente) {
        this.siguiente = siguiente;
    }
}