package controllers;

import models.Node;

public class Stack<T> {

    private int size;
    private Node<T> top;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        Node<T> newNode = new Node<T>(data);
        newNode.setNext(top);
        top = newNode;
        size++; // Aumenta tamaño
    }

    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T data = top.getValue();
        top = top.getNext();
        size--; // Reduce tamaño
        return data;
    }

    public T peek() {
        if (isEmpty())
            return null;
        T data = top.getValue();
        return data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    /*
     * public int size() {
     * int count = 0;
     * Node<T> aux = top;
     * while (aux != null) {
     * count++;
     * aux = aux.getNext();
     * }
     * return count;
     * }
     */

    public void pritnAllNodes() {
        Node<T> current = top;
        System.out.print("Cima -> ");
        while (current != null) {
            System.out.print(current.getValue() + " -> ");
            current = current.getNext();
        }
        System.out.println("FIN");
    }

}