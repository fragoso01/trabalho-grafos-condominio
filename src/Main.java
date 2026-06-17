import model.Grafo;

public class Main {

    public static void main(String[] args) {

       Grafo<String> grafo = new Grafo<>();

        grafo.adicionarVertice("Casa A");
        grafo.adicionarVertice("Casa B");
        grafo.adicionarVertice("Casa C");
        grafo.adicionarVertice("Casa D");

        grafo.adicionarAresta("Casa A", "Casa B", 100);

        grafo.adicionarAresta("Casa A", "Casa C", 150);

        grafo.adicionarAresta("Casa B", "Casa D", 80);

        //grafo.imprimirGrafo();
        grafo.imprimirListaAdjacencia();
    }
}