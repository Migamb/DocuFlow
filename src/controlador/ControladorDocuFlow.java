package controlador;

import estructuras.ColaAprobaciones;
import estructuras.GestorEstadisticasMatriz;
import estructuras.ListaSimpleDocumentos;
import modelo.Documento;
import modelo.RegistroAprobacion;
import modelo.VersionDocumento;

public class ControladorDocuFlow {

    private final ListaSimpleDocumentos catalogoDocumentos;
    private final ColaAprobaciones colaAprobaciones;
    private final GestorEstadisticasMatriz gestorEstadisticas;
    private int secuenciaId;

    public ControladorDocuFlow() {
        this.catalogoDocumentos = new ListaSimpleDocumentos();
        this.colaAprobaciones = new ColaAprobaciones();
        this.gestorEstadisticas = new GestorEstadisticasMatriz();
        this.secuenciaId = 101;
    }

    public ListaSimpleDocumentos getCatalogoDocumentos() {
        return catalogoDocumentos;
    }

    public ColaAprobaciones getColaAprobaciones() {
        return colaAprobaciones;
    }

    public GestorEstadisticasMatriz getGestorEstadisticas() {
        return gestorEstadisticas;
    }

    public String[] obtenerAreasDisponibles() {
        return gestorEstadisticas.getAreas();
    }

    public int obtenerSiguienteIdDisponible() {
        return secuenciaId;
    }

    public void actualizarEstadisticas() {
        gestorEstadisticas.recalcularMatriz(catalogoDocumentos);
    }

    public Documento registrarDocumento(String titulo, String area, String autor, String contenidoInicial) {
        if (titulo == null || titulo.trim().isEmpty()
                || area == null || area.trim().isEmpty()
                || autor == null || autor.trim().isEmpty()
                || contenidoInicial == null || contenidoInicial.trim().isEmpty()) {
            return null;
        }

        int nuevoId = secuenciaId++;
        Documento nuevoDoc = new Documento(
                nuevoId,
                titulo.trim(),
                area.trim(),
                autor.trim(),
                contenidoInicial.trim()
        );

        boolean insertado = catalogoDocumentos.insertarAlFinal(nuevoDoc);
        if (insertado) {
            actualizarEstadisticas();
            return nuevoDoc;
        }
        return null;
    }

    public Documento buscarDocumentoPorId(int idDocumento) {
        return catalogoDocumentos.buscarPorId(idDocumento);
    }

    public boolean editarDatosDocumento(int idDocumento, String nuevoTitulo, String nuevaArea, String nuevoAutor) {
        Documento doc = catalogoDocumentos.buscarPorId(idDocumento);
        if (doc == null) {
            return false;
        }
        if (nuevoTitulo == null || nuevoTitulo.trim().isEmpty()
                || nuevaArea == null || nuevaArea.trim().isEmpty()
                || nuevoAutor == null || nuevoAutor.trim().isEmpty()) {
            return false;
        }

        doc.setTitulo(nuevoTitulo.trim());
        doc.setArea(nuevaArea.trim());
        doc.setAutor(nuevoAutor.trim());
        actualizarEstadisticas();
        return true;
    }

    public boolean eliminarDocumento(int idDocumento) {
        if (colaAprobaciones.contieneDocumento(idDocumento)) {
            return false;
        }
        boolean eliminado = catalogoDocumentos.eliminarPorId(idDocumento);
        if (eliminado) {
            actualizarEstadisticas();
        }
        return eliminado;
    }

    public VersionDocumento agregarNuevaVersion(int idDocumento, String nuevoContenido, String comentarioCambio, String autorVersion) {
        Documento doc = catalogoDocumentos.buscarPorId(idDocumento);
        if (doc == null) {
            return null;
        }
        if (nuevoContenido == null || nuevoContenido.trim().isEmpty()
                || comentarioCambio == null || comentarioCambio.trim().isEmpty()
                || autorVersion == null || autorVersion.trim().isEmpty()) {
            return null;
        }

        VersionDocumento versionCreada = doc.agregarNuevaVersion(
                nuevoContenido.trim(),
                comentarioCambio.trim(),
                autorVersion.trim()
        );

        if (Documento.ESTADO_RECHAZADO.equals(doc.getEstado())) {
            doc.setEstado(Documento.ESTADO_BORRADOR);
            actualizarEstadisticas();
        }

        return versionCreada;
    }

    public boolean enviarARevision(int idDocumento) {
        Documento doc = catalogoDocumentos.buscarPorId(idDocumento);
        if (doc == null) {
            return false;
        }

        boolean estadoPermitido = Documento.ESTADO_BORRADOR.equals(doc.getEstado())
                || Documento.ESTADO_RECHAZADO.equals(doc.getEstado());

        if (!estadoPermitido || colaAprobaciones.contieneDocumento(idDocumento)) {
            return false;
        }

        doc.setEstado(Documento.ESTADO_EN_REVISION);
        boolean encolado = colaAprobaciones.encolar(doc);
        if (encolado) {
            actualizarEstadisticas();
            return true;
        }
        return false;
    }

    public RegistroAprobacion procesarRevisionFrente(boolean aprobar, String revisor, String observacion) {
        if (colaAprobaciones.estaVacia()) {
            return null;
        }
        if (revisor == null || revisor.trim().isEmpty()) {
            revisor = "Jefe de Área";
        }
        if (observacion == null || observacion.trim().isEmpty()) {
            observacion = aprobar ? "Aprobado sin observaciones." : "Rechazado para corrección.";
        }

        Documento docAtendido = colaAprobaciones.desencolar();
        String estadoAnterior = docAtendido.getEstado();
        String estadoNuevo = aprobar ? Documento.ESTADO_APROBADO : Documento.ESTADO_RECHAZADO;

        docAtendido.setEstado(estadoNuevo);
        actualizarEstadisticas();

        return new RegistroAprobacion(
                docAtendido.getIdDocumento(),
                docAtendido.getTitulo(),
                estadoAnterior,
                estadoNuevo,
                revisor.trim(),
                observacion.trim()
        );
    }

    public int obtenerTotalDocumentos() {
        return catalogoDocumentos.getCantidad();
    }

    public int obtenerTotalEnColaRevision() {
        return colaAprobaciones.getCantidad();
    }

    public int obtenerTotalPorEstado(String estado) {
        return gestorEstadisticas.obtenerTotalPorEstado(estado);
    }

    public void cargarDatosIniciales() {
        if (!catalogoDocumentos.estaVacia()) {
            return;
        }

        Documento d1 = registrarDocumento(
                "Reglamento de Trabajo Remoto",
                "RRHH",
                "Lucía Méndez",
                "1. El personal administrativo podrá realizar teletrabajo dos días por semana."
        );
        agregarNuevaVersion(
                d1.getIdDocumento(),
                "1. El personal administrativo podrá realizar teletrabajo tres días por semana previa coordinación.",
                "Ampliación de días permitidos de teletrabajo",
                "Lucía Méndez"
        );

        Documento d2 = registrarDocumento(
                "Política de Respaldos en Nube",
                "TI",
                "Carlos Pérez",
                "1. Los servidores de bases de datos ejecutarán snapshots diarios a las 02:00 AM."
        );

        Documento d3 = registrarDocumento(
                "Procedimiento de Caja Chica",
                "Contabilidad",
                "Pedro Salas",
                "1. Todo gasto mayor a S/ 100 requiere comprobante electrónico autorizado."
        );

        Documento d4 = registrarDocumento(
                "Protocolo de Recepción de Almacén",
                "Logística",
                "Jorge Ríos",
                "1. Todo proveedor debe presentar guía de remisión antes de ingresar a planta."
        );

        Documento d5 = registrarDocumento(
                "Plan Anual de Inversiones",
                "Gerencia",
                "Roberto Díaz",
                "1. Presupuesto asignado para renovación tecnológica del segundo semestre."
        );

        enviarARevision(d1.getIdDocumento());
        enviarARevision(d2.getIdDocumento());
        enviarARevision(d3.getIdDocumento());

        procesarRevisionFrente(true, "Ing. Ana Gómez", "Política de RRHH validada y aprobada.");
    }
}