/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

public class ManejadorCoordinador extends ManejadorEscalamiento {

    @Override
    protected boolean puedeResolver(Ticket ticket) {
        // Último nivel: siempre toma alguna decisión
        return true;
    }
}

