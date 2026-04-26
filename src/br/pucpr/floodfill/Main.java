package br.pucpr.floodfill;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            String[] trabalhos = {"Flood Fill (Labirinto)", "Ranking (Árvore ABB)"};
            int projeto = JOptionPane.showOptionDialog(null,
                    "Qual projeto deseja executar?",
                    "PUCPR - Seleção de Trabalho",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null, trabalhos, trabalhos[0]);

            if (projeto == 0) {
                executarFloodFill();
            } else if (projeto == 1) {
                executarRankingArvore();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void executarFloodFill() throws Exception {
        File arquivoOriginal = new File("labirinto.png");
        if (!arquivoOriginal.exists()) {
            JOptionPane.showMessageDialog(null, "Arquivo 'labirinto.png' não encontrado!");
            return;
        }

        BufferedImage imagemOriginal = ImageIO.read(arquivoOriginal);
        JFrame janela = new JFrame("Visualizador Flood Fill - PUCPR");
        JLabel labelImagem = new JLabel(new ImageIcon(imagemOriginal));
        janela.add(labelImagem);
        janela.pack();
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        FloodFillManager gerenciador = new FloodFillManager(imagemOriginal, labelImagem);

        String[] opcoes = {"Pilha (Stack)", "Fila (Queue)"};
        int escolha = JOptionPane.showOptionDialog(null, "Qual estrutura utilizar?", "Configuração",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

        if (escolha == -1) return;

        new Thread(() -> {
            try {
                if (escolha == 0) gerenciador.preencherComPilha(50, 5, 0xFFFFFF00);
                else gerenciador.preencherComFila(50, 5, 0xFFFFFF00);
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private static void executarRankingArvore() {
        BinarySearchTree arvore = new BinarySearchTree();

        File csv = new File("jogadores.csv");
        if (csv.exists()) {
            arvore.carregarRanking("jogadores.csv");
        } else {
            arvore.insert(new Player("Adrian", 100));
            arvore.insert(new Player("Bot_Low", 50));
            arvore.insert(new Player("Bot_High", 150));
            arvore.insert(new Player("Extra_1", 30));
            arvore.insert(new Player("Extra_2", 170));
        }

        ArvoreVisualizador visualizador = new ArvoreVisualizador(arvore);
        visualizador.exibir();
    }
}