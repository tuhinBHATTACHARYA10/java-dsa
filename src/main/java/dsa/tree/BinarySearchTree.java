package dsa.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** Unbalanced binary search tree of ints (duplicates ignored). */
public class BinarySearchTree {
    private static class Node {
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
    }

    private Node root;
    private int size;

    public int size() { return size; }

    /** Average O(log n), worst O(n). */
    public void insert(int v) {
        if (root == null) { root = new Node(v); size++; return; }
        Node cur = root;
        while (true) {
            if (v == cur.val) return;
            if (v < cur.val) {
                if (cur.left == null) { cur.left = new Node(v); size++; return; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = new Node(v); size++; return; }
                cur = cur.right;
            }
        }
    }

    public boolean contains(int v) {
        Node cur = root;
        while (cur != null) {
            if (v == cur.val) return true;
            cur = (v < cur.val) ? cur.left : cur.right;
        }
        return false;
    }

    /** Removes v if present. Average O(log n), worst O(n). */
    public void delete(int v) {
        if (!contains(v)) return;
        root = delete(root, v);
        size--;
    }

    private Node delete(Node n, int v) {
        if (n == null) return null;
        if (v < n.val) n.left = delete(n.left, v);
        else if (v > n.val) n.right = delete(n.right, v);
        else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            Node succ = n.right; // in-order successor
            while (succ.left != null) succ = succ.left;
            n.val = succ.val;
            n.right = delete(n.right, succ.val);
        }
        return n;
    }

    public int height() { return height(root); }

    private int height(Node n) {
        return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right));
    }

    public List<Integer> inorder() {
        List<Integer> out = new ArrayList<>();
        inorder(root, out);
        return out;
    }

    private void inorder(Node n, List<Integer> out) {
        if (n == null) return;
        inorder(n.left, out);
        out.add(n.val);
        inorder(n.right, out);
    }

    public List<Integer> preorder() {
        List<Integer> out = new ArrayList<>();
        preorder(root, out);
        return out;
    }

    private void preorder(Node n, List<Integer> out) {
        if (n == null) return;
        out.add(n.val);
        preorder(n.left, out);
        preorder(n.right, out);
    }

    public List<Integer> postorder() {
        List<Integer> out = new ArrayList<>();
        postorder(root, out);
        return out;
    }

    private void postorder(Node n, List<Integer> out) {
        if (n == null) return;
        postorder(n.left, out);
        postorder(n.right, out);
        out.add(n.val);
    }

    /** BFS level-order traversal. O(n). */
    public List<Integer> levelOrder() {
        List<Integer> out = new ArrayList<>();
        if (root == null) return out;
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            out.add(n.val);
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
        return out;
    }
}
