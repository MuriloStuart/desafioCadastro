package dominio.Exceptions;

public class PesoPetInvalidoException extends Exception{
    public PesoPetInvalidoException() {
       super("Peso Invalido - Maior que 60Kg ou Menor que 0,5kg");
    }

    public PesoPetInvalidoException(String message) {
        super(message);
    }
}
