package exceptions;

// Excepción personalizada para indicar un RUT inválido.
public class RutInvalidoException extends Exception {

    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }

}
