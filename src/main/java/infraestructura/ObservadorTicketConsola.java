/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructura;

import dominio.EstadoTicket;
import dominio.ObservadorTicket;
import dominio.Ticket;

public class ObservadorTicketConsola implements ObservadorTicket {

    @Override
    public void onCambioEstado(Ticket ticket,
                               EstadoTicket estadoAnterior,
                               EstadoTicket nuevoEstado) {
        System.out.println("[TICKET] " + ticket.getId()
                + " cambio de " + estadoAnterior + " a " + nuevoEstado);
    }
}
