package dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/** Classic stack problems. */
public final class StackProblems {
    private StackProblems() {}

    /** Balanced brackets: (), [], {}. O(n). */
    public static boolean isValidParentheses(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(', '[', '{' -> st.push(c);
                case ')' -> { if (st.isEmpty() || st.pop() != '(') return false; }
                case ']' -> { if (st.isEmpty() || st.pop() != '[') return false; }
                case '}' -> { if (st.isEmpty() || st.pop() != '{') return false; }
                default -> { }
            }
        }
        return st.isEmpty();
    }

    /** Next greater element for each index (-1 if none) using a monotonic stack. O(n). */
    public static int[] nextGreater(int[] a) {
        int[] res = new int[a.length];
        java.util.Arrays.fill(res, -1);
        Deque<Integer> st = new ArrayDeque<>(); // indices with decreasing values
        for (int i = 0; i < a.length; i++) {
            while (!st.isEmpty() && a[st.peek()] < a[i]) res[st.pop()] = a[i];
            st.push(i);
        }
        return res;
    }

    /** Evaluates a postfix expression of ints and + - * /, tokens separated by spaces. */
    public static int evalPostfix(String expr) {
        Deque<Integer> st = new ArrayDeque<>();
        for (String t : expr.trim().split("\\s+")) {
            switch (t) {
                case "+" -> st.push(st.pop() + st.pop());
                case "-" -> { int b = st.pop(), a = st.pop(); st.push(a - b); }
                case "*" -> st.push(st.pop() * st.pop());
                case "/" -> { int b = st.pop(), a = st.pop(); st.push(a / b); }
                default -> st.push(Integer.parseInt(t));
            }
        }
        return st.pop();
    }
}
