package practice27.task3;

import practice27.task1.hashtab;
import practice27.task2.DictionaryTest;

public class DictionarySearch {
    public static void main(String[] args) {
        hashtab dictionary = DictionaryTest.createDictionary();
        String key = "cat";

        System.out.println("Поиск слова " + key + " — " + dictionary.hashtabLookup(key));
        dictionary.hashtabDelete(key);

        if (dictionary.hashtabLookup(key) == null) {
            System.out.println("После удаления слово " + key + " не найдено.");
        }
    }
}
