package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VersionDocumento {

    private int numeroVersion;
    private String contenidoTexto;
    private String comentarioCambio;
    private String autorVersion;
    private LocalDateTime fechaHora;

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public VersionDocumento(int numeroVersion, String contenidoTexto, String comentarioCambio, String autorVersion) {
        this.numeroVersion = numeroVersion;
        this.contenidoTexto = contenidoTexto;
        this.comentarioCambio = comentarioCambio;
        this.autorVersion = autorVersion;
        this.fechaHora = LocalDateTime.now();
    }

    public int getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(int numeroVersion) {
        this.numeroVersion = numeroVersion;
    }

    public String getContenidoTexto() {
        return contenidoTexto;
    }

    public void setContenidoTexto(String contenidoTexto) {
        this.contenidoTexto = contenidoTexto;
    }

    public String getComentarioCambio() {
        return comentarioCambio;
    }

    public void setComentarioCambio(String comentarioCambio) {
        this.comentarioCambio = comentarioCambio;
    }

    public String getAutorVersion() {
        return autorVersion;
    }

    public void setAutorVersion(String autorVersion) {
        this.autorVersion = autorVersion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getFechaHoraFormateada() {
        return fechaHora.format(FORMATO_FECHA);
    }

    @Override
    public String toString() {
        return "Versión v" + numeroVersion + " [" + getFechaHoraFormateada() + "] - Autor: "
                + autorVersion + " | Cambio: " + comentarioCambio;
    }
}