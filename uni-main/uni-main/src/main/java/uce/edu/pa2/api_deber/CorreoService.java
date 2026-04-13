package uce.edu.pa2.api_deber;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
@ApplicationScoped
public class CorreoService {
    @Inject
    NotificadorMail notificador;

    public void procesar(String correoDestino, Mensaje correo) {

        System.out.println("Procesando pedido de: " + correo.getNombreP());

        notificador.enviar(correoDestino, correo);

        System.out.println("Proceso terminado");
    }
}
