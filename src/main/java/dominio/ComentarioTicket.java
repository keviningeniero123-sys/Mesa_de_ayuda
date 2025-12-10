package dominio;

import java.time.LocalDateTime;

public class ComentarioTicket {

    private final String autor;
    private final String contenido;
    private final LocalDateTime fecha;

    public ComentarioTicket(String autor, String contenido) {
        this.autor = autor;
        this.contenido = contenido;
        this.fecha = LocalDateTime.now();
    }

    public String getAutor() {
        return autor;
    }

    public String getContenido() {
        return contenido;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }
}

