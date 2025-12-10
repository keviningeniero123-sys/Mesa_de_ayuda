/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dominio;

import java.util.List;
import java.util.Optional;

public interface EstrategiaAsignacion {

    Optional<AgenteSoporte> elegirAgente(List<AgenteSoporte> agentes,
                                         Ticket ticket);
}
