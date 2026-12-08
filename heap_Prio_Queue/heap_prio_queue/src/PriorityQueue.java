public class PriorityQueue {
    private int[] queue;
    private int size;
    private int capacity;

    public PriorityQueue() {
        capacity = 16; // Default capacity
        queue = new int[capacity];
        size = 0;
    }

    public PriorityQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new int[capacity];
        this.size = 0;
    }

    public void insert(int value) {
        if (size == capacity) {
            resize();
        }
        queue[size] = value;
        size++;
        heapifyUp(size - 1);
    }

    public int remove() {
        if (size == 0) {
            throw new IllegalStateException("Priority Queue is empty");
        }
        int root = queue[0];
        queue[0] = queue[size - 1];
        size--;
        heapifyDown(0);
        return root;
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (queue[index] <= queue[parentIndex]) {
                break;
            }
            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    private void heapifyDown(int index) {
        while (index < size) {
            int leftChildIndex = 2 * index + 1;
            int rightChildIndex = 2 * index + 2;
            int largestIndex = index;

            if (leftChildIndex < size && queue[leftChildIndex] > queue[largestIndex]) {
                largestIndex = leftChildIndex;
            }
            if (rightChildIndex < size && queue[rightChildIndex] > queue[largestIndex]) {
                largestIndex = rightChildIndex;
            }
            if (largestIndex == index) {
                break;
            }
            swap(index, largestIndex);
            index = largestIndex;
        }
    }

    private void swap(int i, int j) {
        int temp = queue[i];
        queue[i] = queue[j];
        queue[j] = temp;
    }

    private void resize() {
        System.out.println("Resizing.........");
        capacity *= 2;
        int[] newQueue = new int[capacity];
        System.arraycopy(queue, 0, newQueue, 0, size);
        queue = newQueue;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("Priority Queue is empty");
        }
        return queue[0];
    }
    public void display() {
        System.out.println();
        display(0, 0);
        System.out.println();
    }
    private void display(int index, int level) {
        if (index >= size) {
            return;
        }
        display(2 * index + 2, level + 1);
        System.out.println(" ".repeat(level * 4) + queue[index]);
        display(2 * index + 1, level + 1);
    }
}
