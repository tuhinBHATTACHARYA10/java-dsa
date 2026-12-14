package dsa.queue;

import java.util.NoSuchElementException;

/** Fixed-capacity circular queue of ints. enqueue/dequeue are O(1). */
public class CircularQueue {
    private final int[] data;
    private int head, size;

    public CircularQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        data = new int[capacity];
    }

    public boolean enqueue(int v) {
        if (isFull()) return false;
        data[(head + size) % data.length] = v;
        size++;
        return true;
    }

    public int dequeue() {
        if (isEmpty()) throw new NoSuchElementException("queue is empty");
        int v = data[head];
        head = (head + 1) % data.length;
        size--;
        return v;
    }

    public int peek() {
        if (isEmpty()) throw new NoSuchElementException("queue is empty");
        return data[head];
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == data.length; }
    public int size() { return size; }
}
