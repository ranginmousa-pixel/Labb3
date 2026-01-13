package se.hig.aod.lab3;

/**
 * A Java interface for the Abstract Data Type PriorityQueue.
 *
 * @param <T> The data type that is to be stored in the queue.
 */
public interface PriorityQueue<T> {

    /** Removes all elements in the queue. */
    void clear();

    /** @return true if queue is empty, otherwise false */
    boolean isEmpty();

    /** Inserts an element in the queue. */
    void enqueue(T t);

    /**
     * Removes the element at the front of the queue.
     * @return front element
     * @throws PriorityQueueEmptyException if queue is empty
     */
    T dequeue();

    /** @return size of the queue */
    int size();

    /**
     * Returns (but does not remove) the front element.
     * @return front element
     * @throws PriorityQueueEmptyException if queue is empty
     */
    T getFront();
}
