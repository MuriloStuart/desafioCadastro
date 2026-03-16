package dominio.Checks;

public class CheckarPesoPet {

    public Boolean ePesoValido(double b){
        if (b > 60 || b < 0.5){
            System.out.println("Peso Invalido - Maior que 60KG ou Menor que 0,5KG");
            return false;
        }
        return true;
    }
}
