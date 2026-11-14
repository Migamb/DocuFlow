package estructuras;

import modelo.Documento;

public class ListaSimpleDocumentos {

    private NodoDocumento cabeza;
    private int cantidad;

    public ListaSimpleDocumentos() {
        this.cabeza = null;
        this.cantidad = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getCantidad() {
        return cantidad;
    }

    public NodoDocumento getCabeza() {
        return cabeza;
    }

    public boolean insertarAlFinal(Documento nuevoDoc) {
        if (nuevoDoc == null || buscarPorId(nuevoDoc.getIdDocumento()) != null) {
            return false;
        }

        NodoDocumento nuevoNodo = new NodoDocumento(nuevoDoc);

        if (estaVacia()) {
            cabeza = nuevoNodo;
        } else {
            NodoDocumento aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevoNodo);
        }

        cantidad++;
        return true;
    }

    public Documento buscarPorId(int idDocumento) {
        NodoDocumento aux = cabeza;
        while (aux != null) {
            if (aux.getDato().getIdDocumento() == idDocumento) {
                return aux.getDato();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public boolean eliminarPorId(int idDocumento) {
        if (estaVacia()) {
            return false;
        }

        if (cabeza.getDato().getIdDocumento() == idDocumento) {
            cabeza = cabeza.getSiguiente();
            cantidad--;
            return true;
        }

        NodoDocumento anterior = cabeza;
        NodoDocumento actual = cabeza.getSiguiente();

        while (actual != null) {
            if (actual.getDato().getIdDocumento() == idDocumento) {
                anterior.setSiguiente(actual.getSiguiente());
                cantidad--;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }

        return false;
    }

    public void ordenarPorTitulo() {
        if (cantidad <= 1) {
            return;
        }

        boolean huboIntercambio;
        do {
            huboIntercambio = false;
            NodoDocumento actual = cabeza;

            while (actual != null && actual.getSiguiente() != null) {
                String tituloA = actual.getDato().getTitulo();
                String tituloB = actual.getSiguiente().getDato().getTitulo();

                if (tituloA.compareToIgnoreCase(tituloB) > 0) {
                    Documento temp = actual.getDato();
                    actual.setDato(actual.getSiguiente().getDato());
                    actual.getSiguiente().setDato(temp);
                    huboIntercambio = true;
                }
                actual = actual.getSiguiente();
            }
        } while (huboIntercambio);
    }

    public void mostrarCatalogoConsola() {
        NodoDocumento aux = cabeza;
        while (aux != null) {
            System.out.println("  -> " + aux.getDato().toString());
            aux = aux.getSiguiente();
        }
    }
}