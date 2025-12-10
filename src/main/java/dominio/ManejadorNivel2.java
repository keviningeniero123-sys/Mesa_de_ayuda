/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

public class ManejadorNivel2 extends ManejadorEscalamiento {

    @Override
    protected boolean puedeResolver(Ticket ticket) {
        // Nivel 2 intenta resolver prioridad ALTA
        if (ticket.getPrioridad() == PrioridadTicket.ALTA) {
            return true;
        }
        return false;
    }
}
