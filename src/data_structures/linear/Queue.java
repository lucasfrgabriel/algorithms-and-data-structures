package data_structures.linear;

import java.util.NoSuchElementException;

public class Queue<E> {

    private Node<E> front;
    private Node<E> rear;

    public Queue() {
        Node<E> sentinel = new Node<>();
        front = rear = sentinel;
    }

    public boolean isEmpty() {
        return (front == rear);
    }

    public void enqueue(E item) {
        Node<E> newNode = new Node<>(item);

        rear.setNext(newNode);
        rear = rear.getNext();
    }

    public E dequeue() {
        E item;
        Node<E> first;

        item = peek();

        first = front.getNext();
        front.setNext(first.getNext());

        first.setNext(null);

        // If the dequeued item was also the last item in the queue.
        if (first == rear) {
            rear = front;
        }

        return item;
    }

    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is empty!");
        }

        return front.getNext().getItem();
    }

    public void print() {
        Node<E> current;

        if (isEmpty()) {
            System.out.println("The queue is empty!");
        } else {
            current = front.getNext();
            while (current != null) {
                System.out.println(current.getItem());
                current = current.getNext();
            }
        }
    }
}