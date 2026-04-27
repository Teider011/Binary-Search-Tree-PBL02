package br.pucpr.PJBL2;

import javax.swing.*;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        executarRankingArvore();
    }

    private static void executarRankingArvore() {
        BinarySearchTree arvore = new BinarySearchTree();

        File csv = new File("jogadores.csv");
        if (csv.exists()) {
            arvore.carregarRanking("jogadores.csv");
            JOptionPane.showMessageDialog(null, "Jogadores carregados do arquivo jogadores.csv!");
        } else {
            arvore.insert(new Player("Adrian", 100));
            arvore.insert(new Player("Bot_Low", 50));
            arvore.insert(new Player("Bot_High", 150));
            arvore.insert(new Player("Extra_1", 30));
            arvore.insert(new Player("Extra_2", 170));
            JOptionPane.showMessageDialog(null, "jogadores.csv não encontrado. Dados padrão carregados.");
        }

        GraficoDaArvore grafico = new GraficoDaArvore(arvore);
        grafico.exibir();

        menuRanking(arvore, grafico);
    }

    private static void menuRanking(BinarySearchTree arvore, GraficoDaArvore grafico) {
        String[] opcoes = {"Inserir jogador", "Buscar jogador", "Remover jogador", "Exibir em ordem (inOrder)", "Sair"};

        while (true) {
            int escolha = JOptionPane.showOptionDialog(null,
                    "O que deseja fazer?",
                    "Menu - Ranking ABB",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null, opcoes, opcoes[0]);

            if (escolha == -1 || escolha == 4) break;

            switch (escolha) {
                case 0 -> inserirJogador(arvore, grafico);
                case 1 -> buscarJogador(arvore);
                case 2 -> removerJogador(arvore, grafico);
                case 3 -> {
                    arvore.inOrder();
                    JOptionPane.showMessageDialog(null, "Ordem exibida no console (inOrder).");
                }
            }
        }
    }

    private static void inserirJogador(BinarySearchTree arvore, GraficoDaArvore grafico) {
        String nickname = JOptionPane.showInputDialog(null, "Digite o nickname do jogador:", "Inserir Jogador", JOptionPane.PLAIN_MESSAGE);
        if (nickname == null || nickname.isBlank()) return;

        String rankStr = JOptionPane.showInputDialog(null, "Digite o ranking do jogador:", "Inserir Jogador", JOptionPane.PLAIN_MESSAGE);
        if (rankStr == null || rankStr.isBlank()) return;

        try {
            int ranking = Integer.parseInt(rankStr.trim());
            arvore.insert(new Player(nickname.trim(), ranking));
            grafico.repaint();
            JOptionPane.showMessageDialog(null, "Jogador '" + nickname.trim() + "' inserido com ranking " + ranking + "!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ranking inválido. Digite um número inteiro.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void buscarJogador(BinarySearchTree arvore) {
        String nickname = JOptionPane.showInputDialog(null, "Digite o nickname para buscar:", "Buscar Jogador", JOptionPane.PLAIN_MESSAGE);
        if (nickname == null || nickname.isBlank()) return;

        boolean encontrado = arvore.search(nickname.trim());
        if (encontrado) {
            JOptionPane.showMessageDialog(null, "Jogador '" + nickname.trim() + "' encontrado na árvore!", "Resultado", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Jogador '" + nickname.trim() + "' não encontrado.", "Resultado", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static void removerJogador(BinarySearchTree arvore, GraficoDaArvore grafico) {
        String nickname = JOptionPane.showInputDialog(null, "Digite o nickname para remover:", "Remover Jogador", JOptionPane.PLAIN_MESSAGE);
        if (nickname == null || nickname.isBlank()) return;

        Player removido = arvore.remove(nickname.trim());
        if (removido != null) {
            grafico.repaint();
            JOptionPane.showMessageDialog(null, "Jogador removido: " + removido, "Remoção", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Jogador '" + nickname.trim() + "' não encontrado.", "Remoção", JOptionPane.WARNING_MESSAGE);
        }
    }
}
