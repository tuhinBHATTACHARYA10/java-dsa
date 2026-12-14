package dsa.heap;

import java.util.Arrays;
import java.util.NoSuchElementException;

/** Array-backed binary min-heap of ints. add/poll O(log n), peek O(1). */
public class MinHeap {
    private int[] heap = new int[16];
    private int size;

    public void add(int v) {
        if (size == heap.length) heap = Arrays.copyOf(heap, size * 2);
        heap[size] = v;
        siftUp(size++);
    }

    public int peek() {
        if (size == 0) throw new NoSuchElementException("heap is empty");
        return heap[0];
    }

    public int poll() {
        if (size == 0) throw new NoSuchElementException("heap is empty");
        int min = heap[0];
        heap[0] = heap[--size];
        if (size > 0) siftDown(0);
        return min;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private void siftUp(int i) {
        while (i > 0) {
            int p = (i - 1) / 2;
            if (heap[p] <= heap[i]) break;
            swap(p, i);
            i = p;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int l = 2 * i + 1, r = l + 1, m = i;
            if (l < size && heap[l] < heap[m]) m = l;
            if (r < size && heap[r] < heap[m]) m = r;
            if (m == i) return;
            swap(i, m);
            i = m;
        }
    }

    private void swap(int i, int j) {
        int t = heap[i];
        heap[i] = heap[j];
        heap[j] = t;
    }
}
