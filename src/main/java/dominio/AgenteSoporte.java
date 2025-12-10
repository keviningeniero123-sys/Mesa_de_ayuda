
package dominio;

public class AgenteSoporte {

    private final String id;
    private final String nombre;
    private final int nivelSoporte; 

    public AgenteSoporte(String id, String nombre, int nivelSoporte) {
        this.id = id;
        this.nombre = nombre;
        this.nivelSoporte = nivelSoporte;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivelSoporte() {
        return nivelSoporte;
    }
}
