package dsa.hashing;

/** Hash map from String to int using separate chaining. Average O(1) get/put/remove. */
public class SimpleHashMap {
    private static class Entry {
        final String key;
        int value;
        Entry next;
        Entry(String key, int value, Entry next) { this.key = key; this.value = value; this.next = next; }
    }

    private static final double MAX_LOAD = 0.75;
    private Entry[] buckets = new Entry[16];
    private int size;

    public int size() { return size; }

    private int indexFor(String key, int length) {
        return (key.hashCode() & 0x7fffffff) % length;
    }

    public void put(String key, int value) {
        int i = indexFor(key, buckets.length);
        for (Entry e = buckets[i]; e != null; e = e.next) {
            if (e.key.equals(key)) { e.value = value; return; }
        }
        buckets[i] = new Entry(key, value, buckets[i]);
        if (++size > buckets.length * MAX_LOAD) resize();
    }

    /** Returns the value, or null if absent. */
    public Integer get(String key) {
        for (Entry e = buckets[indexFor(key, buckets.length)]; e != null; e = e.next) {
            if (e.key.equals(key)) return e.value;
        }
        return null;
    }

    public boolean containsKey(String key) { return get(key) != null; }

    public boolean remove(String key) {
        int i = indexFor(key, buckets.length);
        Entry prev = null;
        for (Entry e = buckets[i]; e != null; prev = e, e = e.next) {
            if (e.key.equals(key)) {
                if (prev == null) buckets[i] = e.next;
                else prev.next = e.next;
                size--;
                return true;
            }
        }
        return false;
    }

    private void resize() {
        Entry[] old = buckets;
        buckets = new Entry[old.length * 2];
        for (Entry head : old) {
            for (Entry e = head; e != null; ) {
                Entry next = e.next;
                int i = indexFor(e.key, buckets.length);
                e.next = buckets[i];
                buckets[i] = e;
                e = next;
            }
        }
    }
}
