package dominio.Pet;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pet {
    public String nome;
    public String tipoPet;
    public String sexoPet;
    public String endereco;
    public String idadePet;
    public String pesoPet;
    public String raca;
    public String nomeTitulo;


    public Pet(String nome, String tipoPet, String sexoPet, String endereco, String idadePet, String pesoPet, String raca) {
        this.nome = nome;
        this.tipoPet = tipoPet;
        this.sexoPet = sexoPet;
        this.endereco = endereco;
        this.idadePet = idadePet;
        this.pesoPet = pesoPet;
        this.raca = raca;
        nomeTitulo = this.nome.replaceAll("\\s+", "");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
        String formattedDateTime = LocalDateTime.now().format(formatter);

        File file = new File("C:\\Users\\stuar\\IdeaProjects\\desafioCadastro\\projeto\\petsCadastrados\\" + formattedDateTime + "-" + nomeTitulo.toUpperCase() + ".txt");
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
            bw.write(idadePet + " anos");
            bw.newLine();
            bw.write(pesoPet + "kg");
            bw.newLine();
            bw.write(raca);
            bw.flush();
        } catch (IOException ex) {
            System.out.println("Não foi possivel criar o arquivo");;
        }

    }

}
