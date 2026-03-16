package dominio.ListarPetComCriterio;



import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class BuscaPetParaListar {
    String dir = "C:\\Users\\stuar\\IdeaProjects\\desafioCadastro\\projeto\\petsCadastrados";
    File file = new File(dir);
    public ArrayList<String> lista = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);


    public void buscaCom1Criterio(String tipoAnimal, String criterio1){
        for (String arq : file.list()) {
            if (arq.endsWith(".txt")) {
                try {
                    leituraCom1Criteiro(dir + "\\" + arq,criterio1,tipoAnimal);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
        System.out.println("Pressione enter para voltar ao menu inicial");
        scanner.nextLine();
    }



    private void leituraCom1Criteiro(String dir, String tipoAnimal, String criterio1) throws Exception {
        String linha,str2;
        boolean temOTipoAnimal = false,temCriteiro1 = false;
        BufferedReader br = new BufferedReader(new FileReader((dir)));
        while ((linha = br.readLine()) != null) {
            if (linha.toUpperCase().contains(tipoAnimal.toUpperCase())){
               temOTipoAnimal = true;
            }
            if (linha.toUpperCase().contains(criterio1.toUpperCase())){
                temCriteiro1 = true;
            }
        }

        BufferedReader br2 = new BufferedReader(new FileReader((dir)));
        if (temOTipoAnimal && temCriteiro1){
            lista.add(dir);
            System.out.print(lista.indexOf(dir) + 1 +". ");
            while ((str2 = br2.readLine()) != null){
                System.out.print(str2 + " - ");
            }
            System.out.println("\n");
        }
        br.close();
        br2.close();

    }


    public void buscaCom2Criterio(String tipoAnimal, String criterio1, String criterio2) {
        for (String arq : file.list()) {
            if (arq.endsWith(".txt")) {
                try {
                    leituraCom2Criteiro(dir + "\\" + arq,criterio1,tipoAnimal,criterio2);
                } catch (Exception ex) {
                }
            }
        }
        System.out.println("Pressione Enter para voltar ao menu inicial");
        scanner.nextLine();
    }


    public void leituraCom2Criteiro(String dir, String tipoAnimal, String criterio1, String criterio2) throws Exception {
        String linha = "",str2;
        boolean temOTipoAnimal = false,temCriteiro1 = false, temCriterio2 = false;
        BufferedReader br = new BufferedReader(new FileReader(new File(dir)));
        while ((linha = br.readLine()) != null) {
            if (linha.toUpperCase().contains(tipoAnimal.toUpperCase())){
                temOTipoAnimal = true;
            }
            if (linha.toUpperCase().contains(criterio1.toUpperCase())){
                temCriteiro1 = true;
            }
            if (linha.toUpperCase().contains(criterio2.toUpperCase())){
                temCriterio2 = true;
            }
        }
        BufferedReader br2 = new BufferedReader(new FileReader(new File(dir)));
        if (temOTipoAnimal && temCriteiro1 && temCriterio2){
            lista.add(dir);
            System.out.print(lista.indexOf(dir) + 1 + ". ");
            while ((str2 = br2.readLine()) != null){
                System.out.print(str2 + " - ");
            }
            System.out.println("\n");
        }
        br.close();
        br2.close();
    }




}
