package usos;

import dominio.AlterarPet.SelecionarCriterioDeBuscarPetParaAlterar;
import dominio.ListarTodosOsPets.ListarTodosPets;
import dominio.ListarPetComCriterio.SelecionarCriterioDeBuscarPetParaListar;
import dominio.CadastroPet.CadastroPet;
import dominio.DeletarPet.SelecionarCriterioDeBuscarPetParaDeletar;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Usoprincipal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CadastroPet cadastroPet = new CadastroPet();
        SelecionarCriterioDeBuscarPetParaAlterar selecionarCriterioDeBuscarPetParaAlterar = new SelecionarCriterioDeBuscarPetParaAlterar();
        ListarTodosPets listarTodosPets = new ListarTodosPets();
        SelecionarCriterioDeBuscarPetParaListar selecionarCriterioDeBuscarPetParaListar = new SelecionarCriterioDeBuscarPetParaListar();
        SelecionarCriterioDeBuscarPetParaDeletar selecionarCriterioDeBuscarPetParaDeletar = new SelecionarCriterioDeBuscarPetParaDeletar();
        int opcaoUsuario = 0;

        while (opcaoUsuario != 6){
            System.out.println("\n");
            System.out.println("1. Cadastrar um novo pet");
            System.out.println("2. Alterar os dados do pet cadastrado");
            System.out.println("3. Deletar um pet cadastrado");
            System.out.println("4. Listar todos os pets cadastrados");
            System.out.println("5. Listar pets por algum critério (idade, nome, raça)");
            System.out.println("6. Sair");



            try {
                System.out.println("Digite a abaixo a opção desejada");
                opcaoUsuario = scanner.nextInt();

                switch (opcaoUsuario){
                    case 1:
                        cadastroPet.cadastropet();
                        break;
                    case 2:
                        selecionarCriterioDeBuscarPetParaAlterar.selecionarCriterioDeBuscarPetParaAlterar();
                        break;
                    case 3:
                        selecionarCriterioDeBuscarPetParaDeletar.selecionarCriterioDeBuscarPetParaDeletar();
                        break;
                    case 4:
                        listarTodosPets.listarTodosPets();
                        break;
                    case 5:
                        selecionarCriterioDeBuscarPetParaListar.selecionarCriterioDeBuscarPetParaListar();
                        break;
                    case 6:
                        break;
                    default:
                        System.out.println("Você digitou um numero invalido");

                }
            } catch (InputMismatchException e) {
                System.out.println("Ops... você digitou um numero ou caractere invalido. Precisamos que digite apenas números inteiros.");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            scanner.nextLine();




        }

    }
}
