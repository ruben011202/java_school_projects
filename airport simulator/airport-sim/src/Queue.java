public interface Queue<E> {
    void enqueue(E value);
    E dequeue();
    boolean isEmpty();
    boolean isFull();
    int getSize();
    int getCount();
    int getEverAdded();
}