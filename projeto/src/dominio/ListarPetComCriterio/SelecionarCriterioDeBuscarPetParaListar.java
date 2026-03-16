package dominio.ListarPetComCriterio;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SelecionarCriterioDeBuscarPetParaListar {
    int selecionaTipoAnimal = 0;
    String tipoAnimal;
    int selecionaCritterioDeBusca1 = 0;
    String criterioDeBusca1;
    int selecionaCritterioDeBusca2 = 0;
    String criterioDeBusca2;
    int respostaUsuario;
    Scanner scanner = new Scanner(System.in);
    BuscaPetParaListar buscaPetParaListar = new BuscaPetParaListar();

    public void selecionarCriterioDeBuscarPetParaListar() {
        while (selecionaTipoAnimal != 1 && selecionaTipoAnimal != 2) {
            System.out.println("Qual o tipo de animal deseja buscar? 1 - para cachorro / 2 - para gato");
            try {
                selecionaTipoAnimal = scanner.nextInt();
                if (selecionaTipoAnimal == 1){
                    tipoAnimal = "Cachorro";
                } else if (selecionaTipoAnimal == 2) {
                    tipoAnimal = "Gato";
                } else {
                    System.out.println("Digite 1 ou 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite um numero valido");
            }
            scanner.nextLine();
        }
        selecionaTipoAnimal = 0;

        while (selecionaCritterioDeBusca1 < 1 || selecionaCritterioDeBusca1 > 6) {
            System.out.println("Deseja pesquisar por qual criterio?");
            System.out.println("1 - Nome");
            System.out.println("2 - Sexo");
            System.out.println("3 - Idade");
            System.out.println("4 - Peso");
            System.out.println("5 - Raça");
            System.out.println("6 - Endereço");
            try {
                selecionaCritterioDeBusca1 = scanner.nextInt();
                scanner.nextLine();
                switch (selecionaCritterioDeBusca1){
                    case 1:
                        System.out.println("Digite o nome que deseja procurar");
                        criterioDeBusca1 = scanner.nextLine();
                        break;
                    case 2:
                        System.out.println("Digite o sexo que deseja procurar");
                        criterioDeBusca1 = scanner.nextLine();
                        break;
                    case 3:
                        System.out.println("Digite a idade que deseja procurar");
                        criterioDeBusca1 = scanner.nextLine();
                        break;
                    case 4:
                        System.out.println("Digite o peso que deseja procurar");
                        criterioDeBusca1 = scanner.nextLine();
                        break;
                    case 5:
                        System.out.println("Digite a raça que deseja procurar");
                        criterioDeBusca1 = scanner.nextLine();
                        break;
                    case 6:
                        System.out.println("Digite o endereço que deseja procurar (rua, numero, cidade)");
                        criterioDeBusca1 = scanner.nextLine();
                        break;
                    default:
                        System.out.println("Digite um numero de 1 a 6");
                }
            } catch (InputMismatchException e) {
                System.out.println("Digite um numero de 1 a 6");
            }
            scanner.nextLine();
        }


        while (respostaUsuario != 2) {
            System.out.println("Deseja adiconar mais algum criteiro de busca? 1 - SIM / 2 - NÃO");
            try {
                respostaUsuario = scanner.nextInt();
                if (respostaUsuario == 1) {
                    selecionaCritterioDeBusca2 = 0;
                    while (selecionaCritterioDeBusca2 < 1 || selecionaCritterioDeBusca2 > 6) {
                        System.out.println("Deseja pesquisar por qual criterio?");
                        System.out.println("1 - Nome");
                        System.out.println("2 - Sexo");
                        System.out.println("3 - Idade");
                        System.out.println("4 - Peso");
                        System.out.println("5 - Raça");
                        System.out.println("6 - Endereço");
                        try {
                            selecionaCritterioDeBusca2 = scanner.nextInt();
                            if (selecionaCritterioDeBusca1 == selecionaCritterioDeBusca2) {
                                System.out.println("Você digitou o mesmo criterio de busca selecionado anteriormente");
                                respostaUsuario = 0;
                            } else {
                                switch (selecionaCritterioDeBusca2){
                                    case 1:
                                        System.out.println("Digite o nome que deseja procurar");
                                        criterioDeBusca2 = scanner.nextLine();
                                        respostaUsuario = 2;
                                        break;
                                    case 2:
                                        System.out.println("Digite o sexo que deseja procurar");
                                        criterioDeBusca2 = scanner.nextLine();
                                        respostaUsuario = 2;
                                        break;
                                    case 3:
                                        System.out.println("Digite a idade que deseja procurar");
                                        criterioDeBusca2 = scanner.nextLine();
                                        respostaUsuario = 2;
                                        break;
                                    case 4:
                                        System.out.println("Digite o peso que deseja procurar");
                                        criterioDeBusca2 = scanner.nextLine();
                                        respostaUsuario = 2;
                                        break;
                                    case 5:
                                        System.out.println("Digite a raça que deseja procurar");
                                        criterioDeBusca2 = scanner.nextLine();
                                        respostaUsuario = 2;
                                        break;
                                    case 6:
                                        System.out.println("Digite o endereço que deseja procurar (rua, numero, cidade)");
                                        criterioDeBusca2 = scanner.nextLine();
                                        respostaUsuario = 2;
                                        break;
                                    default:
                                        System.out.println("Digite um numero de 1 a 6");
                                }
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Digite um numero de 1 a 6");
                        }
                        scanner.nextLine();
                    }

                }
            } catch (InputMismatchException e) {
                System.out.println("Digite um numero valido");
            }
            scanner.nextLine();
        }
        respostaUsuario = 0;
        selecionaCritterioDeBusca2 = 0;
        selecionaCritterioDeBusca1 = 0;


        if (criterioDeBusca2 != null){
            buscaPetParaListar.buscaCom2Criterio(tipoAnimal,criterioDeBusca1,criterioDeBusca2);
        } else {
            buscaPetParaListar.buscaCom1Criterio(tipoAnimal,criterioDeBusca1);
        }






    }


}

