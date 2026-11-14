package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroAprobacion {

    private int idDocumento;
    private String tituloDocumento;
    private String estadoAnterior;
    private String estadoNuevo;
    private String revisor;
    private String observacion;
    private LocalDateTime fechaRevision;

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public RegistroAprobacion(int idDocumento, String tituloDocumento, String estadoAnterior,
            String estadoNuevo, String revisor, String observacion) {
        this.idDocumento = idDocumento;
        this.tituloDocumento = tituloDocumento;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.revisor = revisor;
        this.observacion = observacion;
        this.fechaRevision = LocalDateTime.now();
    }

    public int getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(int idDocumento) {
        this.idDocumento = idDocumento;
    }

    public String getTituloDocumento() {
        return tituloDocumento;
    }

    public void setTituloDocumento(String tituloDocumento) {
        this.tituloDocumento = tituloDocumento;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(String estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(String estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

    public String getRevisor() {
        return revisor;
    }

    public void setRevisor(String revisor) {
        this.revisor = revisor;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public LocalDateTime getFechaRevision() {
        return fechaRevision;
    }

    public void setFechaRevision(LocalDateTime fechaRevision) {
        this.fechaRevision = fechaRevision;
    }

    public String getFechaRevisionFormateada() {
        return fechaRevision.format(FORMATO_FECHA);
    }

    @Override
    public String toString() {
        return "Revisión Doc #" + idDocumento + " (" + tituloDocumento + ") | "
                + estadoAnterior + " -> " + estadoNuevo + " | Revisor: " + revisor
                + " | Fecha: " + getFechaRevisionFormateada();
    }
}