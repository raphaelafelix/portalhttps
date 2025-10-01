import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.nio.charset.*;
import java.net.InetSocketAddress;

public class Servidor{
    public static void main(String[] args) throws Exception {
        // escuta em todas as interfaces da rede
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", 8080), 0); // 0.0.0.0 signfica que qualquer um pode acessar

        // rotas fixas
        servidor.createContext("/", troca -> enviarResposta(troca, "Olá mundo"));
        servidor.createContext("/sobre", troca -> enviarResposta(troca, "<h1> Sobre </h1>"));
        servidor.createContext("/contato", troca -> enviarResposta(troca, "<h2> Contato - @wfelixaraujo  </h2>"));
        servidor.createContext("/ajuda", troca -> enviarResposta(troca, "<h2> Quer ajuda ? Contate esse número: 4002-8922 </h2>"));
        servidor.createContext("/servicos", troca -> enviarResposta(troca, "<h2> Serviços - Programação </h2>"));
        servidor.createContext("/agradecimentos", troca -> enviarResposta(troca, "<h2> Agradecimentos á Senai e professores  </h2>"));
        servidor.createContext("/index", troca -> {
            String html = """
                    <!DOCTYPE html>
                           <html lang="en">
                           <head>
                               <meta charset="UTF-8">
                               <meta name="viewport" content="width=device-width, initial-scale=1.0">
                               <title>Document</title>
                    
                               <style>
                                   h1{
                                       color:palevioletred;
                                       background-color: pink;
                    
                                   }
                                   body{
                                       background: linear-gradient(135deg, pink, pink);
                                       text-align: center;
                                   }
                                   .botao{
                                       display: inline-block;
                                       margin: 15px;
                                       padding: 20px;
                                       background-color:palevioletred;
                                       color: white;
                                       text-decoration: none;
                                       border-radius: 30px;
                                       box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
                                   }
                    
                                   .botao:hover{
                                       background-color: deeppink;
                                       box-shadow: 0 4px 10px rgba(0, 0, 0, 0.8);
                                   }
                               </style>
                           </head>
                           <body>
                               <h1> Portal da Rapha :) </h1>
                    
                               <a href="/jogos" class="botao"> Jogos </a>
                               <a href="/musicas" class="botao"> Músicas </a>
                               <a href="/series" class="botao"> Séries </a>
                    
                    
                    
                    
                           </body>
                           </html>
                    """;
                    enviarResposta(troca,html);
                });
        servidor.createContext("/jogos", troca -> {
            String html = """
                    <!DOCTYPE html>
                                   <html lang="en">
                                   <head>
                                       <meta charset="UTF-8">
                                       <meta name="viewport" content="width=device-width, initial-scale=1.0">
                                       <title>Portal da Rapha</title>
                    
                                       <style>
                                           h2{
                                               color:palevioletred;
                                               background-color: pink;
                    
                                           }
                                           body{
                                               background: linear-gradient(135deg, pink, pink);
                                               text-align: center;
                                           }
                                           .botao{
                                               display: inline-block;
                                               margin: 15px;
                                               padding: 20px;
                                               background-color:palevioletred;
                                               color: white;
                                               text-decoration: none;
                                               border-radius: 30px;
                                               box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
                                           }
                    
                                           .botao:hover{
                                               background-color: deeppink;
                                               box-shadow: 0 4px 10px rgba(0, 0, 0, 0.8);
                                           }
                                       </style>
                                   </head>
                                   <body>
                                       <h2> Melhores jogos !!  </h1>
                                       <p> - Undertale</p>
                                       <p> - Deltarune</p>
                                       <p> - Life is Strange</p>
                                       <p> - Red Dead Redemption</p>
                    
                    
                                       <a href="/musicas" class="botao"> Ver músicas </a>
                                       <a href="/series" class="botao"> Ver séries </a>
                    
                    
                    
                    
                                   </body>
                                   </html>
                    """;
            enviarResposta(troca,html);
        });
        servidor.createContext("/series", troca -> {
            String html = """
                    <!DOCTYPE html>
                                           <html lang="en">
                                           <head>
                                               <meta charset="UTF-8">
                                               <meta name="viewport" content="width=device-width, initial-scale=1.0">
                                               <title>Portal da Rapha</title>
                    
                                               <style>
                                                   h2{
                                                       color:palevioletred;
                                                       background-color: pink;
                    
                                                   }
                                                   body{
                                                       background: linear-gradient(135deg, pink, pink);
                                                       text-align: center;
                                                   }
                                                   .botao{
                                                       display: inline-block;
                                                       margin: 15px;
                                                       padding: 20px;
                                                       background-color:palevioletred;
                                                       color: white;
                                                       text-decoration: none;
                                                       border-radius: 30px;
                                                       box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
                                                   }
                    
                                                   .botao:hover{
                                                       background-color: deeppink;
                                                       box-shadow: 0 4px 10px rgba(0, 0, 0, 0.8);
                                                   }
                                               </style>
                                           </head>
                                           <body>
                                               <h2> Melhores séries :D  </h2>
                                               <p> - Modern Family s2</p>
                                               <p> - Full House</p>
                                               <p> - Derry Girls</p>
                                               <p> - Criminal Minds</p>
                    
                    
                                               <a href="/musicas" class="botao"> Ver músicas </a>
                                               <a href="/jogos" class="botao"> Ver jogos </a>
                    
                    
                    
                    
                                           </body>
                                           </html>
                    """;
            enviarResposta(troca,html);
        });
        servidor.createContext("/musicas", troca -> {
            String html = """
                    <!DOCTYPE html>
                                                   <html lang="en">
                                                   <head>
                                                       <meta charset="UTF-8">
                                                       <meta name="viewport" content="width=device-width, initial-scale=1.0">
                                                       <title>Portal da Rapha</title>
                    
                                                       <style>
                                                           h2{
                                                               color:palevioletred;
                                                               background-color: pink;
                    
                                                           }
                                                           body{
                                                               background: linear-gradient(135deg, pink, pink);
                                                               text-align: center;
                                                           }
                                                           .botao{
                                                               display: inline-block;
                                                               margin: 15px;
                                                               padding: 20px;
                                                               background-color:palevioletred;
                                                               color: white;
                                                               text-decoration: none;
                                                               border-radius: 30px;
                                                               box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
                                                           }
                    
                                                           .botao:hover{
                                                               background-color: deeppink;
                                                               box-shadow: 0 4px 10px rgba(0, 0, 0, 0.8);
                                                           }
                                                       </style>
                                                   </head>
                                                   <body>
                                                       <h2> Melhores músicas :D  </h2>
                                                       <p> * Tiny Dancer - Elton John</p>
                                                       <p> * Little Lies - Fleetwood Mac</p>
                                                       <p> * Good Riddance - Green Day</p>
                                                       <p> * Bennie and The Jets - Elton John</p>
                    
                    
                                                       <a href="/series" class="botao"> Ver séries </a>
                                                       <a href="/jogos" class="botao"> Ver jogos </a>
                    
                    
                    
                    
                                                   </body>
                                                   </html>
                    """;
            enviarResposta(troca,html);
        });



        // rotas dinamicas
        servidor.createContext("/boasvindas", troca -> {
            String consulta = troca.getRequestURI().getQuery();
            String nome = consulta.replace("nome=","");
            String resposta = "Seja bem-vindo, " + nome;
            enviarResposta(troca, resposta);
                });


        // iniciar o servidor
        servidor.start();
        // manter o servidor ativo
        while(true){
            Thread.sleep(1000);
        }
        
    }
    public static void enviarResposta(com.sun.net.httpserver.HttpExchange troca, String resposta) throws java.io.IOException {
        byte[] bytes;
        bytes = resposta.getBytes(StandardCharsets.UTF_8);

        // confirmação de que deu tudo certo
        troca.getResponseHeaders().set("Content-Type", "text/html;  charset=UTF-8");
        troca.sendResponseHeaders(200, bytes.length);


        // envio para o cliente do resultado
        try(OutputStream os= troca.getResponseBody()){
        // escreve a mensagem para o cliente
            os.write(bytes);
        }
    }
}
