package br.pucpr.floodfill;

public class TreeNode {
    private Player player;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(Player player) {
        this.player = player;
    }
    public void setPlayer(Player player) {
        this.player = player;
    }

    public Player getPlayer() { return player; }
    public TreeNode getLeft() { return left; }
    public void setLeft(TreeNode left) { this.left = left; }
    public TreeNode getRight() { return right; }
    public void setRight(TreeNode right) { this.right = right; }
}