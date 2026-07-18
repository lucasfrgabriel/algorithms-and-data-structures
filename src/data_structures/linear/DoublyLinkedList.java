package data_structures.linear;

public class DoublyLinkedList<E> {

    private DoublyNode<E> first;
    private DoublyNode<E> last;
    private int size;

    public DoublyLinkedList() {

        DoublyNode<E> sentinel = new DoublyNode<>();

        this.first = this.last = sentinel;
        this.size = 0;
    }

    public boolean isEmpty() {

        return this.first == this.last;
    }

    public void insertAtEnd(E newItem) {

        DoublyNode<E> newNode = new DoublyNode<>(newItem, this.last, null);

        this.last.setNext(newNode);
        this.last = newNode;

        this.size++;
    }

    public E removeAtEnd() {

        DoublyNode<E> removed;
        DoublyNode<E> previous;

        if (isEmpty()) {
            throw new IllegalStateException(
                "Cannot remove the last item from the list: the list is empty!"
            );
        }

        removed = this.last;

        previous = this.last.getPrevious();
        previous.setNext(null);

        removed.setPrevious(null);

        this.last = previous;

        this.size--;

        return removed.getItem();
    }
}