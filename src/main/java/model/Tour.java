package model;

import interfaces.Registrable;

// Representa un tour ofrecido por la agencia.
public class Tour implements Registrable {

    private String nombre;
    private String destino;
    private int precio;
    private int duracion;
    private Guia guia;

    public Tour(String nombre, String destino,
                int precio, int duracion, Guia guia) {
        this.nombre = nombre;
        this.destino = destino;
        this.precio = precio;
        this.duracion = duracion;
        this.guia = guia;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public Guia getGuia() {
        return guia;
    }

    public void setGuia(Guia guia) {
        this.guia = guia;
    }

    @Override
    public void registrar() {
        System.out.println("Tour registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "\n-----------------------------" +
                "\nTour: " + nombre +
                "\nDestino: " + destino +
                "\nPrecio: $" + precio +
                "\nDuración: " + duracion + " horas" +
                "\nGuía: " + guia.getNombre() + " " + guia.getApellido() +
                "\nEspecialidad: " + guia.getEspecialidad() +
                "\n-----------------------------";
    }
}
