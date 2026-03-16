package dominio.Checks;

public class CheckarRacaPet {

    public Boolean eRacaValida (String str){
        String expression = ".*[\\d\\W_].*";
        if (str.matches(expression)){
            System.out.println("Não é permitido digitar numeros ou caracteres especiais para raça");
            return false;
        }
        return true;
    }

}
