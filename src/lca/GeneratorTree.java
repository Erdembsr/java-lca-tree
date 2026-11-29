package lca;

/**
 * Generates sample binary trees for testing.
 */
public class GeneratorTree {

    public static Node root;

    public static Node node0, node1, node2, node3, node4, node5, node6, node7;
    public static Node node8, node9, node10, node11, node12, node13, node14, node15;

    /** Creates nodes 0..15. */
    public static void init() {
        node0 = new Node(0);
        node1 = new Node(1);
        node2 = new Node(2);
        node3 = new Node(3);
        node4 = new Node(4);
        node5 = new Node(5);
        node6 = new Node(6);
        node7 = new Node(7);
        node8 = new Node(8);
        node9 = new Node(9);
        node10 = new Node(10);
        node11 = new Node(11);
        node12 = new Node(12);
        node13 = new Node(13);
        node14 = new Node(14);
        node15 = new Node(15);
    }

    /**
     * <pre>
     *            7
     *         /      \
     *      13           9
     *     /  \        /  \
     *    8    11    14    15
     *   /\          /     /\
     * 12  6        4    10  2
     *    /\        /
     *   3  5      1
     * </pre>
     */
    public static Node getSampleTree() {
        init();
        root = node7;

        node7.left = node13;
        node7.right = node9;

        node13.left = node8;
        node13.right = node11;

        node9.left = node14;
        node9.right = node15;

        node8.left = node12;
        node8.right = node6;

        node14.left = node4;

        node15.left = node10;
        node15.right = node2;

        node6.left = node3;
        node6.right = node5;

        node4.left = node1;

        return root;
    }
}
