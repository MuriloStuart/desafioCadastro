package dominio.Exceptions;

public class NomePetInvalidoException extends Exception{
    public NomePetInvalidoException() {
        super("Nome invalido, Digite o nome e sobrenome do seu pet sem numeros os caracteres especiais");
    }

    public NomePetInvalidoException(String message) {
        super(message);
    }
}
