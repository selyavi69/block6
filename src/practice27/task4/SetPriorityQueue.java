package practice27.task4;

import java.util.TreeSet;

public class SetPriorityQueue {
    public static void main(String[] args) {
        TreeSet<Integer> queue = new TreeSet<>();
        int[] priorities = {8, 3, 10, 1, 6, 9, 2, 5, 7, 4};

        for (int priority : priorities) {
            queue.add(priority);
        }

        System.out.println("Очередь с приоритетом " + queue);
        for (int i = 0; i < 5; i++) {
            System.out.println("Извлечён элемент " + queue.pollFirst());
        }
        System.out.println("Остались в очереди " + queue);
    }
}
