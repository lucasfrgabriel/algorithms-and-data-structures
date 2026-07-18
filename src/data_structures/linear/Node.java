package data_structures.linear;

public class Node<T> {

    private final T item;
    private Node<T> next;

    public Node() {
        this.item = null;
        setNext(null);
    }

    public Node(T item) {
        this.item = item;
        setNext(null);
    }

    public Node(T item, Node<T> next) {
        this.item = item;
        this.next = next;
    }

    public T getItem() {
        return item;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }
}