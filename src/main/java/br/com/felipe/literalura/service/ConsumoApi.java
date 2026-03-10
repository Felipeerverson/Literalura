package br.com.felipe.literalura.service;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.springframework.stereotype.Service;

@Service
public class ConsumoApi {

    public String obterDados(String endereco){
        try {
            URL url = new URL(endereco);
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.connect();

            InputStreamReader reader = new InputStreamReader(conexao.getInputStream());
            StringBuilder json = new StringBuilder();
            int dados;
            while((dados = reader.read()) != -1){
                json.append((char) dados);
            }
            return json.toString();
        } catch(Exception e){
            return null;
        }
    }
}