package model;

import java.util.ArrayList;
import java.util.List;

public class Grafo<T> {

    private List<Vertice<T>> vertices;
    private List<Aresta<T>> arestas;

    public Grafo() {

        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
    }

    public List<Vertice<T>> getVertices() {
        return vertices;
    }

    public List<Aresta<T>> getArestas() {
        return arestas;
    }

    public void adicionarVertice(T valor) {

    if(buscarVertice(valor) != null) {
        return;
    }

    vertices.add(new Vertice<>(valor));
}

    
public Vertice<T> buscarVertice(T valor) {

    for(Vertice<T> vertice : vertices) {

        if(vertice.getValor().equals(valor)) {
            return vertice;
        }
    }

    return null;
}
public void adicionarAresta(
        T origemValor,
        T destinoValor,
        float peso) {

    Vertice<T> origem =
            buscarVertice(origemValor);

    Vertice<T> destino =
            buscarVertice(destinoValor);

    if(origem == null || destino == null) {

        throw new IllegalArgumentException(
                "Origem ou destino inexistente.");
    }

    Aresta<T> aresta =
            new Aresta<>(
                    origem,
                    destino,
                    peso
            );

    arestas.add(aresta);

    // Lista de adjacência
    origem.adicionarAdjacente(aresta);
    destino.adicionarAdjacente(aresta);
}
public void imprimirGrafo() {

    System.out.println("\nARESTAS:");

    for(Aresta<T> aresta : arestas) {

        System.out.println(aresta);
    }
}

public void imprimirListaAdjacencia() {

    for (Vertice<T> vertice : vertices) {

        System.out.print(
                vertice.getValor() + " -> "
        );

        for (Aresta<T> aresta :
                vertice.getAdjacentes()) {

            Vertice<T> vizinho;

            if (aresta.getOrigem().equals(vertice)) {

                vizinho = aresta.getDestino();

            } else {

                vizinho = aresta.getOrigem();
            }

            System.out.print(
                    vizinho.getValor()
                            + "("
                            + aresta.getPeso()
                            + ") "
            );
        }

        System.out.println();
    }
}
}