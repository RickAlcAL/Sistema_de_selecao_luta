package roster.jogoLuta.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
//Estou avisando com o RestController para ele olhar esta classe
@RestController
//Utilizando o RequestMapping para que o link do diretorio tenha que ter /personagens para executar os GetMapping
@RequestMapping("/personagens")
public class PersonagemController {
    @GetMapping("/Todos")
    //Link do metodo de teste localhost:8080/personagens/Todos
    public StringBuilder mostrarPersonagens () {
        String linha;
        StringBuilder personagens = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("src/main/java/roster/jogoLuta/personagens_db.csv"))){

            while ((linha = br.readLine()) != null){
                personagens.append(linha).append("<br>");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
        return new StringBuilder(personagens.toString());
    }

    //Link do metodo de teste localhost:8080/personagens/categoria/lutador
    @GetMapping("/categoria/lutador")
    public StringBuilder mostrarLutador () {
        String linha;
        StringBuilder personagem = new StringBuilder();
        try (BufferedReader brL = new BufferedReader(new FileReader("src/main/java/roster/jogoLuta/personagens_corpoacorpo.csv"))){
            while ((linha = brL.readLine()) != null){
                personagem.append(linha).append("<br>");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
        return new StringBuilder(personagem.toString());
    }
    //Link do metodo de teste localhost:8080/personagens/categoria/atirador
    @GetMapping("/categoria/atirador")
    public StringBuilder mostrarAtirador () {
        String linha;
        String personagem = "";
        try (BufferedReader brA = new BufferedReader(new FileReader("src/main/java/roster/jogoLuta/personagens_distancia.csv"))){
            while ((linha = brA.readLine()) != null){
                personagem += linha + "<br>";
            }
        }catch (IOException e){
            e.printStackTrace();
        }
        return new StringBuilder(personagem);
    }
}
