package utils;

import exceptions.RutInvalidoException;

// Clase utilitaria para validar el RUT.
public class ValidadorRut {

    // Valida que el RUT tenga un formato básico.
    public static void validarRut(String rut) throws RutInvalidoException {

        if (rut == null) {
            throw new RutInvalidoException("El RUT no puede ser nulo.");
        }

        if (rut.equals("")) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }

        if (!rut.contains("-")) {
            throw new RutInvalidoException("El RUT debe contener un guion (-).");
        }

    }

}