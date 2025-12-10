/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dominio;

import java.util.Optional;

public interface RepositorioUsuario {

    void guardar(UsuarioSolicitante usuario);

    Optional<UsuarioSolicitante> buscarPorId(String id);
}
