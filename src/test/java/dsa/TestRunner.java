package dsa;

import dsa.array.ArrayProblems;
import dsa.dp.DynamicProgramming;
import dsa.graph.Graph;
import dsa.hashing.SimpleHashMap;
import dsa.heap.MinHeap;
import dsa.linkedlist.CycleTests;
import dsa.linkedlist.SinglyLinkedList;
import dsa.queue.CircularQueue;
import dsa.searching.BinarySearch;
import dsa.sorting.Sorts;
import dsa.stack.ArrayStack;
import dsa.stack.StackProblems;
import dsa.tree.BinarySearchTree;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

/** Tiny dependency-free test runner. Run with: java -cp out dsa.TestRunner */
public class TestRunner {
    private static int passed, failed;

    public static void check(String name, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        sortingTests();
        searchingTests();
        arrayTests();
        linkedListTests();
        CycleTests.run();
        stackTests();
        queueTests();
        treeTests();
        graphTests();
        heapTests();
        hashTests();
        dpTests();

        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }

    static void sortingTests() {
        Random rnd = new Random(42);
        List<Consumer<int[]>> sorts = List.of(
                Sorts::bubbleSort, Sorts::selectionSort, Sorts::insertionSort,
                Sorts::mergeSort, Sorts::quickSort);
        String[] names = {"bubble", "selection", "insertion", "merge", "quick"};
        for (int s = 0; s < sorts.size(); s++) {
            for (int trial = 0; trial < 200; trial++) {
                int[] a = new int[rnd.nextInt(30)];
                for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(50) - 25;
                int[] expected = a.clone();
                Arrays.sort(expected);
                sorts.get(s).accept(a);
                check(names[s] + "Sort random #" + trial, Arrays.equals(a, expected));
            }
        }
        int[] sorted = {1, 2, 3, 4, 5, 6, 7, 8};
        Sorts.quickSort(sorted);
        check("quickSort already sorted", Arrays.equals(sorted, new int[] {1, 2, 3, 4, 5, 6, 7, 8}));
    }

    static void searchingTests() {
        int[] a = {1, 3, 3, 3, 5, 8, 13};
        check("binary search hit", a[BinarySearch.search(a, 8)] == 8);
        check("binary search miss", BinarySearch.search(a, 4) == -1);
        check("lowerBound", BinarySearch.lowerBound(a, 3) == 1);
        check("upperBound", BinarySearch.upperBound(a, 3) == 4);
        check("lowerBound past end", BinarySearch.lowerBound(a, 100) == a.length);
    }

    static void arrayTests() {
        check("kadane", ArrayProblems.maxSubarraySum(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6);
        check("kadane all negative", ArrayProblems.maxSubarraySum(new int[] {-3, -1, -2}) == -1);
        check("twoSum", Arrays.equals(ArrayProblems.twoSum(new int[] {2, 7, 11, 15}, 9), new int[] {0, 1}));
        check("twoSum none", ArrayProblems.twoSum(new int[] {1, 2}, 10) == null);
        int[] r = {1, 2, 3, 4, 5};
        ArrayProblems.reverse(r);
        check("reverse", Arrays.equals(r, new int[] {5, 4, 3, 2, 1}));
        int[] z = {0, 1, 0, 3, 12};
        ArrayProblems.moveZeroes(z);
        check("moveZeroes", Arrays.equals(z, new int[] {1, 3, 12, 0, 0}));
        check("longest unique substring", ArrayProblems.longestUniqueSubstring("abcabcbb") == 3);
        check("longest unique substring 2", ArrayProblems.longestUniqueSubstring("pwwkew") == 3);
    }

    static void linkedListTests() {
        SinglyLinkedList l = new SinglyLinkedList();
        l.addLast(1);
        l.addLast(2);
        l.addLast(3);
        l.addFirst(0);
        check("ll order", Arrays.equals(l.toArray(), new int[] {0, 1, 2, 3}));
        check("ll middle", l.middle() == 2);
        l.reverse();
        check("ll reverse", Arrays.equals(l.toArray(), new int[] {3, 2, 1, 0}));
        check("ll remove", l.remove(2) && !l.contains(2) && l.size() == 3);
        check("ll removeFirst", l.removeFirst() == 3 && l.size() == 2);
    }

    static void stackTests() {
        ArrayStack s = new ArrayStack();
        for (int i = 0; i < 100; i++) s.push(i);
        check("stack peek", s.peek() == 99);
        check("stack pop", s.pop() == 99 && s.size() == 99);
        check("valid parens", StackProblems.isValidParentheses("{[()]}"));
        check("invalid parens", !StackProblems.isValidParentheses("{[(])}"));
        check("unclosed parens", !StackProblems.isValidParentheses("(("));
        check("next greater",
                Arrays.equals(StackProblems.nextGreater(new int[] {4, 5, 2, 25}), new int[] {5, 25, 25, -1}));
        check("postfix", StackProblems.evalPostfix("2 3 1 * + 9 -") == -4);
    }

    static void queueTests() {
        CircularQueue q = new CircularQueue(3);
        check("queue enqueue", q.enqueue(1) && q.enqueue(2) && q.enqueue(3));
        check("queue full", q.isFull() && !q.enqueue(4));
        check("queue dequeue", q.dequeue() == 1);
        check("queue wraps", q.enqueue(4) && q.dequeue() == 2 && q.dequeue() == 3 && q.dequeue() == 4);
        check("queue empty", q.isEmpty());
    }

    static void treeTests() {
        BinarySearchTree t = new BinarySearchTree();
        for (int v : new int[] {8, 3, 10, 1, 6, 14, 4, 7, 13}) t.insert(v);
        check("bst inorder sorted", t.inorder().equals(List.of(1, 3, 4, 6, 7, 8, 10, 13, 14)));
        check("bst preorder", t.preorder().equals(List.of(8, 3, 1, 6, 4, 7, 10, 14, 13)));
        check("bst postorder", t.postorder().equals(List.of(1, 4, 7, 6, 3, 13, 14, 10, 8)));
        check("bst level order", t.levelOrder().equals(List.of(8, 3, 10, 1, 6, 14, 4, 7, 13)));
        check("bst height", t.height() == 4);
        check("bst contains", t.contains(7) && !t.contains(99));
        t.delete(3); // node with two children
        check("bst delete two children", t.inorder().equals(List.of(1, 4, 6, 7, 8, 10, 13, 14)) && t.size() == 8);
        t.delete(99);
        check("bst delete missing keeps size", t.size() == 8);
        t.insert(8);
        check("bst duplicate ignored", t.size() == 8);
    }

    static void graphTests() {
        Graph g = new Graph(6, false);
        g.addEdge(0, 1, 7);
        g.addEdge(0, 2, 9);
        g.addEdge(0, 5, 14);
        g.addEdge(1, 2, 10);
        g.addEdge(1, 3, 15);
        g.addEdge(2, 3, 11);
        g.addEdge(2, 5, 2);
        g.addEdge(3, 4, 6);
        g.addEdge(4, 5, 9);
        check("dijkstra", Arrays.equals(g.dijkstra(0), new int[] {0, 7, 9, 20, 20, 11}));
        check("bfs", g.bfs(0).equals(List.of(0, 1, 2, 5, 3, 4)));
        check("dfs", g.dfs(0).equals(List.of(0, 1, 2, 3, 4, 5)));

        Graph dag = new Graph(6, true);
        dag.addEdge(5, 2);
        dag.addEdge(5, 0);
        dag.addEdge(4, 0);
        dag.addEdge(4, 1);
        dag.addEdge(2, 3);
        dag.addEdge(3, 1);
        List<Integer> topo = dag.topologicalSort();
        check("topo size", topo.size() == 6);
        check("topo order 5 before 2", topo.indexOf(5) < topo.indexOf(2));
        check("topo order 3 before 1", topo.indexOf(3) < topo.indexOf(1));

        Graph cyc = new Graph(2, true);
        cyc.addEdge(0, 1);
        cyc.addEdge(1, 0);
        check("topo detects cycle", cyc.topologicalSort().isEmpty());
    }

    static void heapTests() {
        MinHeap h = new MinHeap();
        Random rnd = new Random(7);
        int[] vals = new int[100];
        for (int i = 0; i < vals.length; i++) {
            vals[i] = rnd.nextInt(1000);
            h.add(vals[i]);
        }
        Arrays.sort(vals);
        boolean ok = true;
        for (int v : vals) ok &= (h.poll() == v);
        check("heap sorted extraction", ok && h.isEmpty());
    }

    static void hashTests() {
        SimpleHashMap m = new SimpleHashMap();
        for (int i = 0; i < 1000; i++) m.put("key" + i, i);
        check("hashmap size", m.size() == 1000);
        check("hashmap get", m.get("key500") == 500);
        m.put("key500", -1);
        check("hashmap overwrite", m.get("key500") == -1 && m.size() == 1000);
        check("hashmap remove", m.remove("key7") && m.get("key7") == null && m.size() == 999);
        check("hashmap remove missing", !m.remove("nope"));
    }

    static void dpTests() {
        check("fib", DynamicProgramming.fib(50) == 12586269025L);
        check("climbStairs", DynamicProgramming.climbStairs(5) == 8);
        check("knapsack", DynamicProgramming.knapsack(new int[] {1, 3, 4, 5}, new int[] {1, 4, 5, 7}, 7) == 9);
        check("lcs", DynamicProgramming.lcs("abcde", "ace") == 3);
        check("coinChange", DynamicProgramming.coinChange(new int[] {1, 2, 5}, 11) == 3);
        check("coinChange impossible", DynamicProgramming.coinChange(new int[] {2}, 3) == -1);
        check("editDistance", DynamicProgramming.editDistance("kitten", "sitting") == 3);
    }
}
