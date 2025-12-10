/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

public class TicketConstructor {

    private String id;
    private TipoTicket tipo;
    private String titulo;
    private String descripcion;
    private UsuarioSolicitante solicitante;
    private Categoria categoria;
    private PrioridadTicket prioridad;

    public TicketConstructor conId(String id) {
        this.id = id;
        return this;
    }

    public TicketConstructor conTipo(TipoTicket tipo) {
        this.tipo = tipo;
        return this;
    }

    public TicketConstructor conTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public TicketConstructor conDescripcion(String descripcion) {
        this.descripcion = descripcion;
        return this;
    }

    public TicketConstructor conSolicitante(UsuarioSolicitante solicitante) {
        this.solicitante = solicitante;
        return this;
    }

    public TicketConstructor conCategoria(Categoria categoria) {
        this.categoria = categoria;
        return this;
    }

    public TicketConstructor conPrioridad(PrioridadTicket prioridad) {
        this.prioridad = prioridad;
        return this;
    }

    public Ticket construir() {
        if (id == null || tipo == null || titulo == null ||
                solicitante == null || categoria == null || prioridad == null) {
            throw new IllegalStateException("Faltan datos obligatorios para crear el ticket.");
        }
        return new Ticket(id, tipo, titulo, descripcion, solicitante, categoria, prioridad);
    }
}
