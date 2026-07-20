package model;

import interfaces.Registrable;

// Representa a un cliente de la agencia de turismo.
public class Cliente extends Persona implements Registrable {

    private int puntos;

    public Cliente(String nombre,
                   String apellido,
                   String rut,
                   String telefono,
                   String correo,
                   int puntos) {

        super(nombre, apellido, rut, telefono, correo);
        this.puntos = puntos;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "\n========== CLIENTE ==========" +
                "\nNombre: " + getNombre() + " " + getApellido() +
                "\nRUT: " + getRut() +
                "\nTeléfono: " + getTelefono() +
                "\nCorreo: " + getCorreo() +
                "\nPuntos: " + puntos +
                "\n=============================";
    }

}
