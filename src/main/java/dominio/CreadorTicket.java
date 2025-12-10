/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

public class CreadorTicket {

    // contador estático para generar IDs 1, 2, 3, ...
    private static int contador = 0;

    public Ticket crearTicket(TipoTicket tipo,
                              String titulo,
                              String descripcion,
                              UsuarioSolicitante solicitante,
                              Categoria categoria,
                              PrioridadTicket prioridad) {

        // cada vez que se crea un ticket, se incrementa el contador
        contador++;
        String id = String.valueOf(contador); // "1", "2", "3", ...

        return new TicketConstructor()
                .conId(id)
                .conTipo(tipo)
                .conTitulo(titulo)
                .conDescripcion(descripcion)
                .conSolicitante(solicitante)
                .conCategoria(categoria)
                .conPrioridad(prioridad)
                .construir();
    }
}

