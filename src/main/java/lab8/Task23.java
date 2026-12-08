package lab8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task23 {
    public static void main(String[] args) {
        String text = "Apple banana apple Banana cherry";
        String[] words = text.toLowerCase().replaceAll("[^a-zа-яё]", " ").trim().split("\\s+");

        System.out.println("=== Через String ===");
        Map<String, Integer> counts = new HashMap<>();
        for (String w : words) {
            counts.put(w, counts.getOrDefault(w, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() % 2 != 0) {
                System.out.println("Нечетное слово: " + entry.getKey());
            }
        }

        System.out.println("\n=== Через Stream ===");
        String oddWord = Arrays.stream(words)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() % 2 != 0)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse("Не найдено");
        System.out.println("Нечетное слово: " + oddWord);
    }
}