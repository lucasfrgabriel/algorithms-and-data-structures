package data_structures.linear;

public class DoublyNode<T> {

    private final T item;
    private DoublyNode<T> previous;
    private DoublyNode<T> next;

    public DoublyNode() {
        this.item = null;
        setPrevious(null);
        setNext(null);
    }

    public DoublyNode(T item) {
        this.item = item;
        setPrevious(null);
        setNext(null);
    }

    public DoublyNode(T item, DoublyNode<T> previous, DoublyNode<T> next) {
        this.item = item;
        this.previous = previous;
        this.next = next;
    }

    public T getItem() {
        return item;
    }

    public DoublyNode<T> getPrevious() {
        return previous;
    }

    public void setPrevious(DoublyNode<T> previous) {
        this.previous = previous;
    }

    public DoublyNode<T> getNext() {
        return next;
    }

    public void setNext(DoublyNode<T> next) {
        this.next = next;
    }
}