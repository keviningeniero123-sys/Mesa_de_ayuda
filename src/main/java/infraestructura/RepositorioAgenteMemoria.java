/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructura;

import dominio.*;

import java.util.*;

public class RepositorioAgenteMemoria implements RepositorioAgente {

    private final Map<String, AgenteSoporte> datos = new HashMap<>();

    @Override
    public void guardar(AgenteSoporte agente) {
        datos.put(agente.getId(), agente);
    }

    @Override
    public Optional<AgenteSoporte> buscarPorId(String id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public List<AgenteSoporte> listarTodos() {
        return new ArrayList<>(datos.values());
    }
}

