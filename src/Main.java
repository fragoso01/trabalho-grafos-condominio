import algoritmo.Kruskal;
import model.Aresta;
import model.Grafo;
import util.LeitorArquivo;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Grafo<String> grafo = LeitorArquivo.carregarGrafo("Condominio.txt");

        System.out.println("\nGrafo carregado automaticamente a partir do arquivo Condominio.txt.");

        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE REDE DO CONDOMÍNIO =====");
            System.out.println("1 - Mostrar lista de adjacência");
            System.out.println("2 - Fazer caminhamento em largura");
            System.out.println("3 - Calcular menor custo com Kruskal");
            System.out.println("4 - Adicionar residência");
            System.out.println("5 - Adicionar conexão");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    grafo.imprimirListaAdjacencia();
                    break;

                case 2:

                    System.out.print("Digite a residência inicial: ");
                    String residenciaInicial = scanner.nextLine();

                    grafo.caminhamentoEmLargura(residenciaInicial);

                    break;

                case 3:

                    Kruskal<String> kruskal = new Kruskal<>();

                    List<Aresta<String>> arvoreMinima =
                            kruskal.gerarArvoreMinima(grafo);

                    float custoTotal = 0;

                    System.out.println("\n===== CONEXÕES ESCOLHIDAS PELO KRUSKAL =====");

                    for (Aresta<String> aresta : arvoreMinima) {
                        System.out.println(aresta);
                        custoTotal += aresta.getPeso();
                    }

                    System.out.println("\nCusto total mínimo: " + custoTotal);

                    break;

                case 4:

                    System.out.print("Digite o nome da residência: ");
                    String novaResidencia = scanner.nextLine();

                    if (grafo.adicionarVertice(novaResidencia)) {
                        System.out.println("Residência adicionada com sucesso.");
                    } else {
                        System.out.println("Essa residência já existe.");
                    }

                    break;

                case 5:

                    System.out.print("Digite a residência de origem: ");
                    String origem = scanner.nextLine();

                    System.out.print("Digite a residência de destino: ");
                    String destino = scanner.nextLine();

                    System.out.print("Digite o custo da conexão: ");
                    float custo = scanner.nextFloat();
                    scanner.nextLine();

                    try {

                        if (grafo.adicionarAresta(origem, destino, custo)) {
                            System.out.println("Conexão adicionada com sucesso.");
                        } else {
                            System.out.println("Essa conexão já existe.");
                        }

                    } catch (IllegalArgumentException e) {

                        System.out.println("Erro: " + e.getMessage());

                    }

                    break;

                case 0:

                    System.out.println("Encerrando o sistema...");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}