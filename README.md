# Java DSA

Data structures and algorithms in plain Java, with no external dependencies.
Each file is small, commented, and states its time and space complexity.

## Contents

| Topic | File | What's inside |
|---|---|---|
| Sorting | `sorting/Sorts.java` | Bubble, selection, insertion, merge, quick |
| Searching | `searching/BinarySearch.java` | Search, lower bound, upper bound |
| Arrays | `array/ArrayProblems.java` | Kadane, two sum, reverse, move zeroes, sliding window |
| Linked list | `linkedlist/SinglyLinkedList.java` | Add/remove, reverse, middle node, cycle detection |
| Stack | `stack/ArrayStack.java`, `StackProblems.java` | Resizable stack, valid parentheses, next greater element, postfix |
| Queue | `queue/CircularQueue.java` | Fixed-size circular queue |
| Tree | `tree/BinarySearchTree.java` | Insert, delete, search, DFS orders, BFS, height |
| Graph | `graph/Graph.java` | BFS, DFS, Dijkstra, topological sort |
| Heap | `heap/MinHeap.java` | Binary min-heap |
| Hashing | `hashing/SimpleHashMap.java` | Chaining hash map with resizing |
| DP | `dp/DynamicProgramming.java` | Fibonacci, knapsack, LCS, coin change, edit distance |

## Run

Requires JDK 17 or newer.

```bash
./run-tests.sh
```

Or manually:

```bash
mkdir out
javac -d out $(find src -name "*.java")
java -cp out dsa.TestRunner
```

## Layout

```
src/main/java/dsa/...   implementations
src/test/java/dsa/...   tests (a tiny built-in runner, no JUnit needed)
```

## Adding a new problem

1. Add the class under the matching package in `src/main/java/dsa/`.
2. Add checks for it in `src/test/java/dsa/TestRunner.java`.
3. Run `./run-tests.sh`.

## License

MIT
