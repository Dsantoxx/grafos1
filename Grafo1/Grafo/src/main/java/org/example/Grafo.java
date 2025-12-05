package org.example;

import java.util.*;

public class Grafo { // Classe que representa um grafo

    private ArrayList<ArrayList<Integer>> grafo; // Lista de adjacências
    private int inicio = -1; // Armazena o primeiro vértice adicionado
    private int V; // Quantidade de vértices

    public Grafo(int V) { // Construtor do grafo
        this.V = V; // Salva quantidade de vértices
        grafo = new ArrayList<>(); // Cria lista principal

        for (int i = 0; i < V; i++) { // Cria listas internas para cada vértice
            grafo.add(new ArrayList<>()); // Lista de adjacência do vértice i
        }
    }

    public void adicionarAresta(int a, int b) { // Adiciona aresta entre dois vértices

        if (inicio == -1) inicio = a; // Define o vértice inicial na primeira aresta

        grafo.get(a).add(b); // Adiciona b na lista de a
        grafo.get(b).add(a); // Adiciona a na lista de b (grafo não-direcionado)
    }

    // ================= DFS =====================

    public void executarDFS() { // Inicia o processo de DFS
        boolean[] visitado = new boolean[V]; // Vetor de visitados
        ArrayList<Integer> caminho = new ArrayList<>(); // Armazena ordem de visita

        System.out.println("\n======================= DFS =========================");
        System.out.println("→ Vértice inicial: " + inicio + "\n");

        dfs(inicio, visitado, caminho); // Executa DFS a partir do início

        System.out.println("\nCaminho percorrido (DFS):");
        imprimirCaminho(caminho); // Imprime ordem percorrida

        verificarConexo(visitado); // Verifica se o grafo é conexo
        System.out.println("======================================================");
    }

    private void dfs(int v, boolean[] visitado, ArrayList<Integer> caminho) { // Função recursiva DFS
        visitado[v] = true; // Marca como visitado
        caminho.add(v); // Salva no caminho

        System.out.println("   • Visitando: " + v); // Exibe visita

        for (int viz : grafo.get(v)) { // Percorre vizinhos
            if (!visitado[viz]) { // Só visita se ainda não visitado
                dfs(viz, visitado, caminho); // Chamada recursiva
            }
        }
    }

    // ================= BFS =====================

    public void executarBFS() { // Inicia BFS
        boolean[] visitado = new boolean[V]; // Vetor de visitados
        ArrayList<Integer> caminho = new ArrayList<>(); // Caminho percorrido
        Queue<Integer> fila = new LinkedList<>(); // Fila para BFS

        System.out.println("\n======================= BFS =========================");
        System.out.println("→ Vértice inicial: " + inicio + "\n");

        fila.add(inicio); // Adiciona o primeiro vértice na fila
        visitado[inicio] = true; // Marca como visitado

        while (!fila.isEmpty()) { // Enquanto houver elementos
            int atual = fila.poll(); // Remove da fila
            caminho.add(atual); // Adiciona ao caminho

            System.out.println("   • Removido da fila: " + atual);

            for (int viz : grafo.get(atual)) { // Percorre vizinhos
                if (!visitado[viz]) { // Se não foi visitado
                    visitado[viz] = true; // Marca como visitado
                    fila.add(viz); // Adiciona à fila
                    System.out.println("     → Visitando: " + viz);
                }
            }
        }

        System.out.println("\nCaminho percorrido (BFS):");
        imprimirCaminho(caminho); // Imprime resultado

        verificarConexo(visitado); // Mostra se o grafo é conexo
        System.out.println("======================================================");
    }

    // ============= Funções auxiliares ====================

    private void imprimirCaminho(ArrayList<Integer> caminho) { // Imprime lista com seta entre vértices
        System.out.print("   ");
        for (int i = 0; i < caminho.size(); i++) {
            if (i > 0) System.out.print(" → ");
            System.out.print(caminho.get(i));
        }
        System.out.println("\n");
    }

    private void verificarConexo(boolean[] visitado) { // Verifica se todos os vértices foram visitados
        boolean conexo = true;

        for (boolean v : visitado) { // Se algum vértice não foi visitado → não é conexo
            if (!v) conexo = false;
        }

        if (conexo) {
            System.out.println("✔ RESULTADO: O grafo É conexo.");
        } else {
            System.out.println("✘ RESULTADO: O grafo NÃO é conexo.");
            System.out.print("→ Vértices não visitados: ");
            for (int i = 0; i < visitado.length; i++) {
                if (!visitado[i]) System.out.print(i + " "); // Lista vértices não alcançados
            }
            System.out.println();
        }
    }
}

