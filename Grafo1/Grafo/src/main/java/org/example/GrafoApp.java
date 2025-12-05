package org.example;

import java.util.Scanner;

public class GrafoApp { // Classe principal que contém o método main

    public static void main(String[] args) { // Método inicial do programa

        exibirCabecalho(); // Chama função para mostrar o cabeçalho

        Scanner sc = new Scanner(System.in); // Cria objeto Scanner para ler entradas

        System.out.print("→ Quantos vértices? "); // Solicita número de vértices
        int V = sc.nextInt(); // Lê quantidade de vértices

        System.out.print("→ Quantas arestas? "); // Solicita número de arestas
        int E = sc.nextInt(); // Lê quantidade de arestas

        Grafo grafo = new Grafo(V); // cria o grafo com V vértices

        System.out.println("\nDigite as arestas (ex.: 1 2):\n"); // Instrução ao usuário

        for (int i = 0; i < E; i++) { // Laço para ler todas as arestas
            System.out.print("Aresta " + (i + 1) + ": "); // Mostra qual aresta está sendo inserida
            int a = sc.nextInt(); // Lê vértice A
            int b = sc.nextInt(); // Lê vértice B

            if (a < 1 || a > V || b < 1 || b > V) { // Verifica se vértices são válidos
                System.out.println("❌ Vértices inválidos! Devem estar entre 1 e " + V); // Mensagem de erro
                i--; // repete a entrada da mesma aresta
                continue; // volta ao início do laço
            }

            grafo.adicionarAresta(a - 1, b - 1); // Adiciona a aresta ao grafo (ajustando para índice 0)
        }

        int opcao = 0; // Armazena escolha do menu
        while (opcao != 3) { // Repete o menu até escolher sair
            exibirMenu(); // Exibe o menu

            System.out.print("→ Escolha: "); // Solicita opção
            opcao = sc.nextInt(); // Lê opção inserida

            switch (opcao) { // Seleciona ação conforme opção
                case 1:
                    grafo.executarDFS(); // Executa busca em profundidade
                    break;
                case 2:
                    grafo.executarBFS(); // Executa busca em largura
                    break;
                case 3:
                    System.out.println("\nEncerrando... Obrigado por utilizar!"); // Mensagem de saída
                    break;
                default:
                    System.out.println("\n❌ Opção inválida!\n"); // Caso usuário digite número fora das opções
            }
        }

        sc.close(); // Fecha o Scanner
    }

    // ================= CABEÇALHO E MENU =====================

    static void exibirCabecalho() { // Função que exibe o cabeçalho inicial
        System.out.println("\n==================================================="); // Linha decorativa
        System.out.println("        UNIFAN - CENTRO UNIVERSITÁRIO"); // Nome da instituição
        System.out.println("              ALFREDO NASSER"); // Subtítulo
        System.out.println("==================================================="); // Linha decorativa
        System.out.println("              SISTEMA DE GRAFOS"); // Nome do sistema
        System.out.println("---------------------------------------------------\n"); // Linha decorativa
    }

    static void exibirMenu() { // Função que exibe o menu principal
        System.out.println("\n=================== MENU PRINCIPAL ==================="); // Cabeçalho do menu
        System.out.println("  1 - Executar DFS (Busca em Profundidade)"); // Opção 1
        System.out.println("  2 - Executar BFS (Busca em Largura)"); // Opção 2
        System.out.println("  3 - Sair"); // Opção de saída
        System.out.println("======================================================"); // Rodapé do menu
    }
}
