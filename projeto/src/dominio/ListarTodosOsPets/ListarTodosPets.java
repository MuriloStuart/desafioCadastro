package dominio.ListarTodosOsPets;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ListarTodosPets {
    String dir = "C:\\Users\\stuar\\IdeaProjects\\desafioCadastro\\projeto\\petsCadastrados";
    File file = new File(dir);
    private ArrayList<String> lista = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void listarTodosPets() {
        for (String arq : file.list()) {
            if (arq.endsWith(".txt")) {
                try {
                    imprimirTodosPets(dir + "\\" + arq);
                } catch (Exception ex) {
                    System.out.println("Não existe arquivo criado.");
                }
            }
        }
        System.out.println("Aperte enter para voltar ao menu inicial");
        scanner.nextLine();

    }

    private void imprimirTodosPets(String dir) throws IOException {
        String str2;
        BufferedReader br2 = new BufferedReader(new FileReader(new File(dir)));
        lista.add(dir);
        System.out.print(lista.indexOf(dir) + 1 + ". ");
        while ((str2 = br2.readLine()) != null) {
            System.out.print(str2 + " - ");
        }
        System.out.println("");
        br2.close();
    }

}
