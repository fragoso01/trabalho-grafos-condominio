package util;

import model.Grafo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeitorArquivo {

    public static Grafo<String> carregarGrafo(String caminhoArquivo) {

        Grafo<String> grafo = new Grafo<>();

        try (BufferedReader leitor = new BufferedReader(new FileReader(caminhoArquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                linha = linha.trim();

                if (linha.isEmpty()) {
                    continue;
                }

                String[] partes = linha.split(";");

                if (partes[0].equalsIgnoreCase("VERTICE")) {

                    grafo.adicionarVertice(partes[1]);

                } else if (partes[0].equalsIgnoreCase("ARESTA")) {

                    String origem = partes[1];
                    String destino = partes[2];
                    float peso = Float.parseFloat(partes[3]);

                    grafo.adicionarAresta(origem, destino, peso);
                }
            }

        } catch (IOException e) {

            System.out.println("Erro ao ler arquivo: " + e.getMessage());

        }

        return grafo;
    }
}