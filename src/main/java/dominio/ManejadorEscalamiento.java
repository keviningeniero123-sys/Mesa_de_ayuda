/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

public abstract class ManejadorEscalamiento {

    private ManejadorEscalamiento siguiente;

    public ManejadorEscalamiento enlazarCon(ManejadorEscalamiento siguiente) {
        this.siguiente = siguiente;
        return siguiente;
    }

    public final void manejar(Ticket ticket) {
        if (!puedeResolver(ticket) && siguiente != null) {
            siguiente.manejar(ticket);
        }
    }

    protected abstract boolean puedeResolver(Ticket ticket);
}

