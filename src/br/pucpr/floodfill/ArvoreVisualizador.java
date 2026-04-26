package br.pucpr.floodfill;

import javax.swing.*;
import java.awt.*;

public class ArvoreVisualizador extends JPanel {
    private BinarySearchTree arvore;
    private final int RAIO = 20;
    private final int ESPACAMENTO_V = 50;

    public ArvoreVisualizador(BinarySearchTree arvore) {
        this.arvore = arvore;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (arvore.root != null) {
            desenharNo(g, arvore.root, getWidth() / 2, 30, getWidth() / 4);
        }
    }

    private void desenharNo(Graphics g, TreeNode no, int x, int y, int offsetH) {
        g.setColor(Color.BLACK);
        if (no.getLeft() != null) {
            g.drawLine(x, y, x - offsetH, y + ESPACAMENTO_V);
            desenharNo(g, no.getLeft(), x - offsetH, y + ESPACAMENTO_V, offsetH / 2);
        }
        if (no.getRight() != null) {
            g.drawLine(x, y, x + offsetH, y + ESPACAMENTO_V);
            desenharNo(g, no.getRight(), x + offsetH, y + ESPACAMENTO_V, offsetH / 2);
        }

        g.setColor(new Color(100, 149, 237));
        g.fillOval(x - RAIO, y - RAIO, RAIO * 2, RAIO * 2);
        g.setColor(Color.BLACK);
        g.drawOval(x - RAIO, y - RAIO, RAIO * 2, RAIO * 2);

        g.setFont(new Font("Arial", Font.BOLD, 10));
        String texto = no.getPlayer().getNickname();
        int larguraTexto = g.getFontMetrics().stringWidth(texto);
        g.drawString(texto, x - (larguraTexto / 2), y + 5);

    }

    public void exibir() {
        JFrame frame = new JFrame("Visualização da Árvore de Ranking - PUCPR");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(this);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}