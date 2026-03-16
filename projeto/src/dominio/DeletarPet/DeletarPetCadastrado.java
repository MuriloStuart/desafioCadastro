package dominio.DeletarPet;

import java.io.File;
import java.util.Scanner;

public class DeletarPetCadastrado {
    Scanner scanner = new Scanner(System.in);
    public void deletarPetCadastrado(String dir){
        File fileParaDeletar = new File(dir);
        if (fileParaDeletar.delete()) {
            System.out.println("Deletado o arquivo: " + fileParaDeletar.getName() + " com sucesso");
        } else {
            System.out.println("Failed to delete the file.");
        }
        System.out.println("Pressione Enter para voltar a menu inical");
        scanner.nextLine();

    }
}
