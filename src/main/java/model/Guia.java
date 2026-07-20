package model;

import interfaces.Registrable;

// Representa a un guía turístico.
public class Guia extends Persona implements Registrable  {

    private String especialidad;

    public Guia(String nombre,
                String apellido,
                String rut,
                String telefono,
                String correo,
                String especialidad) {

        super(nombre, apellido, rut, telefono, correo);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public void registrar() {
        System.out.println("Guía registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "\n=========== GUÍA ===========" +
                "\nNombre: " + getNombre() + " " + getApellido() +
                "\nRUT: " + getRut() +
                "\nTeléfono: " + getTelefono() +
                "\nCorreo: " + getCorreo() +
                "\nEspecialidad: " + especialidad +
                "\n============================";
    }

}
