package practice28.task3;

public class DoubleHashTable {
    private final Entry[] table = new Entry[10];

    private static class Entry {
        final double key;
        String value;
        Entry next;

        Entry(double key, String value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private int hash(double key) {
        return Math.floorMod(Double.hashCode(key), table.length);
    }

    public void put(double key, String value) {
        int index = hash(key);
        Entry current = table[index];

        while (current != null) {
            if (Double.compare(current.key, key) == 0) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        table[index] = new Entry(key, value, table[index]);
    }

    public String get(double key) {
        Entry current = table[hash(key)];
        while (current != null) {
            if (Double.compare(current.key, key) == 0) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(double key) {
        int index = hash(key);
        Entry current = table[index];
        Entry previous = null;

        while (current != null) {
            if (Double.compare(current.key, key) == 0) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public static void main(String[] args) {
        DoubleHashTable prices = new DoubleHashTable();
        prices.put(45.50, "Хлеб");
        prices.put(89.90, "Молоко");
        prices.put(120.75, "Сыр");

        System.out.println("Товар за 45.50 — " + prices.get(45.50));
        System.out.println("Товар за 89.90 — " + prices.get(89.90));
        System.out.println("Товар за 120.75 — " + prices.get(120.75));

        prices.remove(89.90);
        if (prices.get(89.90) == null) {
            System.out.println("Товар за 89.90 удалён.");
        }
    }
}
