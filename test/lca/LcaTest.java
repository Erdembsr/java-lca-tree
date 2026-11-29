package lca;

import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LcaTest {

    private Node root;

    @BeforeEach
    void buildTree() {
        root = GeneratorTree.getSampleTree();
    }

    @Test
    void itself() {
        Node actual = LibTree.lowestCommonAncestor(root, GeneratorTree.node1, GeneratorTree.node1);
        assertSame(GeneratorTree.node1, actual);
    }

    @Test
    void leftChildAndRightChild() {
        Node actual = LibTree.lowestCommonAncestor(root, GeneratorTree.node13, GeneratorTree.node9);
        assertSame(GeneratorTree.node7, actual);
    }

    @Test
    void ancestorAndDescendant() {
        Node actual = LibTree.lowestCommonAncestor(root, GeneratorTree.node5, GeneratorTree.node8);
        assertSame(GeneratorTree.node8, actual);
    }

    @Test
    void siblings() {
        Node actual = LibTree.lowestCommonAncestor(root, GeneratorTree.node3, GeneratorTree.node5);
        assertSame(GeneratorTree.node6, actual);
    }
}
