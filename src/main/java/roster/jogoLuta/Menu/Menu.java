package roster.jogoLuta.Menu;


import roster.jogoLuta.Personagem.Atirador;
import roster.jogoLuta.Personagem.LutadorCorpoACorpo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Menu {

    public void menuInterface() {
        //Lista que vai receber os valores do arquivo
        List<LutadorCorpoACorpo> coisaBoa = new ArrayList<>();
        List<Atirador> coisaRuim = new ArrayList<>();
        //Instanciando 3 Buffer dentro de 1 try para fazer 1 para todos
        try (BufferedReader br = new BufferedReader(new FileReader("src/main/java/roster/jogoLuta/personagens_db.csv"));
             BufferedWriter brL = new BufferedWriter(new FileWriter("src/main/java/roster/jogoLuta/personagens_corpoacorpo.csv"));
             BufferedWriter brA = new BufferedWriter(new FileWriter("src/main/java/roster/jogoLuta/personagens_distancia.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                //Separando a linha por ;
                String[] dados = line.split(";");
                //Pegando o dado everificando se ele ta vazio
                String passador = dados[2].trim();
                //Passando o numero em string para inteiro
                Integer numero = Integer.parseInt(passador);

                if (line.charAt(0) == 'L') {
                    brL.write(line);
                    brL.newLine();
                    coisaBoa.add(new LutadorCorpoACorpo(dados[1], numero, dados[3]));
                } else if (line.charAt(0) == 'A') {
                    brA.write(line);
                    brA.newLine();
                    coisaRuim.add(new Atirador(dados[1], numero, dados[3]));
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Lutadores");
        for (LutadorCorpoACorpo corpo : coisaBoa) {
            System.out.println(corpo);
        }
        System.out.println("Atiradores");
        for (Atirador carry : coisaRuim) {
            System.out.println(carry);
        }
    }
}
