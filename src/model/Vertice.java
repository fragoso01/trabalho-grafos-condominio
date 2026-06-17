package model;

import java.util.ArrayList;
import java.util.List;

public class Vertice<T> {

    private T valor;
    private List<Aresta<T>> adjacentes;

    public Vertice(T valor) {
        this.valor = valor;
        this.adjacentes = new ArrayList<>();
    }

    public T getValor() {
        return valor;
    }

    public List<Aresta<T>> getAdjacentes() {
        return adjacentes;
    }

    public void adicionarAdjacente(Aresta<T> aresta) {
        adjacentes.add(aresta);
    }

    @Override
    public String toString() {
        return valor.toString();
    }
}