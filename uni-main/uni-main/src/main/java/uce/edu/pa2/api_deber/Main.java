package uce.edu.pa2.api_deber;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;


@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);

    }


    public static class App implements QuarkusApplication{
        @Inject
        private CorreoService correoService;

        @Override
        public int run(String... args) throws Exception {
        Mensaje mensaje = new Mensaje("Andy Suquilandi","andy@gmail.com", "Confirmación de proceso\n"
                        , "12/4/2026\n", "Estimado usuario,\n"+ 
                        "Se ha ejecutado correctamente la operación solicitada en el sistema."+
                        "No es necesario realizar ninguna acción adicional.\n"+
                        "Si tienes alguna duda, puedes responder a este correo.");
        
        

        this.correoService.procesar ("paul@gmail.com",mensaje);
        


            return 0;
        }
    }
}

