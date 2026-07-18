package data_structures.linear;

import java.util.NoSuchElementException;

public class Stack<E> {

    private Node<E> top;
    private Node<E> bottom;

    public Stack() {
        Node<E> sentinel = new Node<>();
        bottom = sentinel;
        top = sentinel;
    }

    public boolean isEmpty() {
        return bottom == top;
    }

    public void push(E item) {
        top = new Node<>(item, top);
    }

    public E pop() {
        E popped = peek();
        top = top.getNext();
        return popped;
    }

    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The stack is empty!");
        }

        return top.getItem();
    }

    public Stack<E> subStack(int numItems) {
        Stack<E> tempStack = new Stack<>();
        Stack<E> subStack = new Stack<>();

        Node<E> currentNode = top;

        for (int i = 0; i < numItems && currentNode != bottom; i++) {
            tempStack.push(currentNode.getItem());
            currentNode = currentNode.getNext();
        }

        while (!tempStack.isEmpty()) {
            subStack.push(tempStack.pop());
        }

        return subStack;
    }
}