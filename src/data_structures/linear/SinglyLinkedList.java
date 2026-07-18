package data_structures.linear;

import java.util.Comparator;
import java.util.function.Predicate;

public class SinglyLinkedList<E> {

    private Node<E> head;
    private Node<E> tail;
    private int size;

    /** Creates an empty list with a sentinel node. */
    public SinglyLinkedList() {
        Node<E> sentinel = new Node<>();

        this.head = this.tail = sentinel;
        this.size = 0;
    }

    /**
     * Indicates whether the list is empty.
     *
     * @return {@code true} if the list is empty; {@code false} otherwise.
     */
    public boolean isEmpty() {
        return (this.head == this.tail);
    }

    /**
     * Inserts a new element at the specified position.
     * Valid positions range from {@code 0} to the current list size.
     *
     * @param element the element to insert
     * @param position the position where the element will be inserted
     * @throws IndexOutOfBoundsException if the position is invalid
     */
    public void insert(E element, int position) {
        Node<E> previous, newNode, nextNode;

        if (position < 0 || position > this.size) {
            throw new IndexOutOfBoundsException(
                    "Could not insert the element: invalid position.");
        }

        previous = this.head;
        for (int i = 0; i < position; i++) {
            previous = previous.getNext();
        }

        newNode = new Node<>(element);

        nextNode = previous.getNext();

        previous.setNext(newNode);
        newNode.setNext(nextNode);

        if (position == this.size) {
            this.tail = newNode;
        }

        this.size++;
    }

    /**
     * Removes the element at the specified position.
     *
     * @param position the position of the element to remove
     * @return the removed element
     * @throws IllegalStateException if the list is empty
     * @throws IndexOutOfBoundsException if the position is invalid
     */
    public E remove(int position) {
        Node<E> previous, removedNode, nextNode;

        if (isEmpty()) {
            throw new IllegalStateException(
                    "Could not remove the element: the list is empty.");
        }

        if (position < 0 || position >= this.size) {
            throw new IndexOutOfBoundsException(
                    "Could not remove the element: invalid position.");
        }

        previous = this.head;
        for (int i = 0; i < position; i++) {
            previous = previous.getNext();
        }

        removedNode = previous.getNext();

        nextNode = removedNode.getNext();

        previous.setNext(nextNode);
        removedNode.setNext(null);

        if (removedNode == this.tail) {
            this.tail = previous;
        }

        this.size--;

        return removedNode.getItem();
    }

    /**
     * Returns the current number of elements in the list.
     *
     * @return the list size
     */
    public int size() {
        return size;
    }

    /**
     * Returns a formatted string containing all elements and their positions.
     *
     * @return a string representation of the list
     */
    @Override
    public String toString() {
        Node<E> current;
        StringBuilder listString = new StringBuilder("The list is empty!");

        if (!isEmpty()) {
            listString = new StringBuilder();
            int index = 0;
            current = head.getNext();

            while (current != null) {
                listString.append(
                        String.format("Position %d: %s%n",
                                index,
                                current.getItem()));
                current = current.getNext();
                index++;
            }
        }

        return listString.toString();
    }

    /**
     * Searches for the first element that matches the specified comparison criterion.
     *
     * @param searchCriteria the comparator used to compare elements
     * @param item the element to search for
     * @return the first matching element, or {@code null} if none is found
     */
    public E searchBy(Comparator<E> searchCriteria, E item) {
        Node<E> current = this.head.getNext();

        while (current != null) {
            if (searchCriteria.compare(current.getItem(), item) == 0) {
                return current.getItem();
            }
            current = current.getNext();
        }

        return null;
    }

    /**
     * Returns a new list containing only the elements that satisfy the given condition.
     *
     * @param predicate the condition used to filter elements
     * @return a new filtered list
     * @throws IllegalStateException if the list is empty
     */
    public SinglyLinkedList<E> filter(Predicate<E> predicate) {
        if (isEmpty()) {
            throw new IllegalStateException(
                    "Could not filter the elements: the list is empty.");
        }

        SinglyLinkedList<E> filteredList = new SinglyLinkedList<>();
        Node<E> current = this.head.getNext();

        while (current != null) {
            if (predicate.test(current.getItem())) {
                filteredList.insert(current.getItem(), filteredList.size());
            }
            current = current.getNext();
        }

        return filteredList;
    }
}