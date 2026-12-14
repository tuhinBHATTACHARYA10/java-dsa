package dsa.stack;

import java.util.Arrays;
import java.util.EmptyStackException;

/** Resizable array-backed stack of ints. push/pop/peek are O(1) amortized. */
public class ArrayStack {
    private int[] data = new int[8];
    private int size;

    public void push(int v) {
        if (size == data.length) data = Arrays.copyOf(data, size * 2);
        data[size++] = v;
    }

    public int pop() {
        if (size == 0) throw new EmptyStackException();
        return data[--size];
    }

    public int peek() {
        if (size == 0) throw new EmptyStackException();
        return data[size - 1];
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }
}
