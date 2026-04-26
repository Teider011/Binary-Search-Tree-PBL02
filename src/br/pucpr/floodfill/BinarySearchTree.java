package br.pucpr.floodfill;

public class BinarySearchTree {
    public TreeNode root;

    public void insert(Player player) {
        root = insertRecursive(root, player);
    }

    private TreeNode insertRecursive(TreeNode current, Player player) {
        if (current == null) return new TreeNode(player);
        if (player.getRanking() < current.getPlayer().getRanking()) {
            current.setLeft(insertRecursive(current.getLeft(), player));
        } else {
            current.setRight(insertRecursive(current.getRight(), player));
        }
        return current;
    }

    public TreeNode getRoot() {
        return root;
    }

    public void carregarRanking(String nomeArquivo) {
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(nomeArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length == 2) {
                    String nick = partes[0].trim();
                    int rank = Integer.parseInt(partes[1].trim());
                    this.insert(new Player(nick, rank));
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar CSV: " + e.getMessage());
        }
    }

    public void remove(String nickname) {
        root = removeRecursive(root, nickname);
    }

    private TreeNode removeRecursive(TreeNode current, String nickname) {
        if (current == null) return null;
        if (current.getPlayer().getNickname().equalsIgnoreCase(nickname)) {
            if (current.getLeft() == null) return current.getRight();
            if (current.getRight() == null) return current.getLeft();
            Player smallestValue = findSmallest(current.getRight());
            current.setPlayer(smallestValue);
            current.setRight(removeRecursive(current.getRight(), smallestValue.getNickname()));
            return current;
        }
        current.setLeft(removeRecursive(current.getLeft(), nickname));
        current.setRight(removeRecursive(current.getRight(), nickname));
        return current;
    }

    private Player findSmallest(TreeNode root) {
        return root.getLeft() == null ? root.getPlayer() : findSmallest(root.getLeft());
    }

    public boolean search(String nickname) {
        return searchRecursive(root, nickname);
    }

    private boolean searchRecursive(TreeNode current, String nickname) {
        if (current == null) return false;
        if (current.getPlayer().getNickname().equalsIgnoreCase(nickname)) return true;
        return searchRecursive(current.getLeft(), nickname) || searchRecursive(current.getRight(), nickname);
    }
}