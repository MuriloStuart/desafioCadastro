package dominio.AlterarPet;

import dominio.Checks.CheckarIdadePet;
import dominio.Checks.CheckarPesoPet;
import dominio.Checks.CheckarRacaPet;
import dominio.Checks.CheckarSeENomeCompleto;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AlterarPetCadastrado {
    public String nome;
    public String tipoPet;
    public String sexoPet;
    public String endereco;
    public String rua;
    public String numeroCasaUsuario;
    public String cidade;
    public double idadePet;
    public String idadePetUsuario;
    public String pesoPetUsuario;
    public double pesoPet;
    public String raca;
    public int escolhaUsuario;
    CheckarSeENomeCompleto checkarSeENomeCompleto = new CheckarSeENomeCompleto();
    Scanner scanner = new Scanner(System.in);
    CheckarIdadePet checkarIdadePet = new CheckarIdadePet();
    CheckarPesoPet checkarPesoPet = new CheckarPesoPet();
    CheckarRacaPet checkarRacaPet = new CheckarRacaPet();

    public void alterarPetCadastrado (String dir) throws IOException {
        File file = new File(dir);
        nome = Files.readAllLines(Paths.get(file.toURI())).get(0);


        while (escolhaUsuario != 2){
            try {
                System.out.println(nome);
                System.out.println("Você deseja alterar o nome? 1 - Para sim / 2 - Para não ");
                escolhaUsuario = scanner.nextInt();
                scanner.nextLine();
                if (escolhaUsuario == 1){
                    System.out.println("Digite o nome completo abaixo:");
                    nome = scanner.nextLine();
                    if (nome.isEmpty()) {
                        nome = "NÃO INFORMADO";
                    } else {
                        checkarSeENomeCompleto.eNomeComleto(nome);
                    }
                    escolhaUsuario = 2;
                }else if (escolhaUsuario != 2) {
                    System.out.println("Você deve digitar 1 ou 2");
                }
            } catch (InputMismatchException ex){
                System.out.println("Digite um numero valido");
                scanner.nextLine();
            }
        }
        escolhaUsuario = 0;


       tipoPet = Files.readAllLines(Paths.get(file.toURI())).get(1);
       sexoPet = Files.readAllLines(Paths.get(file.toURI())).get(2);



       endereco = Files.readAllLines(Paths.get(file.toURI())).get(3);

       while (escolhaUsuario!= 2){
           try {
               System.out.println(endereco);
               System.out.println("Você deseja alterar o endereço: 1 - Para sim / 2 - Para não");
               escolhaUsuario = scanner.nextInt();
               scanner.nextLine();
               if (escolhaUsuario == 1){
                   System.out.println("Digite a rua:");
                   rua = scanner.nextLine();
                   int verificador = 0;
                   while (verificador == 0) {
                       System.out.println("Digite o numero");
                       numeroCasaUsuario = scanner.nextLine();
                       if (numeroCasaUsuario.isEmpty()) {
                           numeroCasaUsuario = "Não informado";
                           verificador++;
                           escolhaUsuario = 2;
                       } else {
                           try {
                               Integer.parseInt(numeroCasaUsuario);
                               verificador++;
                               escolhaUsuario = 2;
                           } catch (NumberFormatException e) {
                               System.out.println("Digite um numero");
                           }
                       }
                       System.out.println("Digite a cidade:");
                       cidade = scanner.nextLine();
                       endereco = rua + ", " + numeroCasaUsuario + ", " + cidade;
                   }
               } else if (escolhaUsuario != 2) {
                   System.out.println("Você deve digitar 1 ou 2");
               }
           } catch (InputMismatchException ex){
               System.out.println("Digite um numero valido");
               scanner.nextLine();
           }

       }
       escolhaUsuario = 0;

       idadePetUsuario = Files.readAllLines(Paths.get(file.toURI())).get(4);

        while (escolhaUsuario != 2) {
            try {
                System.out.println(idadePetUsuario);
                System.out.println("Você deseja alterar a idade do pet: 1 - Para sim / 2 - Para não");
                escolhaUsuario = scanner.nextInt();
                scanner.nextLine();
                if (escolhaUsuario == 1){
                    System.out.println("Digite a idade:");
                    int verificador = 0;
                    while (verificador == 0) {
                        idadePetUsuario = scanner.nextLine();
                        if (idadePetUsuario.isEmpty()) {
                            idadePetUsuario = "Não informado";
                            verificador++;
                            escolhaUsuario = 2;
                        } else {
                            try {
                                idadePet = Double.parseDouble(idadePetUsuario.replace(',', '.'));
                                if (checkarIdadePet.eIdadeValida(idadePet)) {
                                    verificador++;
                                    escolhaUsuario = 2;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Digite um numero");
                            }
                        }
                    }
                } else if (escolhaUsuario != 2) {
                    System.out.println("Você deve digitar 1 ou 2");
                }
            }catch (InputMismatchException ex){
                System.out.println("Digite um numero valido");
                scanner.nextLine();
            }

        }
        escolhaUsuario = 0;

        pesoPetUsuario = Files.readAllLines(Paths.get(file.toURI())).get(5);

        while (escolhaUsuario != 2) {
            try {
                System.out.println(pesoPetUsuario);
                System.out.println("Você deseja alterar o peso do pet: 1 - Para sim / 2 - Para não");
                escolhaUsuario = scanner.nextInt();
                scanner.nextLine();
                if (escolhaUsuario == 1){
                    int verificador = 0;
                    while (verificador == 0) {
                        System.out.println("Digite o peso:");
                        pesoPetUsuario = scanner.nextLine();
                        if (pesoPetUsuario.isEmpty()) {
                            pesoPetUsuario = "Não informado";
                            verificador++;
                            escolhaUsuario = 2;
                        } else {
                            try {
                                pesoPet = Double.parseDouble(pesoPetUsuario.replace(',', '.'));
                                if (checkarPesoPet.ePesoValido(pesoPet)) {
                                    verificador++;
                                    escolhaUsuario = 2;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Digite um numero");
                            }
                        }
                    }
                } else if (escolhaUsuario != 2) {
                    System.out.println("Você deve digitar 1 ou 2");
                }
            }catch (InputMismatchException ex){
                System.out.println("Digite um numero valido");
                scanner.nextLine();
            }

        }
        escolhaUsuario = 0;
        raca = Files.readAllLines(Paths.get(file.toURI())).get(6);

        while (escolhaUsuario != 2){
            try {
                System.out.println(raca);
                System.out.println("Você deseja alterar a raça: 1 - Para sim / 2 - Para não");
                escolhaUsuario = scanner.nextInt();
                scanner.nextLine();
                if (escolhaUsuario == 1){
                        System.out.println("Digite a raça:");
                        raca = scanner.nextLine();
                        if (raca.isEmpty()) {
                            raca = "NaoInformado";
                            escolhaUsuario = 2;
                        }
                        if (checkarRacaPet.eRacaValida(raca)){
                            escolhaUsuario = 2;
                        }

                }else if (escolhaUsuario != 2) {
                    System.out.println("Você deve digitar 1 ou 2");
                }
            } catch (InputMismatchException ex){
                System.out.println("Digite um numero valido");
                scanner.nextLine();
            }
        }

        new FileWriter(file, false).close();

        try (FileWriter fw = new FileWriter(file, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(nome);
            bw.newLine();
            bw.write(tipoPet);
            bw.newLine();
            bw.write(sexoPet);
            bw.newLine();
            bw.write(endereco);
            bw.newLine();
            bw.write(idadePetUsuario);
            bw.newLine();
            bw.write(pesoPetUsuario);
            bw.newLine();
            bw.write(raca);
            bw.flush();
        } catch (IOException ex) {
            System.out.println("Não foi possivel criar o arquivo");
        }









    }
}
