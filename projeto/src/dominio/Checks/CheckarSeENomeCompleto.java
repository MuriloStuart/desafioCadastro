package dominio.Checks;

import dominio.Exceptions.NomePetInvalidoException;

public class CheckarSeENomeCompleto {

    public boolean eNomeComleto(String str) {

        String expression;
        expression = "^(?=.* )[a-zA-Z ]+$";
        if (!str.matches(expression)){
            try {
                throw new NomePetInvalidoException();
            } catch (NomePetInvalidoException e) {
                throw new RuntimeException(e);
            }
        }
        return str.matches(expression);
    }
}
