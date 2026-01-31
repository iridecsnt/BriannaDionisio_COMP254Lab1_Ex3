package lab1.ex3;

public class CircularlyLinkedList<E> {

    // Node stores data and next reference
    private static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() { return element; }
        public Node<E> getNext() { return next; }
        public void setNext(Node<E> n) { next = n; }
    }

    private Node<E> tail = null;   // only keep tail
    private int size = 0;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    // Return first element (head)
    public E first() {
        if (isEmpty()) return null;
        return tail.getNext().getElement();
    }

    // Move tail forward by one
    public void rotate() {
        if (tail != null)
            tail = tail.getNext();
    }

    // Add element at the front
    public void addFirst(E e) {
        if (size == 0) {
            tail = new Node<>(e, null);
            tail.setNext(tail);
        } else {
            Node<E> newest = new Node<>(e, tail.getNext());
            tail.setNext(newest);
        }
        size++;
    }

    // Add element at the end
    public void addLast(E e) {
        addFirst(e);
        tail = tail.getNext();
    }

    // Remove first element
    public E removeFirst() {
        if (isEmpty()) return null;

        Node<E> head = tail.getNext();
        if (head == tail) tail = null;
        else tail.setNext(head.getNext());

        size--;
        return head.getElement();
    }

    // Clone the circular list
    public CircularlyLinkedList<E> clone() {
        CircularlyLinkedList<E> other = new CircularlyLinkedList<>();
        if (isEmpty()) return other;

        Node<E> head = tail.getNext();
        Node<E> walk = head;

        // Walk once around the circle
        do {
            other.addLast(walk.getElement());
            walk = walk.getNext();
        } while (walk != head);

        return other;
    }

    public String toString() {
        if (isEmpty()) return "";

        StringBuilder sb = new StringBuilder();
        Node<E> head = tail.getNext();
        Node<E> walk = head;

        do {
            sb.append(walk.getElement()).append(" ");
            walk = walk.getNext();
        } while (walk != head);

        return sb.toString();
    }
}
