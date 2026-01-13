package se.hig.aod.lab3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Heap sort using HeapPriorityQueue (max-heap).
 */
public class HeapSorter {

    /**
     * Sorts inputList in descending order (largest first) and returns a new list.
     *
     * @param inputList list to sort
     * @param <T> comparable element type
     * @return sorted list (descending)
     */
    public static <T extends Comparable<? super T>> List<T> sort(List<T> inputList) {
        HeapPriorityQueue<T> pq = new HeapPriorityQueue<>(inputList.size());

        for (T x : inputList) {
            pq.enqueue(x);
        }

        List<T> sortedList = new ArrayList<>(inputList.size());
        while (!pq.isEmpty()) {
            sortedList.add(pq.dequeue());
        }
        return sortedList;
    }

    public static void main(String[] args) {
        Random r = new Random();
        List<Integer> input = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            input.add(r.nextInt(100));
        }

        System.out.println("Unsorted: " + input);
        List<Integer> sorted = HeapSorter.sort(input);
        System.out.println("Sorted (desc): " + sorted);
    }
}
