
package infraestructura;

import dominio.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RepositorioUsuarioMemoria implements RepositorioUsuario {

    private final Map<String, UsuarioSolicitante> datos = new HashMap<>();

    @Override
    public void guardar(UsuarioSolicitante usuario) {
        datos.put(usuario.getId(), usuario);
    }

    @Override
    public Optional<UsuarioSolicitante> buscarPorId(String id) {
        return Optional.ofNullable(datos.get(id));
    }
}
