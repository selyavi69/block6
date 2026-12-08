package practice27.task1;

import java.util.ArrayList;

public final class hashtab {
    private static final int SIZE = 10;
    private final ArrayList<ArrayList<Entry>> table = new ArrayList<>();

    private static class Entry {
        final String key;
        String value;

        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    public hashtab() {
        hashtabInit();
    }

    public int hashtabHash(String key) {
        return Math.floorMod(key.hashCode(), SIZE);
    }

    public void hashtabInit() {
        table.clear();
        for (int i = 0; i < SIZE; i++) {
            table.add(new ArrayList<>());
        }
    }

    public void hashtabAdd(String key, String value) {
        ArrayList<Entry> bucket = table.get(hashtabHash(key));
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    public String hashtabLookup(String key) {
        for (Entry entry : table.get(hashtabHash(key))) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        ArrayList<Entry> bucket = table.get(hashtabHash(key));
        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).key.equals(key)) {
                bucket.remove(i);
                return true;
            }
        }
        return false;
    }
}
