package modelo;

import estructuras.ListaDobleVersiones;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Documento {

    public static final String ESTADO_BORRADOR = "BORRADOR";
    public static final String ESTADO_EN_REVISION = "EN REVISIÓN";
    public static final String ESTADO_APROBADO = "APROBADO";
    public static final String ESTADO_RECHAZADO = "RECHAZADO";

    private int idDocumento;
    private String titulo;
    private String area;
    private String autor;
    private String estado;
    private LocalDateTime fechaCreacion;
    private ListaDobleVersiones historialVersiones;

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Documento(int idDocumento, String titulo, String area, String autor) {
        this.idDocumento = idDocumento;
        this.titulo = titulo;
        this.area = area;
        this.autor = autor;
        this.estado = ESTADO_BORRADOR;
        this.fechaCreacion = LocalDateTime.now();
        this.historialVersiones = new ListaDobleVersiones();
    }

    public Documento(int idDocumento, String titulo, String area, String autor, String contenidoInicial) {
        this(idDocumento, titulo, area, autor);
        this.historialVersiones.agregarVersion(contenidoInicial, "Versión inicial del documento", autor);
    }

    public VersionDocumento agregarNuevaVersion(String nuevoContenido, String comentarioCambio, String autorVersion) {
        return this.historialVersiones.agregarVersion(nuevoContenido, comentarioCambio, autorVersion);
    }

    public String obtenerContenidoVigente() {
        VersionDocumento ultima = this.historialVersiones.obtenerUltimaVersion();
        return (ultima != null) ? ultima.getContenidoTexto() : "";
    }

    public int obtenerNumeroVersionVigente() {
        VersionDocumento ultima = this.historialVersiones.obtenerUltimaVersion();
        return (ultima != null) ? ultima.getNumeroVersion() : 0;
    }

    public int getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(int idDocumento) {
        this.idDocumento = idDocumento;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public ListaDobleVersiones getHistorialVersiones() {
        return historialVersiones;
    }

    public String getFechaCreacionFormateada() {
        return fechaCreacion.format(FORMATO_FECHA);
    }

    @Override
    public String toString() {
        return "Doc #" + idDocumento + " (v" + obtenerNumeroVersionVigente() + ") | " + titulo
                + " | Área: " + area + " | Estado: " + estado + " | Creado: " + getFechaCreacionFormateada();
    }
}