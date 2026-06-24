package algoritmo;

import model.Aresta;
import model.Grafo;
import model.Vertice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Kruskal<T> {

    private Map<Vertice<T>, Vertice<T>> pai = new HashMap<>();

    private Vertice<T> encontrar(Vertice<T> vertice) {
        if (pai.get(vertice) != vertice) {
            pai.put(vertice, encontrar(pai.get(vertice)));
        }

        return pai.get(vertice);
    }

    private void unir(Vertice<T> v1, Vertice<T> v2) {
        Vertice<T> raiz1 = encontrar(v1);
        Vertice<T> raiz2 = encontrar(v2);

        if (raiz1 != raiz2) {
            pai.put(raiz1, raiz2);
        }
    }

    public List<Aresta<T>> gerarArvoreMinima(Grafo<T> grafo) {

        List<Aresta<T>> resultado = new ArrayList<>();

        for (Vertice<T> vertice : grafo.getVertices()) {
            pai.put(vertice, vertice);
        }

        List<Aresta<T>> arestasOrdenadas = new ArrayList<>(grafo.getArestas());

        arestasOrdenadas.sort(Comparator.comparing(Aresta::getPeso));

        for (Aresta<T> aresta : arestasOrdenadas) {

            Vertice<T> origem = aresta.getOrigem();
            Vertice<T> destino = aresta.getDestino();

            if (encontrar(origem) != encontrar(destino)) {
                resultado.add(aresta);
                unir(origem, destino);
            }
        }

        return resultado;
    }
}