package estructuras;

import modelo.Documento;

public class ColaAprobaciones {

    private NodoColaDocumento frente;
    private NodoColaDocumento fin;
    private int cantidad;

    public ColaAprobaciones() {
        this.frente = null;
        this.fin = null;
        this.cantidad = 0;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getCantidad() {
        return cantidad;
    }

    public NodoColaDocumento getFrenteNodo() {
        return frente;
    }

    public boolean contieneDocumento(int idDocumento) {
        NodoColaDocumento aux = frente;
        while (aux != null) {
            if (aux.getDato().getIdDocumento() == idDocumento) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public boolean encolar(Documento doc) {
        if (doc == null || contieneDocumento(doc.getIdDocumento())) {
            return false;
        }

        NodoColaDocumento nuevoNodo = new NodoColaDocumento(doc);

        if (estaVacia()) {
            frente = nuevoNodo;
            fin = nuevoNodo;
        } else {
            fin.setSiguiente(nuevoNodo);
            fin = nuevoNodo;
        }

        cantidad++;
        return true;
    }

    public Documento desencolar() {
        if (estaVacia()) {
            return null;
        }

        Documento docAtendido = frente.getDato();
        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }

        cantidad--;
        return docAtendido;
    }

    public Documento verFrente() {
        if (estaVacia()) {
            return null;
        }
        return frente.getDato();
    }

    public void mostrarColaConsola() {
        if (estaVacia()) {
            System.out.println("  [Cola de aprobaciones vacía]");
            return;
        }
        NodoColaDocumento aux = frente;
        int turno = 1;
        while (aux != null) {
            System.out.println("  Turno " + turno + ": " + aux.getDato().toString());
            aux = aux.getSiguiente();
            turno++;
        }
    }
}