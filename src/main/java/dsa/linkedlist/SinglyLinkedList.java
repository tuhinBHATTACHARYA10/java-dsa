package dsa.linkedlist;

import java.util.NoSuchElementException;

/** Singly linked list of ints. */
public class SinglyLinkedList {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    private Node head;
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    /** O(1) */
    public void addFirst(int v) {
        Node n = new Node(v);
        n.next = head;
        head = n;
        size++;
    }

    /** O(n) */
    public void addLast(int v) {
        Node n = new Node(v);
        if (head == null) head = n;
        else {
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }
        size++;
    }

    /** O(1) */
    public int removeFirst() {
        if (head == null) throw new NoSuchElementException("list is empty");
        int v = head.val;
        head = head.next;
        size--;
        return v;
    }

    /** Removes the first node with this value. Returns true if found. O(n) */
    public boolean remove(int v) {
        if (head == null) return false;
        if (head.val == v) { head = head.next; size--; return true; }
        Node cur = head;
        while (cur.next != null && cur.next.val != v) cur = cur.next;
        if (cur.next == null) return false;
        cur.next = cur.next.next;
        size--;
        return true;
    }

    public boolean contains(int v) {
        for (Node cur = head; cur != null; cur = cur.next) if (cur.val == v) return true;
        return false;
    }

    /** Reverses the list in place. O(n) time, O(1) space. */
    public void reverse() {
        Node prev = null, cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        head = prev;
    }

    /** Value of the middle node (second middle for even sizes) using slow/fast pointers. */
    public int middle() {
        if (head == null) throw new NoSuchElementException("list is empty");
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.val;
    }

    public int[] toArray() {
        int[] out = new int[size];
        int i = 0;
        for (Node cur = head; cur != null; cur = cur.next) out[i++] = cur.val;
        return out;
    }

    /** Floyd's cycle detection for any node chain. O(n) time, O(1) space. */
    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
