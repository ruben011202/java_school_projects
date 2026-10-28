public class LinkedList<E> implements Queue<E> {
    private static int count = 0;
    private int everAdded = 0;
    private static class Node<E> {
        private E value;
        private Node<E> next;

        public Node(E value) {
            this.value = value;
            this.next = null;
        }

        public E getValue() {
            return value;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void add(E value) {
        Node<E> newNode = new Node<>(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
        count++;
        everAdded++;
    }

    public E remove() {
        if (head == null) {
            return null; // List is empty
        }
        E value = head.getValue();
        head = head.getNext();
        if (head == null) {
            tail = null; // List is now empty
        }
        size--;
        return value;
    }

    @Override 
    public boolean isEmpty() {
        if (this.head == null) {
            return true;
        }
        return false;
    }

    public int getSize() {
        return size;
    }
    public void enqueue(E value) {
        add(value);
    }
    public E dequeue() {
        return remove();
    }
    public boolean isFull() {
        return false; // LinkedList is never full
    }
    public int getCount(){
        return count;
    }
    public int getEverAdded(){
        return everAdded;
    }
}