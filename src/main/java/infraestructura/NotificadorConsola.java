/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package infraestructura;

import dominio.Notificador;

public class NotificadorConsola implements Notificador {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[NOTIFICACION] Para " + destinatario + ": " + mensaje);
    }
}
