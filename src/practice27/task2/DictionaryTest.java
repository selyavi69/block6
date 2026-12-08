package practice27.task2;

import practice27.task1.hashtab;

public class DictionaryTest {
    private static final String[] keys = {
            "cat", "dog", "book", "house", "sun",
            "water", "tree", "car", "apple", "school"
    };

    private static final String[] values = {
            "кот", "собака", "книга", "дом", "солнце",
            "вода", "дерево", "машина", "яблоко", "школа"
    };

    public static hashtab createDictionary() {
        hashtab dictionary = new hashtab();
        for (int i = 0; i < keys.length; i++) {
            dictionary.hashtabAdd(keys[i], values[i]);
        }
        return dictionary;
    }

    public static void main(String[] args) {
        hashtab dictionary = createDictionary();
        for (int i = 0; i < keys.length; i++) {
            String value = dictionary.hashtabLookup(keys[i]);



            if (!values[i].equals(value)) {
                throw new AssertionError("Ошибка поиска слова " + keys[i]);
            }
            System.out.println(keys[i] + " — " + value);
        }
    }
}
