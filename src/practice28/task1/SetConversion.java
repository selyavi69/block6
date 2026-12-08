package practice28.task1;

import java.util.HashSet;
import java.util.TreeSet;

public class SetConversion {
    public static void main(String[] args) {
        HashSet<String> words = new HashSet<>();
        words.add("груша");
        words.add("яблоко");
        words.add("вишня");
        words.add("апельсин");
        words.add("апельсин");

        TreeSet<String> sortedWords = new TreeSet<>(words);
        System.out.println("HashSet " + words);
        System.out.println("TreeSet " + sortedWords);
    }
}
