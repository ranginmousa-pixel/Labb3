package se.hig.aod.lab3;

/**
 * A static heap implementation of a priority queue for elements of type T.
 *
 * Max-heap: roten innehåller det största elementet.
 *
 * @param <T> Data type of elements stored in the queue.
 */
public class HeapPriorityQueue<T extends Comparable<? super T>> implements PriorityQueue<T> {

    private T[] heap;
    private int size;
    private final int maxSize;

    public HeapPriorityQueue(int maxSize) {
        this.maxSize = maxSize;
        clear();
    }

    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        heap = (T[]) (new Comparable[maxSize]);
        size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Specific for static implementation: checks if underlying array is full.
     * @return true if full
     */
    public boolean isFull() {
        return size == maxSize;
    }

    @Override
    public int size() {
        return size;
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i) { return 2 * i + 1; }
    private int rightChild(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        T tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }

    /** Recursive reheap-up (max-heap). */
    private void reHeapUp(int i) {
        if (i <= 0) return;
        int p = parent(i);
        if (heap[i].compareTo(heap[p]) > 0) {
            swap(i, p);
            reHeapUp(p);
        }
    }

    /** Recursive reheap-down (max-heap). */
    private void reHeapDown(int i) {
        int left = leftChild(i);
        if (left >= size) return; // no children

        int right = rightChild(i);
        int largestChild = left;

        if (right < size && heap[right].compareTo(heap[left]) > 0) {
            largestChild = right;
        }

        if (heap[largestChild].compareTo(heap[i]) > 0) {
            swap(largestChild, i);
            reHeapDown(largestChild);
        }
    }

    @Override
    public void enqueue(T newElement) {
        if (isFull()) {
            throw new PriorityQueueFullException("Heap is full!");
        }
        heap[size] = newElement;
        reHeapUp(size);
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new PriorityQueueEmptyException("Cannot dequeue empty Queue!");
        }

        T front = heap[0];

        size--;
        heap[0] = heap[size];
        heap[size] = null;

        if (size > 0) {
            reHeapDown(0);
        }

        return front;
    }

    @Override
    public T getFront() {
        if (isEmpty()) {
            throw new PriorityQueueEmptyException("Cannot get front of empty Queue!");
        }
        return heap[0];
    }

    @Override
    public String toString() {
        String s = "";
        for (int i = 0; i < size; i++) {
            s += heap[i] + " ";
        }
        return s;
    }
}
