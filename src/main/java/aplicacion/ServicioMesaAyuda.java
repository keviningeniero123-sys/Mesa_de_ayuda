package aplicacion;

import dominio.*;

import java.util.List;

public class ServicioMesaAyuda {

    private final RepositorioTicket repoTicket;
    private final RepositorioUsuario repoUsuario;
    private final RepositorioAgente repoAgente;
    private final EstrategiaAsignacion estrategiaAsignacion;
    private final Notificador notificador;
    private final CreadorTicket creadorTicket;
    private final ManejadorEscalamiento cadenaEscalamiento;

    public ServicioMesaAyuda(RepositorioTicket repoTicket,
                             RepositorioUsuario repoUsuario,
                             RepositorioAgente repoAgente,
                             EstrategiaAsignacion estrategiaAsignacion,
                             Notificador notificador,
                             ManejadorEscalamiento cadenaEscalamiento) {

        this.repoTicket = repoTicket;
        this.repoUsuario = repoUsuario;
        this.repoAgente = repoAgente;
        this.estrategiaAsignacion = estrategiaAsignacion;
        this.notificador = notificador;
        this.creadorTicket = new CreadorTicket();
        this.cadenaEscalamiento = cadenaEscalamiento;
    }

    public Ticket registrarTicket(String idUsuario,
                                  TipoTicket tipo,
                                  String titulo,
                                  String descripcion,
                                  String nombreCategoria,
                                  PrioridadTicket prioridad) {

        UsuarioSolicitante usuario = repoUsuario.buscarPorId(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Categoria categoria = new Categoria(nombreCategoria);

        Ticket ticket = creadorTicket.crearTicket(
                tipo, titulo, descripcion, usuario, categoria, prioridad
        );
        repoTicket.guardar(ticket);

        notificador.enviar(usuario.getId(),
                "Se ha registrado el ticket con ID: " + ticket.getId());

        return ticket;
    }

    public void asignarTicket(String idTicket) {
        Ticket ticket = repoTicket.buscarPorId(idTicket)
                .orElseThrow(() -> new IllegalArgumentException("Ticket no encontrado"));

        List<AgenteSoporte> agentes = repoAgente.listarTodos();

        AgenteSoporte agente = estrategiaAsignacion.elegirAgente(agentes, ticket)
                .orElseThrow(() -> new IllegalStateException("No hay agentes disponibles"));

        ticket.asignarAgente(agente);
        repoTicket.guardar(ticket);

        notificador.enviar(agente.getId(),
                "Se te ha asignado el ticket " + ticket.getId());
    }

    public void marcarEnProgreso(String idTicket) {
        Ticket ticket = repoTicket.buscarPorId(idTicket)
                .orElseThrow(() -> new IllegalArgumentException("Ticket no encontrado"));
        ticket.marcarEnProgreso();
        repoTicket.guardar(ticket);
    }

    public void marcarResuelto(String idTicket) {
        Ticket ticket = repoTicket.buscarPorId(idTicket)
                .orElseThrow(() -> new IllegalArgumentException("Ticket no encontrado"));
        ticket.marcarResuelto();
        repoTicket.guardar(ticket);
    }

    public void cerrarTicket(String idTicket) {
        Ticket ticket = repoTicket.buscarPorId(idTicket)
                .orElseThrow(() -> new IllegalArgumentException("Ticket no encontrado"));
        ticket.marcarCerrado();
        repoTicket.guardar(ticket);
    }

    public void escalarTicket(String idTicket) {
        Ticket ticket = repoTicket.buscarPorId(idTicket)
                .orElseThrow(() -> new IllegalArgumentException("Ticket no encontrado"));
        cadenaEscalamiento.manejar(ticket);
        repoTicket.guardar(ticket);
    }

    public List<Ticket> listarTodos() {
        return repoTicket.listarTodos();
    }

    public List<Ticket> listarPorEstado(EstadoTicket estado) {
        return repoTicket.listarPorEstado(estado);
    }

    public List<Ticket> listarPorAgente(String idAgente) {
        return repoTicket.listarPorAgente(idAgente);
    }
}

