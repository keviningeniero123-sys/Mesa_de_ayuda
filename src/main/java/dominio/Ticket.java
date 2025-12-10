package dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ticket {

    private final String id;
    private final TipoTicket tipo;
    private String titulo;
    private String descripcion;

    private final UsuarioSolicitante solicitante;
    private final Categoria categoria;
    private final PrioridadTicket prioridad;

    private final LocalDateTime fechaCreacion;
    private LocalDateTime fechaCierre;

    private EstadoTicket estado;
    private AgenteSoporte agenteAsignado;

    private final List<ComentarioTicket> comentarios = new ArrayList<>();
    private final List<ObservadorTicket> observadores = new ArrayList<>();

    Ticket(String id,
           TipoTicket tipo,
           String titulo,
           String descripcion,
           UsuarioSolicitante solicitante,
           Categoria categoria,
           PrioridadTicket prioridad) {

        this.id = id;
        this.tipo = tipo;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.solicitante = solicitante;
        this.categoria = categoria;
        this.prioridad = prioridad;
        this.fechaCreacion = LocalDateTime.now();
        this.estado = EstadoTicket.ABIERTO;
    }

    public String getId() {
        return id;
    }

    public TipoTicket getTipo() {
        return tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public UsuarioSolicitante getSolicitante() {
        return solicitante;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public PrioridadTicket getPrioridad() {
        return prioridad;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }

    public EstadoTicket getEstado() {
        return estado;
    }

    public AgenteSoporte getAgenteAsignado() {
        return agenteAsignado;
    }

    public List<ComentarioTicket> getComentarios() {
        return Collections.unmodifiableList(comentarios);
    }

    // === comportamiento ===

    public void agregarComentario(ComentarioTicket comentario) {
        comentarios.add(comentario);
    }

    public void asignarAgente(AgenteSoporte agente) {
        this.agenteAsignado = agente;
        cambiarEstado(EstadoTicket.ASIGNADO);
    }

    public void marcarEnProgreso() {
        cambiarEstado(EstadoTicket.EN_PROGRESO);
    }

    public void marcarEnEspera() {
        cambiarEstado(EstadoTicket.EN_ESPERA);
    }

    public void marcarResuelto() {
        cambiarEstado(EstadoTicket.RESUELTO);
        this.fechaCierre = LocalDateTime.now();
    }

    public void marcarCerrado() {
        cambiarEstado(EstadoTicket.CERRADO);
        this.fechaCierre = LocalDateTime.now();
    }

    private void cambiarEstado(EstadoTicket nuevo) {
        EstadoTicket anterior = this.estado;
        this.estado = nuevo;
        notificarCambioEstado(anterior, nuevo);
    }

    // === observer ===

    public void agregarObservador(ObservadorTicket observador) {
        observadores.add(observador);
    }

    public void quitarObservador(ObservadorTicket observador) {
        observadores.remove(observador);
    }

    private void notificarCambioEstado(EstadoTicket anterior, EstadoTicket nuevo) {
        for (ObservadorTicket obs : observadores) {
            obs.onCambioEstado(this, anterior, nuevo);
        }
    }
}
