package lca;

/**
 * Binary tree utilities.
 */
public class LibTree {

    /**
     * Finds the Lowest Common Ancestor (LCA) of nodes {@code p} and {@code q}
     * in the binary tree rooted at {@code root}.
     *
     * @param root the root of the binary tree; may be {@code null}
     * @param p    the first target node; must exist in the tree
     * @param q    the second target node; must exist in the tree
     * @return the LCA node, or {@code null} if the tree is empty
     */
    public static Node lowestCommonAncestor(Node root, Node p, Node q) {

        if (root == null || root == p || root == q) {
            return root;
        }

        Node left = lowestCommonAncestor(root.left, p, q);
        Node right = lowestCommonAncestor(root.right, p, q);

        // p and q were found in different subtrees, so root is the LCA
        if (left != null && right != null) {
            return root;
        }

        // otherwise both are on the same side
        return (left != null) ? left : right;
    }
}
