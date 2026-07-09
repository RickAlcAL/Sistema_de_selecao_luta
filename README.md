# API de Roster de jogo de Luta


### Sistema feito de maneira didatica e estudantil, o sistema apresentado e uma refatoração do sistema de jogo de luta

## 1 - Execução

* Compile e execute a classe`src/main/java/roster/jogoLuta/JogoLutaApplication.java` para iniciar o Spring Boot
* Após isto você também pode executar a classe `src/main/java/roster/jogoLuta/Main/Main.java`
>>OBSERVAÇÃO: O terminal irá aparecer a mesma cois que no site, apenas será compilado de uma vez só


## 2 - Leitura dos Personagens

* A leitura dos personagens geral está em `src/main/java/roster/jogoLuta/personagens_db.csv`, onde todos os personagens de encontram
* Leitura dos personagens A (Atiradores) `src/main/java/roster/jogoLuta/personagens_distancia.csv`
* Leitura dos personagens B (Lutadores) `src/main/java/roster/jogoLuta/personagens_corpoacorpo.csv`
>>>OBSERVAÇÃO: Caso queira adicionar novo personagens você pode colocar diretamente no arquivo de acordo com a formatação desejada com o ";"


## 3 - Compilação em JSON

* Foi utilizado a ferramente POSTMAN de teste de API's caso queira fazer o teste diretamente por ela você consegue segue o passo a passo:

### 1 - Site
* Acesse o site abaixo https://www.google.com/url?sa=t&source=web&rct=j&opi=89978449&url=https://www.postman.com/&ved=2ahUKEwjfkKy0jcaVAxWJDbkGHXJSM6wQFnoECA0QAQ&usg=AOvVaw05sjAjE_hbftSn2Ii8YG6N

### 2 - Crie sua conta
* Após acessar o link, crie sua conta no Postman , após efetuar o cadastro entra na pagina inicial do site

### 3 - Acessar a área de teste
* Para acessra a área de teste, é preciso estár logado, após isto vá em WORKSPACE e selecione a opção GET e coloque os links abaixo para teste

* Caso queira ver todos os personagens: `localhost:8080/personagens/Todos`
* Caso queira ver os personagens apenas lutadores: `localhost:8080/personagens/categoria/lutador`
* Caso queira ver os personagens apenas Atiradores: `localhost:8080/personagens/categoria/atirador`