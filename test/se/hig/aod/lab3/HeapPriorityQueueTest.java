package se.hig.aod.lab3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

/**
 * JUnit tests for HeapPriorityQueue (max-heap).
 */
class HeapPriorityQueueTest {

    // Inte tom! (annars får du kapacitet 0)
    static final Integer[] INT_FIXTURE = { 5, 1, 9, 3, 9, 2, 7, 4 };

    HeapPriorityQueue<Integer> nonEmptyQueue;
    HeapPriorityQueue<Integer> emptyQueue;

    @BeforeEach
    void setUp() {
        nonEmptyQueue = new HeapPriorityQueue<>(INT_FIXTURE.length);
        emptyQueue = new HeapPriorityQueue<>(INT_FIXTURE.length);

        for (int x : INT_FIXTURE) {
            nonEmptyQueue.enqueue(x);
        }
    }

    @AfterEach
    void tearDown() {
        nonEmptyQueue = null;
        emptyQueue = null;
    }

    @Test
    void testIsEmpty() {
        assertFalse(nonEmptyQueue.isEmpty(), "nonEmptyQueue ska inte vara tom");
        assertTrue(emptyQueue.isEmpty(), "emptyQueue ska vara tom");
    }

    @Test
    void testSize() {
        assertEquals(INT_FIXTURE.length, nonEmptyQueue.size(), "size ska matcha antal enqueues");
        assertEquals(0, emptyQueue.size(), "tom kö ska ha size 0");
    }

    @Test
    void testClearNonEmptyQueue() {
        nonEmptyQueue.clear();
        assertTrue(nonEmptyQueue.isEmpty(), "queue borde vara tom efter clear");
        assertEquals(0, nonEmptyQueue.size(), "size borde vara 0 efter clear");
    }

    @Test
    void testClearEmptyQueue() {
        emptyQueue.clear();
        assertTrue(emptyQueue.isEmpty(), "emptyQueue should be empty after clear");
        assertEquals(0, emptyQueue.size(), "size should be 0 after clear");
    }

    @Test
    void testGetFrontReturnsMax() {
        // fixture max = 9
        assertEquals(9, nonEmptyQueue.getFront(), "getFront ska ge största elementet i max-heap");
    }

    @Test
    void testDequeueReturnsElementsInDescendingOrder() {
        int prev = nonEmptyQueue.dequeue();
        while (!nonEmptyQueue.isEmpty()) {
            int next = nonEmptyQueue.dequeue();
            assertTrue(prev >= next, "dequeue ska ge fallande ordning i en max-heap");
            prev = next;
        }
    }

    @Test
    void testDequeueFromEmptyThrows() {
        assertThrows(PriorityQueueEmptyException.class, () -> emptyQueue.dequeue(),
                "dequeue på tom kö ska kasta PriorityQueueEmptyException");
    }

    @Test
    void testGetFrontFromEmptyThrows() {
        assertThrows(PriorityQueueEmptyException.class, () -> emptyQueue.getFront(),
                "getFront på tom kö ska kasta PriorityQueueEmptyException");
    }

    @Test
    void testEnqueueWhenFullThrows() {
        HeapPriorityQueue<Integer> full = new HeapPriorityQueue<>(2);
        full.enqueue(1);
        full.enqueue(2);

        assertThrows(PriorityQueueFullException.class, () -> full.enqueue(3),
                "enqueue på full kö ska kasta PriorityQueueFullException");
    }

    @Test
    void testEnqueueThenFrontUpdates() {
        HeapPriorityQueue<Integer> q = new HeapPriorityQueue<>(10);
        q.enqueue(3);
        assertEquals(3, q.getFront());
        q.enqueue(10);
        assertEquals(10, q.getFront(), "front ska uppdateras när större element enqueuas");
        q.enqueue(7);
        assertEquals(10, q.getFront());
    }
}
