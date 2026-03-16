package dominio.Exceptions;

public class IdadePetInvalidaExeption extends Exception{
    public IdadePetInvalidaExeption(String message) {
        super("Idade invalida - Maior que 20 anos");
    }

    public IdadePetInvalidaExeption() {
    }
}
