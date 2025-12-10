
package ui;

import aplicacion.ServicioMesaAyuda;
import dominio.*;
import infraestructura.*;

import java.util.List;
import java.util.Scanner;

public class AppMesaAyuda {

    public static void main(String[] args) {

        // Repositorios en memoria
        RepositorioTicket repoTicket = new RepositorioTicketMemoria();
        RepositorioUsuario repoUsuario = new RepositorioUsuarioMemoria();
        RepositorioAgente repoAgente = new RepositorioAgenteMemoria();

        // Strategy, adapter, observer y cadena
        EstrategiaAsignacion estrategia = new AsignacionPorOrdenLlegada();
        Notificador notificador = new NotificadorConsola();

        ManejadorEscalamiento nivel1 = new ManejadorNivel1();
        ManejadorEscalamiento nivel2 = new ManejadorNivel2();
        ManejadorEscalamiento coordinador = new ManejadorCoordinador();
        nivel1.enlazarCon(nivel2).enlazarCon(coordinador);

        ServicioMesaAyuda servicio = new ServicioMesaAyuda(
                repoTicket, repoUsuario, repoAgente,
                estrategia, notificador, nivel1
        );

        // Datos semilla
        repoUsuario.guardar(new UsuarioSolicitante("u1", "Usuario Uno"));
        repoUsuario.guardar(new UsuarioSolicitante("u2", "Usuario Dos"));
        repoAgente.guardar(new AgenteSoporte("a1", "Agente Uno", 1));
        repoAgente.guardar(new AgenteSoporte("a2", "Agente Dos", 2));

        ObservadorTicketConsola observador = new ObservadorTicketConsola();

        Scanner s = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n ===MESA DE AYUDA=== ");
            System.out.println("1. Registrar ticket");
            System.out.println("2. Listar todos los tickets");
            System.out.println("3. Asignar ticket");
            System.out.println("4. Marcar en progreso");
            System.out.println("5. Marcar resuelto");
            System.out.println("6. Cerrar ticket");
            System.out.println("7. Listar por estado");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            String linea = s.nextLine();
            int opcion;
            try {
                opcion = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Opcion invalida.");
                continue;
            }

            try {
                switch (opcion) {
                    case 1 -> {
                        System.out.print("ID usuario (ej: u1): ");
                        String idUsuario = s.nextLine();

                        System.out.print("Tipo (Incidencia / Solicitud_Servicio): ");
                        TipoTicket tipo = TipoTicket.valueOf(s.nextLine().toUpperCase());

                        System.out.print("Titulo: ");
                        String titulo = s.nextLine();

                        System.out.print("Descripcion: ");
                        String descripcion = s.nextLine();

                        System.out.print("Categoria: ");
                        String categoria = s.nextLine();

                        System.out.print("Prioridad (Baja / Media / Alta / Critica): ");
                        PrioridadTicket prioridad = PrioridadTicket.valueOf(s.nextLine().toUpperCase());

                        Ticket t = servicio.registrarTicket(
                                idUsuario, tipo, titulo, descripcion, categoria, prioridad
                        );
                        t.agregarObservador(observador);

                        System.out.println("Ticket creado con ID: " + t.getId());
                    }
                    case 2 -> {
                        List<Ticket> tickets = servicio.listarTodos();
                        if (tickets.isEmpty()) {
                            System.out.println("No hay tickets registrados.");
                        } else {
                            for (Ticket t : tickets) {
                                System.out.println(t.getId() + " - " + t.getEstado()
                                        + " - Usuario: " + t.getSolicitante().getNombre());
                            }
                        }
                    }
                    case 3 -> {
                        System.out.print("ID ticket: ");
                        String idTicket = s.nextLine();
                        servicio.asignarTicket(idTicket);
                        System.out.println("Ticket asignado.");
                    }
                    case 4 -> {
                        System.out.print("ID ticket: ");
                        String idTicket = s.nextLine();
                        servicio.marcarEnProgreso(idTicket);
                        System.out.println("Ticket en progreso.");
                    }
                    case 5 -> {
                        System.out.print("ID ticket: ");
                        String idTicket = s.nextLine();
                        servicio.marcarResuelto(idTicket);
                        System.out.println("Ticket resuelto.");
                    }
                    case 6 -> {
                        System.out.print("ID ticket: ");
                        String idTicket = s.nextLine();
                        servicio.cerrarTicket(idTicket);
                        System.out.println("Ticket cerrado.");
                    }
                    case 7 -> {
                        System.out.print("Estado (Abierto, Asignado, En_Progreso, En_Espera, Resuelto, Cerrado): ");
                        EstadoTicket estado = EstadoTicket.valueOf(s.nextLine().toUpperCase());
                        List<Ticket> tickets = servicio.listarPorEstado(estado);
                        if (tickets.isEmpty()) {
                            System.out.println("No hay tickets en ese estado.");
                        } else {
                            for (Ticket t : tickets) {
                                System.out.println(t.getId() + " - " + t.getEstado());
                            }
                        }
                    }
                    case 0 -> salir = true;
                    default -> System.out.println("Opcion invalida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Saliendo del sistema");
    }
}
