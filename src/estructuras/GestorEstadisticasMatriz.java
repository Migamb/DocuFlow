package estructuras;

import modelo.Documento;

public class GestorEstadisticasMatriz {

    private final String[] areas = {
        "RRHH",
        "Contabilidad",
        "TI",
        "Logística",
        "Gerencia"
    };

    private final String[] estados = {
        Documento.ESTADO_BORRADOR,
        Documento.ESTADO_EN_REVISION,
        Documento.ESTADO_APROBADO,
        Documento.ESTADO_RECHAZADO
    };

    private final int[][] matrizConteo;

    public GestorEstadisticasMatriz() {
        this.matrizConteo = new int[areas.length][estados.length];
    }

    public String[] getAreas() {
        return areas;
    }

    public String[] getEstados() {
        return estados;
    }

    public int[][] getMatrizConteo() {
        return matrizConteo;
    }

    public void limpiarMatriz() {
        for (int i = 0; i < areas.length; i++) {
            for (int j = 0; j < estados.length; j++) {
                matrizConteo[i][j] = 0;
            }
        }
    }

    public int buscarIndiceArea(String nombreArea) {
        if (nombreArea == null) {
            return -1;
        }
        for (int i = 0; i < areas.length; i++) {
            if (areas[i].equalsIgnoreCase(nombreArea.trim())) {
                return i;
            }
        }
        return -1;
    }

    public int buscarIndiceEstado(String nombreEstado) {
        if (nombreEstado == null) {
            return -1;
        }
        for (int j = 0; j < estados.length; j++) {
            if (estados[j].equalsIgnoreCase(nombreEstado.trim())) {
                return j;
            }
        }
        return -1;
    }

    public void recalcularMatriz(ListaSimpleDocumentos catalogo) {
        limpiarMatriz();
        if (catalogo == null || catalogo.estaVacia()) {
            return;
        }

        NodoDocumento aux = catalogo.getCabeza();
        while (aux != null) {
            Documento doc = aux.getDato();
            int filaArea = buscarIndiceArea(doc.getArea());
            int colEstado = buscarIndiceEstado(doc.getEstado());

            if (filaArea != -1 && colEstado != -1) {
                matrizConteo[filaArea][colEstado]++;
            }
            aux = aux.getSiguiente();
        }
    }

    public int obtenerTotalPorArea(int indiceFila) {
        if (indiceFila < 0 || indiceFila >= areas.length) {
            return 0;
        }
        int suma = 0;
        for (int j = 0; j < estados.length; j++) {
            suma += matrizConteo[indiceFila][j];
        }
        return suma;
    }

    public int obtenerTotalPorEstado(String estado) {
        int col = buscarIndiceEstado(estado);
        if (col == -1) {
            return 0;
        }
        int suma = 0;
        for (int i = 0; i < areas.length; i++) {
            suma += matrizConteo[i][col];
        }
        return suma;
    }

    public void mostrarMatrizConsola() {
        System.out.printf("%-15s | %-10s | %-12s | %-10s | %-10s | %-6s%n",
                "ÁREA", "BORRADOR", "EN REVISIÓN", "APROBADO", "RECHAZADO", "TOTAL");
        System.out.println("-------------------------------------------------------------------------------");
        for (int i = 0; i < areas.length; i++) {
            System.out.printf("%-15s | %-10d | %-12d | %-10d | %-10d | %-6d%n",
                    areas[i],
                    matrizConteo[i][0],
                    matrizConteo[i][1],
                    matrizConteo[i][2],
                    matrizConteo[i][3],
                    obtenerTotalPorArea(i));
        }
    }
}