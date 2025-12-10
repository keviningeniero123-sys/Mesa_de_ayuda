/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.util.List;
import java.util.Optional;

public class AsignacionPorOrdenLlegada implements EstrategiaAsignacion {

    @Override
    public Optional<AgenteSoporte> elegirAgente(List<AgenteSoporte> agentes,
                                                Ticket ticket) {
        if (agentes.isEmpty()) {
            return Optional.empty();
        }
        // Estrategia simple: asignar siempre el primero de la lista
        return Optional.of(agentes.get(0));
    }
}
