package dsa.array;

import java.util.HashMap;
import java.util.Map;

/** Common array interview problems. */
public final class ArrayProblems {
    private ArrayProblems() {}

    /** Kadane's algorithm: max sum of a contiguous subarray. O(n). */
    public static int maxSubarraySum(int[] a) {
        int best = a[0], cur = a[0];
        for (int i = 1; i < a.length; i++) {
            cur = Math.max(a[i], cur + a[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    /** Two Sum using a hash map. Returns indices, or null. O(n). */
    public static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            Integer j = seen.get(target - a[i]);
            if (j != null) return new int[] {j, i};
            seen.put(a[i], i);
        }
        return null;
    }

    /** Reverse the array in place with two pointers. O(n). */
    public static void reverse(int[] a) {
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }

    /** Moves all zeros to the end, keeping the order of the rest. O(n). */
    public static void moveZeroes(int[] a) {
        int w = 0;
        for (int x : a) if (x != 0) a[w++] = x;
        while (w < a.length) a[w++] = 0;
    }

    /** Longest substring without repeating characters (sliding window). O(n). */
    public static int longestUniqueSubstring(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int best = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            Integer prev = last.get(s.charAt(i));
            if (prev != null && prev >= start) start = prev + 1;
            last.put(s.charAt(i), i);
            best = Math.max(best, i - start + 1);
        }
        return best;
    }
}
