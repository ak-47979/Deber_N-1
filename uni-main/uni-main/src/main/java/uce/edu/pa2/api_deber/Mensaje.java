package uce.edu.pa2.api_deber;

public class Mensaje {
    private String nombreP;
    private String correo;
    private String titulo;
    private String fecha;
    private String contenido;

    public Mensaje(){

    }

    public Mensaje(String nombreP,String correo , String titulo, String fecha, String contenido) {
        this.nombreP = nombreP;
        this.correo = correo;
        this.titulo = titulo;
        this.fecha = fecha;
        this.contenido = contenido;
    }

    public String getNombreP() {
        return nombreP;
    }

    public void setNombreP(String nombreP) {
        this.nombreP = nombreP;
    }

     public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

}