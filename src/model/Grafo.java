package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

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

    public boolean adicionarVertice(T valor) {
        if (buscarVertice(valor) != null) {
            return false;
        }

        vertices.add(new Vertice<>(valor));
        return true;
    }

    public Vertice<T> buscarVertice(T valor) {
        for (Vertice<T> vertice : vertices) {
            if (vertice.getValor().equals(valor)) {
                return vertice;
            }
        }

        return null;
    }

    public boolean existeAresta(T origemValor, T destinoValor) {
        for (Aresta<T> aresta : arestas) {
            boolean mesmaDirecao =
                    aresta.getOrigem().getValor().equals(origemValor)
                            && aresta.getDestino().getValor().equals(destinoValor);

            boolean direcaoContraria =
                    aresta.getOrigem().getValor().equals(destinoValor)
                            && aresta.getDestino().getValor().equals(origemValor);

            if (mesmaDirecao || direcaoContraria) {
                return true;
            }
        }

        return false;
    }

    public boolean adicionarAresta(T origemValor, T destinoValor, float peso) {
        Vertice<T> origem = buscarVertice(origemValor);
        Vertice<T> destino = buscarVertice(destinoValor);

        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Origem ou destino inexistente.");
        }

        if (origemValor.equals(destinoValor)) {
            throw new IllegalArgumentException("Não é permitido conectar uma residência a ela mesma.");
        }

        if (existeAresta(origemValor, destinoValor)) {
            return false;
        }

        Aresta<T> aresta = new Aresta<>(origem, destino, peso);

        arestas.add(aresta);

        origem.adicionarAdjacente(aresta);
        destino.adicionarAdjacente(aresta);

        return true;
    }

    public void imprimirGrafo() {
        System.out.println("\nARESTAS:");

        for (Aresta<T> aresta : arestas) {
            System.out.println(aresta);
        }
    }

    public void imprimirListaAdjacencia() {
        System.out.println("\n===== LISTA DE ADJACÊNCIA =====");

        for (Vertice<T> vertice : vertices) {
            System.out.print(vertice.getValor() + " -> ");

            for (Aresta<T> aresta : vertice.getAdjacentes()) {
                Vertice<T> vizinho;

                if (aresta.getOrigem().equals(vertice)) {
                    vizinho = aresta.getDestino();
                } else {
                    vizinho = aresta.getOrigem();
                }

                System.out.print(vizinho.getValor() + "(" + aresta.getPeso() + ") ");
            }

            System.out.println();
        }
    }

    public void caminhamentoEmLargura(T valorInicial) {
        Vertice<T> inicial = buscarVertice(valorInicial);

        if (inicial == null) {
            System.out.println("Vértice inicial não encontrado.");
            return;
        }

        Set<Vertice<T>> visitados = new HashSet<>();
        Queue<Vertice<T>> fila = new LinkedList<>();

        visitados.add(inicial);
        fila.add(inicial);

        System.out.println("\n===== CAMINHAMENTO EM LARGURA =====");

        while (!fila.isEmpty()) {
            Vertice<T> atual = fila.poll();

            System.out.println(atual.getValor());

            for (Aresta<T> aresta : atual.getAdjacentes()) {
                Vertice<T> vizinho;

                if (aresta.getOrigem().equals(atual)) {
                    vizinho = aresta.getDestino();
                } else {
                    vizinho = aresta.getOrigem();
                }

                if (!visitados.contains(vizinho)) {
                    visitados.add(vizinho);
                    fila.add(vizinho);
                }
            }
        }
    }
}