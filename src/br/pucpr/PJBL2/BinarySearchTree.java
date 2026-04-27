package br.pucpr.PJBL2;

public class BinarySearchTree {
    public Node root;

    public void insert(Player player) {
        root = insert(root, player);
    }

    private Node insert(Node current, Player player) {
        if (current == null) return new Node(player);
        if (player.getRanking() < current.getPlayer().getRanking()) {
            current.setLeft(insert(current.getLeft(), player));
        } else {
            current.setRight(insert(current.getRight(), player));
        }
        return current;
    }

    public boolean search(String nickname) {
        return search(root, nickname) != null;
    }

    private Node search(Node current, String nickname) {
        if (current == null) return null;
        if (current.getPlayer().getNickname().equalsIgnoreCase(nickname)) return current;
        Node found = search(current.getLeft(), nickname);
        if (found != null) return found;
        return search(current.getRight(), nickname);
    }

    public Player remove(String nickname) {
        Player[] removed = {null};
        root = remove(root, nickname, removed);
        return removed[0];
    }

    private Node remove(Node current, String nickname, Player[] removed) {
        if (current == null) return null;
        if (current.getPlayer().getNickname().equalsIgnoreCase(nickname)) {
            removed[0] = current.getPlayer();
            if (current.getLeft() == null) return current.getRight();
            if (current.getRight() == null) return current.getLeft();
            Player successor = findSmallest(current.getRight());
            current.setPlayer(successor);
            current.setRight(remove(current.getRight(), successor.getNickname(), new Player[]{null}));
            return current;
        }
        current.setLeft(remove(current.getLeft(), nickname, removed));
        current.setRight(remove(current.getRight(), nickname, removed));
        return current;
    }

    private Player findSmallest(Node root) {
        return root.getLeft() == null ? root.getPlayer() : findSmallest(root.getLeft());
    }

    public Node getRoot() {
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

    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(Node current) {
        if (current == null) return;
        inOrder(current.getLeft());
        System.out.print(current.getPlayer() + "  ");
        inOrder(current.getRight());
    }
}
