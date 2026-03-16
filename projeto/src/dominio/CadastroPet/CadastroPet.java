package dominio.CadastroPet;

import dominio.Checks.CheckarPesoPet;
import dominio.Checks.CheckarRacaPet;
import dominio.Checks.CheckarSeENomeCompleto;
import dominio.Checks.CheckarIdadePet;
import dominio.Enums.SexoPet;
import dominio.Enums.TipoPet;
import dominio.Pet.Pet;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CadastroPet {
    File file = new File("C:\\Users\\stuar\\IdeaProjects\\desafioCadastro\\projeto\\formulario\\formulario.txt");
    public String nome;
    public TipoPet tipoPet;
    int selecionarTipoPet = 0;
    public SexoPet sexoPet;
    int selecionarSexoPet = 0;
    public String endereco;
    public String rua;
    public String numeroCasaUsuario;
    public int numeroCasa;
    public String cidade;
    public String idadePetUsuario;
    public double idadePet;
    public String pesoPetUsuario;
    public String pesoPetUsuarioFormatada;
    public double pesoPet;
    public String raca;
    Scanner input = new Scanner(System.in);
    CheckarSeENomeCompleto checkarSeENomeCompleto = new CheckarSeENomeCompleto();
    CheckarIdadePet checkarIdadePet = new CheckarIdadePet();
    CheckarPesoPet checkarPesoPet = new CheckarPesoPet();
    CheckarRacaPet checkarRacaPet = new CheckarRacaPet();



    public void cadastropet() throws IOException {
        input.nextLine();
        System.out.println("\n" + Files.readAllLines(Paths.get(file.toURI())).get(0));
        nome = input.nextLine();
        if (nome.isEmpty()) {
            nome = "NÃO INFORMADO";
        } else {
            checkarSeENomeCompleto.eNomeComleto(nome);
        }

        while (selecionarTipoPet != 1 && selecionarTipoPet != 2) {
            System.out.println("\n" + Files.readAllLines(Paths.get(file.toURI())).get(1));
            selecionarTipoPet = input.nextInt();
            try {
                switch (selecionarTipoPet) {
                    case 1:
                        tipoPet = TipoPet.CACHORRO;
                        break;
                    case 2:
                        tipoPet = TipoPet.GATO;
                        break;
                    default:
                        System.out.println("Digite 1 Ou 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ops... você digitou um numero ou caractere invalido. Precisamos que digite apenas números inteiros.");
            }
        }
        selecionarTipoPet = 0;

        while (selecionarSexoPet != 1 && selecionarSexoPet != 2) {
            System.out.println("\n" + Files.readAllLines(Paths.get(file.toURI())).get(2));
            selecionarSexoPet = input.nextInt();
            try {
                switch (selecionarSexoPet) {
                    case 1:
                        sexoPet = SexoPet.MASCULINO;
                        break;
                    case 2:
                        sexoPet = SexoPet.FEMININO;
                        break;
                    default:
                        System.out.println("Digite 1 Ou 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ops... você digitou um numero ou caractere invalido. Precisamos que digite apenas números inteiros.");
            }
        }
        selecionarSexoPet = 0;


        input.nextLine();
        System.out.println("\n" + Files.readAllLines(Paths.get(file.toURI())).get(3));
        System.out.println(Files.readAllLines(Paths.get(file.toURI())).get(4));
        rua = input.nextLine();

        int verificador = 0;
        while (verificador == 0){
            System.out.println(Files.readAllLines(Paths.get(file.toURI())).get(5));
            numeroCasaUsuario = input.nextLine();
            if (numeroCasaUsuario.isEmpty()){
                numeroCasaUsuario = "Não informado";
                verificador++;
            } else {
                try{
                    numeroCasa = Integer.parseInt(numeroCasaUsuario);
                    verificador++;
                } catch (NumberFormatException e){
                    System.out.println("Digite um numero");
                }
            }


        }
        verificador = 0;

        System.out.println(Files.readAllLines(Paths.get(file.toURI())).get(6));
        cidade = input.nextLine();
        if (cidade.isEmpty()){
            cidade = "CidadeNãoInformada";
        }

        endereco = rua + ", " + numeroCasaUsuario + ", " + cidade;



        while (verificador == 0) {
            System.out.println(Files.readAllLines(Paths.get(file.toURI())).get(7));
            idadePetUsuario = input.nextLine();
            if (idadePetUsuario.isEmpty()) {
                idadePetUsuario = "Não informado";
                verificador++;
            } else {

                try {
                    idadePet = Double.parseDouble(idadePetUsuario.replace(',', '.'));
                    if (checkarIdadePet.eIdadeValida(idadePet)) {
                        verificador++;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Digite um numero");
                }
            }
        }
        verificador = 0;

        while (verificador == 0) {
            System.out.println(Files.readAllLines(Paths.get(file.toURI())).get(8));
            pesoPetUsuario = input.nextLine();
            if (pesoPetUsuario.isEmpty()) {
                pesoPetUsuario = "Não informado ";
                verificador++;
            } else {
                try {
                    pesoPet = Double.parseDouble(pesoPetUsuario.replace(',', '.'));
                    if (checkarPesoPet.ePesoValido(pesoPet)) {
                        verificador++;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Digite um numero");
                }
            }


        }
        input.nextLine();

        do {
            System.out.println(Files.readAllLines(Paths.get(file.toURI())).get(9));
            raca = input.nextLine();
            if (raca.isEmpty()) {
                raca = "NaoInformado";
            }
        } while (!checkarRacaPet.eRacaValida(raca));

        Pet pet = new Pet(nome,tipoPet.label,sexoPet.label,endereco,idadePetUsuario,pesoPetUsuario,raca);


    }


}
