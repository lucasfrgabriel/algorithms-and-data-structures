package data_structures.trees;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.function.Function;

import base_interfaces.Mapping;

public class BinarySearchTree<K, V> implements Mapping<K, V> {

	private TreeNode<K, V> root;
	private Comparator<K> keyComparator;
	private int size;
	private long comparisons;
	private long startTime;
	private long endTime;

	/**
	 * Initializes the tree with an optional comparator.
	 * When no comparator is provided, natural ordering is used.
	 *
	 * @param comparator the comparator used to order the keys, or {@code null} for natural order.
	 */
	@SuppressWarnings("unchecked")
	private void initialize(Comparator<K> comparator) {
		root = null;
		size = 0;

		if (comparator == null) {
			comparator = (Comparator<K>) Comparator.naturalOrder();
		}

		this.keyComparator = comparator;
	}

	/**
	 * Creates an empty binary search tree using natural ordering.
	 */
	public BinarySearchTree() {
		initialize(null);
	}

	/**
	 * Creates an empty binary search tree using the provided comparator.
	 *
	 * @param comparator the comparator used to order the keys.
	 */
	public BinarySearchTree(Comparator<K> comparator) {
		initialize(comparator);
	}

	/**
	 * Creates a new tree by copying the values from another tree and deriving
	 * new keys from each stored value.
	 *
	 * @param original the source tree.
	 * @param keyExtractor the function used to derive the new key for each value.
	 */
	public BinarySearchTree(BinarySearchTree<?, V> original, Function<V, K> keyExtractor) {
		initialize(null);
		copyTree(original.root, keyExtractor);
	}

	/**
	 * Creates a new tree by copying the values from another tree and deriving
	 * new keys from each stored value using a custom comparator.
	 *
	 * @param original the source tree.
	 * @param keyExtractor the function used to derive the new key for each value.
	 * @param comparator the comparator used to order the keys.
	 */
	public BinarySearchTree(BinarySearchTree<?, V> original, Function<V, K> keyExtractor, Comparator<K> comparator) {
		initialize(comparator);
		copyTree(original.root, keyExtractor);
	}

	/**
	 * Recursively copies the elements from the source tree using an in-order traversal.
	 *
	 * @param sourceRoot the root of the source subtree.
	 * @param keyExtractor the function that derives the new key from each value.
	 */
	private void copyTree(TreeNode<?, V> sourceRoot, Function<V, K> keyExtractor) {

		if (sourceRoot != null) {
			copyTree(sourceRoot.getLeft(), keyExtractor);

			V value = sourceRoot.getValue();
			K key = keyExtractor.apply(value);
			put(key, value);

			copyTree(sourceRoot.getRight(), keyExtractor);
		}
	}

	/**
	 * Returns whether the tree is empty.
	 *
	 * @return {@code true} when the tree has no nodes, otherwise {@code false}.
	 */
	public boolean isEmpty() {
		return root == null;
	}

	/**
	 * Searches for the value associated with the given key.
	 *
	 * @param key the key to search for.
	 * @return the value associated with the key.
	 */
	@Override
	public V get(K key) {
		comparisons = 0;
		startTime = System.nanoTime();

		V foundValue = search(root, key);

		endTime = System.nanoTime();
		return foundValue;
	}

	private V search(TreeNode<K, V> currentRoot, K key) {
		int comparison;

		if (currentRoot == null) {
			throw new NoSuchElementException("Item not found in the tree.");
		}

		comparison = keyComparator.compare(key, currentRoot.getKey());
		comparisons++;

		if (comparison == 0) {
			return currentRoot.getValue();
		}

		if (comparison < 0) {
			return search(currentRoot.getLeft(), key);
		}

		return search(currentRoot.getRight(), key);
	}

	/**
	 * Inserts a key-value pair into the tree.
	 *
	 * @param key the key associated with the value.
	 * @param value the value to insert.
	 * @return the updated tree size.
	 */
	@Override
	public int put(K key, V value) {
		root = insert(root, key, value);
		return size;
	}

	/**
	 * Inserts a key-value pair into a subtree.
	 *
	 * @param currentRoot the root of the subtree.
	 * @param key the key to insert.
	 * @param value the value to insert.
	 * @return the updated subtree root.
	 */
	protected TreeNode<K, V> insert(TreeNode<K, V> currentRoot, K key, V value) {
		int comparison;

		if (currentRoot == null) {
			currentRoot = new TreeNode<>(key, value);
			size++;
		} else {
			comparison = keyComparator.compare(key, currentRoot.getKey());

			if (comparison < 0) {
			currentRoot.setLeft(insert(currentRoot.getLeft(), key, value));
			} else if (comparison > 0) {
			currentRoot.setRight(insert(currentRoot.getRight(), key, value));
			} else {
				throw new IllegalArgumentException("An item with the same key already exists.");
			}
		}

		return currentRoot;
	}

	@Override
	public String toString() {
		return traverse();
	}

	@Override
	public String traverse() {
		return inOrderTraversal();
	}

	/**
	 * Returns an in-order traversal of the tree.
	 *
	 * @return the in-order traversal as a string.
	 */
	public String inOrderTraversal() {
		if (isEmpty()) {
			throw new IllegalStateException("The tree is empty.");
		}

		return inOrderTraversal(root);
	}

	private String inOrderTraversal(TreeNode<K, V> currentRoot) {
		if (currentRoot != null) {
			StringBuilder result = new StringBuilder();
			result.append(inOrderTraversal(currentRoot.getLeft()));
			result.append(currentRoot.getValue()).append(' ');
			result.append(inOrderTraversal(currentRoot.getRight()));
			return result.toString();
		}

		return "";
	}

	/**
	 * Removes the value associated with the given key.
	 *
	 * @param key the key to remove.
	 * @return the removed value.
	 */
	@Override
	public V remove(K key) {
		V removedValue = get(key);

		root = remove(root, key);
		size--;
		return removedValue;
	}

	/**
	 * Removes a key from a subtree.
	 *
	 * @param currentRoot the root of the subtree.
	 * @param key the key to remove.
	 * @return the updated subtree root.
	 */
	protected TreeNode<K, V> remove(TreeNode<K, V> currentRoot, K key) {
		int comparison;

		if (currentRoot == null) {
			throw new NoSuchElementException("Item not found in the tree.");
		}

		comparison = keyComparator.compare(key, currentRoot.getKey());

		if (comparison == 0) {
			if (currentRoot.getRight() == null) {
				currentRoot = currentRoot.getLeft();
			} else if (currentRoot.getLeft() == null) {
				currentRoot = currentRoot.getRight();
			} else {
				currentRoot.setLeft(removePredecessor(currentRoot, currentRoot.getLeft()));
			}
		} else if (comparison < 0) {
			currentRoot.setLeft(remove(currentRoot.getLeft(), key));
		} else {
			currentRoot.setRight(remove(currentRoot.getRight(), key));
		}

		return currentRoot;
	}

	/**
	 * Finds and removes the in-order predecessor of a node.
	 *
	 * @param nodeToReplace the node that will receive the predecessor's key and value.
	 * @param currentRoot the root of the subtree where the predecessor will be found.
	 * @return the updated subtree root after removing the predecessor.
	 */
	protected TreeNode<K, V> removePredecessor(TreeNode<K, V> nodeToReplace, TreeNode<K, V> currentRoot) {
		if (currentRoot.getRight() != null) {
			currentRoot.setRight(removePredecessor(nodeToReplace, currentRoot.getRight()));
		} else {
			nodeToReplace.setKey(currentRoot.getKey());
			nodeToReplace.setValue(currentRoot.getValue());
			currentRoot = currentRoot.getLeft();
		}

		return currentRoot;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public long getComparisons() {
		return comparisons;
	}

	@Override
	public double getExecutionTime() {
		return (endTime - startTime) / 1_000_000.0;
	}
}
