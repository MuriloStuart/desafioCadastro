package dominio.AlterarPet;

import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Objects;
import java.util.Scanner;

public class BuscaPetParaAlterar {
    String dir = "C:\\Users\\stuar\\IdeaProjects\\desafioCadastro\\projeto\\petsCadastrados";
    File file = new File(dir);
    int escolhaAnimalUsuario;
    public ArrayList<String> lista = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    AlterarPetCadastrado alterarPetCadastrado = new AlterarPetCadastrado();


    public void buscaCom1Criterio(String tipoAnimal, String criterio1){
        for (String arq : file.list()) {
            if (arq.endsWith(".txt")) {
                try {
                    leituraCom1Criteiro(dir + "\\" + arq,criterio1,tipoAnimal);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            } else {
                System.out.println("Não existe pet cadastrado");
            }
        }

        if (lista.isEmpty()){
            System.out.println("Não foi encontrado nenhum pet com o criterio de busca selecionado");
            System.out.println("Digite enter para voltar ao Menu principal");
            scanner.nextLine();
        } else {
            System.out.println("Digite o numero do animal que deseja alterar");
            try {
                escolhaAnimalUsuario = scanner.nextInt();
                if (escolhaAnimalUsuario > lista.size() || escolhaAnimalUsuario <= 0){
                    System.out.println("Você digitou um numero de pet que não existe");
                } else {
                    alterarPetCadastrado.alterarPetCadastrado(lista.get(escolhaAnimalUsuario-1));
                }

            }catch (InputMismatchException e){
                System.out.println("Digite um numero");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }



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
        for (String arq : Objects.requireNonNull(file.list())) {
            if (arq.endsWith(".txt")) {
                try {
                    leituraCom2Criteiro(dir + "\\" + arq,criterio1,tipoAnimal,criterio2);
                } catch (Exception _) {
                }
            } else {
                System.out.println("Não existe pet cadastrado");
            }
        }
        if (lista.isEmpty()){
            System.out.println("Não foi encontrado nenhum pet com o criterio de busca selecionado");
            System.out.println("Digite enter para voltar ao Menu principal");
            scanner.nextLine();
        } else {
            System.out.println("Digite o numero do animal que deseja alterar");
            try {
                escolhaAnimalUsuario = scanner.nextInt();
                if (escolhaAnimalUsuario > lista.size() || escolhaAnimalUsuario <= 0){
                    System.out.println("Você digitou um numero de pet que não existe");
                } else {
                    alterarPetCadastrado.alterarPetCadastrado(lista.get(escolhaAnimalUsuario-1));
                }

            }catch (InputMismatchException e){
                System.out.println("Digite um numero");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


    }


    private void leituraCom2Criteiro(String dir, String tipoAnimal, String criterio1, String criterio2) throws Exception {
        String linha,str2;
        boolean temOTipoAnimal = false,temCriteiro1 = false, temCriterio2 = false;
        BufferedReader br = new BufferedReader(new FileReader((dir)));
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
        BufferedReader br2 = new BufferedReader(new FileReader((dir)));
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
