package lca;

public class Node {

    int data;
    Node left;
    Node right;

    Node(int x) {
        data = x;
    }

    @Override
    public String toString() {
        return "" + data;
    }
}
