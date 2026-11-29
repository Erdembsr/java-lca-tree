package lca;

public class LcaDemo {

    public static void main(String[] args) {
        Node root = GeneratorTree.getSampleTree();

        check(root, GeneratorTree.node1, GeneratorTree.node2, GeneratorTree.node9);
        check(root, GeneratorTree.node5, GeneratorTree.node2, GeneratorTree.node7);
        check(root, GeneratorTree.node3, GeneratorTree.node5, GeneratorTree.node6);
    }

    static void check(Node root, Node a, Node b, Node expected) {
        Node lca = LibTree.lowestCommonAncestor(root, a, b);
        System.out.println("expected=" + expected + ", lca(" + a + ", " + b + ")=" + lca);
    }
}
