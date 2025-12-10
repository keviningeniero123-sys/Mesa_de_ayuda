/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dominio;

import java.util.List;
import java.util.Optional;

public interface RepositorioTicket {

    void guardar(Ticket ticket);

    Optional<Ticket> buscarPorId(String id);

    List<Ticket> listarTodos();

    List<Ticket> listarPorEstado(EstadoTicket estado);

    List<Ticket> listarPorAgente(String idAgente);
}

