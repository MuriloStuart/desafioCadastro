package dominio.Checks;

public class CheckarIdadePet {

    public boolean eIdadeValida(double b) {
        if (b > 20){
            System.out.println("Idade Invalida - Maior que 20 anos");
         return false;
        }
        return true;
    }
}
