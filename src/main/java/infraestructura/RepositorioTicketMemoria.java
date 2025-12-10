/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructura;

import dominio.*;

import java.util.*;
import java.util.stream.Collectors;

public class RepositorioTicketMemoria implements RepositorioTicket {

    private final Map<String, Ticket> datos = new HashMap<>();

    @Override
    public void guardar(Ticket ticket) {
        datos.put(ticket.getId(), ticket);
    }

    @Override
    public Optional<Ticket> buscarPorId(String id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public List<Ticket> listarTodos() {
        return new ArrayList<>(datos.values());
    }

    @Override
    public List<Ticket> listarPorEstado(EstadoTicket estado) {
        return datos.values().stream()
                .filter(t -> t.getEstado() == estado)
                .collect(Collectors.toList());
    }

    @Override
    public List<Ticket> listarPorAgente(String idAgente) {
        return datos.values().stream()
                .filter(t -> t.getAgenteAsignado() != null &&
                        idAgente.equals(t.getAgenteAsignado().getId()))
                .collect(Collectors.toList());
    }
}

