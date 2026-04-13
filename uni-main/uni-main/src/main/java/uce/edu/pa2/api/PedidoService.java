package uce.edu.pa2.api;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

    //Aqui va la inyeccion de dependencias,
    //es decir, el contenedor de CDI va a inyectar una instancia de NotificadorMail
    @Inject
    private NotificadorMail notificadorMail;

     public void registrar(Pedido pedido){

        System.out.println("Registrando pedido");
        System.out.println("Cliente:" + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos");

        //sin DI
        //NotificadorMail n1 = new NotificadorMail();
        
        //notificamos al cliente que se ha creado el pedido
        //Con DI por el contenedor
        notificadorMail.enviar(pedido.getCorreo(),"Se ha creado un pedido para ser atendido");

    }

}
