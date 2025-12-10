/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

public class ManejadorNivel1 extends ManejadorEscalamiento {

    @Override
    protected boolean puedeResolver(Ticket ticket) {
        // Nivel 1 intenta resolver prioridad BAJA o MEDIA
        if (ticket.getPrioridad() == PrioridadTicket.BAJA ||
                ticket.getPrioridad() == PrioridadTicket.MEDIA) {
            return true;
        }
        return false;
    }
}

