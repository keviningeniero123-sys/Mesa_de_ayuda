/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dominio;

import java.util.List;
import java.util.Optional;

public interface RepositorioAgente {

    void guardar(AgenteSoporte agente);

    Optional<AgenteSoporte> buscarPorId(String id);

    List<AgenteSoporte> listarTodos();
}

