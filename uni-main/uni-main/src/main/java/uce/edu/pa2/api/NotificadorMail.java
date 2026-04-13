package uce.edu.pa2.api;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
//esta lclase la va a getionar el contenedor de CDI,
//  es decir, va a ser un bean gestionado por CDI
    public class NotificadorMail {

     public void enviar(String correo, String mensaje) {
        System.out.println("Se envia el mail al correo: " + correo);
        System.out.println("Con el mensaje: " + mensaje);

    }


    
    }
