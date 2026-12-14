package dsa.linkedlist;

import dsa.TestRunner;

/** Lives in the same package so it can reach the package-private Node and hasCycle. */
public class CycleTests {
    public static void run() {
        SinglyLinkedList.Node a = new SinglyLinkedList.Node(1);
        SinglyLinkedList.Node b = new SinglyLinkedList.Node(2);
        SinglyLinkedList.Node c = new SinglyLinkedList.Node(3);
        a.next = b;
        b.next = c;
        TestRunner.check("no cycle", !SinglyLinkedList.hasCycle(a));
        c.next = b;
        TestRunner.check("cycle detected", SinglyLinkedList.hasCycle(a));
    }
}
