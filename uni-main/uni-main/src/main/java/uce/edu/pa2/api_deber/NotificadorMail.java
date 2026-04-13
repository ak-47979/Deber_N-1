package uce.edu.pa2.api_deber;

import jakarta.enterprise.context.ApplicationScoped;
@ApplicationScoped
public class NotificadorMail {

    public void enviar(String correo, Mensaje mensaje) {
        System.out.println("Contenido:\n"+"Enviando correo a: " + correo);
        System.out.println("Nombre: " + mensaje.getNombreP());
        System.out.println("Correo: " + mensaje.getCorreo());
        System.out.println("Titulo: "+ mensaje.getTitulo());
        System.out.println("Fecha: "+ mensaje.getFecha());
        System.out.println(mensaje.getContenido());
    }
}
