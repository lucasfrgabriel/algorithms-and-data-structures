package data_structures.trees;

public class TreeNode<K, V> {

    private K key;
    private V value;

    private TreeNode<K, V> left;
    private TreeNode<K, V> right;

    private int height;

    public TreeNode(K key, V value) {
        setKey(key);
        setValue(value);
        setLeft(null);
        setRight(null);
        height = 0;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public TreeNode<K, V> getLeft() {
        return left;
    }

    public void setLeft(TreeNode<K, V> left) {
        this.left = left;
    }

    public TreeNode<K, V> getRight() {
        return right;
    }

    public void setRight(TreeNode<K, V> right) {
        this.right = right;
    }

    private int getNodeHeight(TreeNode<K, V> node) {

        if (node != null) {
            return node.getHeight();
        }

        return -1;
    }

    public int getHeight() {
        return height;
    }

    public void updateHeight() {

        int leftHeight = getNodeHeight(left);
        int rightHeight = getNodeHeight(right);

        height = Math.max(leftHeight, rightHeight) + 1;
    }

    public int getBalanceFactor() {

        int leftHeight = getNodeHeight(left);
        int rightHeight = getNodeHeight(right);

        return leftHeight - rightHeight;
    }
}