package practice28.task2;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class NameCounter {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Селезнев", "Даниил");
        people.put("Иванов", "Алексей");
        people.put("Петрова", "Анна");
        people.put("Смирнов", "Даниил");
        people.put("Соколова", "Мария");
        people.put("Кузнецов", "Иван");
        people.put("Орлова", "Анна");
        people.put("Волков", "Даниил");
        people.put("Попова", "Елена");
        people.put("Морозов", "Андрей");
        return people;
    }

    private static int countRepeated(Collection<String> names) {
        int count = 0;
        for (String name : names) {
            if (Collections.frequency(names, name) > 1) {
                count++;
            }
        }
        return count;
    }

    public static int getSameFirstNameCount(Map<String, String> people) {
        return countRepeated(people.values());
    }

    public static int getSameLastNameCount(Map<String, String> people) {
        return countRepeated(people.keySet());
    }

    public static void main(String[] args) {
        Map<String, String> people = createMap();
        int sameFirstNames = getSameFirstNameCount(people);
        int sameLastNames = getSameLastNameCount(people);

        if (people.size() != 10 ||
                sameFirstNames != 5 ||
                sameLastNames != 0) {
            throw new AssertionError();
        }
    }
}
