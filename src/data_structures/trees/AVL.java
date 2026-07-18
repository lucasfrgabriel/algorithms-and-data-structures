package data_structures.trees;

import java.util.Comparator;
import java.util.function.Function;

public class AVL<K, V> extends BinarySearchTree<K, V> {

    /**
     * Creates an empty AVL tree using the natural ordering of the keys.
     */
    public AVL() {
        super();
    }

    /**
     * Creates an empty AVL tree using the provided comparator.
     *
     * @param comparator comparator used to order the keys.
     */
    public AVL(Comparator<K> comparator) {
        super(comparator);
    }

    /**
     * Creates an AVL tree from another binary search tree using a new key extractor.
     *
     * @param original original binary search tree.
     * @param keyExtractor function used to extract the new key.
     * @param comparator comparator used to order the keys.
     */
    public AVL(BinarySearchTree<?, V> original, Function<V, K> keyExtractor, Comparator<K> comparator) {
        super(original, keyExtractor, comparator);
    }

    /**
     * Inserts a node and rebalances the tree.
     */
    @Override
    protected TreeNode<K, V> insert(TreeNode<K, V> root, K key, V value) {
        return balance(super.insert(root, key, value));
    }

    /**
     * Removes the predecessor node and rebalances the tree.
     */
    @Override
    protected TreeNode<K, V> removePredecessor(TreeNode<K, V> nodeToRemove, TreeNode<K, V> root) {
        return balance(super.removePredecessor(nodeToRemove, root));
    }

    /**
     * Removes a node and rebalances the tree.
     */
    @Override
    protected TreeNode<K, V> remove(TreeNode<K, V> root, K key) {
        return balance(super.remove(root, key));
    }

    /**
     * Balances the subtree rooted at the given node.
     */
    private TreeNode<K, V> balance(TreeNode<K, V> root) {

        if (root != null) {

            int balanceFactor = root.getBalanceFactor();

            if (balanceFactor == 2) {
                // Left-heavy subtree.
                int childBalanceFactor = root.getLeft().getBalanceFactor();

                if (childBalanceFactor == -1) {
                    // Double rotation (Left-Right).
                    root.setLeft(rotateLeft(root.getLeft()));
                }

                // Single right rotation.
                root = rotateRight(root);

            } else if (balanceFactor == -2) {
                // Right-heavy subtree.
                int childBalanceFactor = root.getRight().getBalanceFactor();

                if (childBalanceFactor == 1) {
                    // Double rotation (Right-Left).
                    root.setRight(rotateRight(root.getRight()));
                }

                // Single left rotation.
                root = rotateLeft(root);

            } else {
                root.updateHeight();
            }
        }

        return root;
    }

    /**
     * Performs a right rotation.
     */
    private TreeNode<K, V> rotateRight(TreeNode<K, V> node) {

        TreeNode<K, V> leftChild = node.getLeft();
        TreeNode<K, V> leftRightChild = leftChild.getRight();

        node.setLeft(leftRightChild);
        leftChild.setRight(node);

        node.updateHeight();
        leftChild.updateHeight();

        return leftChild;
    }

    /**
     * Performs a left rotation.
     */
    private TreeNode<K, V> rotateLeft(TreeNode<K, V> node) {

        TreeNode<K, V> rightChild = node.getRight();
        TreeNode<K, V> rightLeftChild = rightChild.getLeft();

        node.setRight(rightLeftChild);
        rightChild.setLeft(node);

        node.updateHeight();
        rightChild.updateHeight();

        return rightChild;
    }
}