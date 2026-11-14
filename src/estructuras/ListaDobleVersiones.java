package estructuras;

import modelo.VersionDocumento;

public class ListaDobleVersiones {

    private NodoVersion cabeza;
    private NodoVersion cola;
    private NodoVersion actual;
    private int cantidad;

    public ListaDobleVersiones() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
        this.cantidad = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getCantidad() {
        return cantidad;
    }

    public NodoVersion getCabeza() {
        return cabeza;
    }

    public NodoVersion getCola() {
        return cola;
    }

    public VersionDocumento agregarVersion(String contenidoTexto, String comentarioCambio, String autorVersion) {
        int nuevoNumero = cantidad + 1;
        VersionDocumento nuevaVersion = new VersionDocumento(
                nuevoNumero,
                contenidoTexto,
                comentarioCambio,
                autorVersion
        );
        NodoVersion nuevoNodo = new NodoVersion(nuevaVersion);

        if (estaVacia()) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            cola.setSiguiente(nuevoNodo);
            nuevoNodo.setAnterior(cola);
            cola = nuevoNodo;
        }

        actual = nuevoNodo;
        cantidad++;
        return nuevaVersion;
    }

    public VersionDocumento obtenerVersionActual() {
        if (actual == null) {
            return null;
        }
        return actual.getDato();
    }

    public VersionDocumento obtenerUltimaVersion() {
        if (cola == null) {
            return null;
        }
        return cola.getDato();
    }

    public boolean tieneAnterior() {
        return actual != null && actual.getAnterior() != null;
    }

    public boolean tieneSiguiente() {
        return actual != null && actual.getSiguiente() != null;
    }

    public boolean irVersionAnterior() {
        if (tieneAnterior()) {
            actual = actual.getAnterior();
            return true;
        }
        return false;
    }

    public boolean irVersionSiguiente() {
        if (tieneSiguiente()) {
            actual = actual.getSiguiente();
            return true;
        }
        return false;
    }

    public void irAUltimaVersion() {
        actual = cola;
    }

    public void irAPrimeraVersion() {
        actual = cabeza;
    }
}