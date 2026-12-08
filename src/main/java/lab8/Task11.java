package lab8;

import java.util.Arrays;

public class Task11 {
    public static void main(String[] args) {
        String text = "Привет мир. Как дела? Отлично!";
        
        System.out.println("=== Через String ===");
        String[] sentences = text.split("(?<=[.!?])\\s*");
        for (String s : sentences) {
            String lower = s.toLowerCase();
            long vowels = lower.replaceAll("[^аеёиоуыэюя]", "").length();
            long consonants = lower.replaceAll("[^бвгджзйклмнпрстфхцчшщ]", "").length();
            System.out.println("Предложение: \"" + s + "\" -> Гласных: " + vowels + ", Согласных: " + consonants);
        }

        System.out.println("\n=== Через Stream ===");
        Arrays.stream(sentences).forEach(s -> {
            long v = s.toLowerCase().chars().filter(c -> "аеёиоуыэюя".indexOf(c) != -1).count();
            long c = s.toLowerCase().chars().filter(ch -> Character.isLetter(ch) && "аеёиоуыэюя".indexOf(ch) == -1).count();
            System.out.println("Предложение: \"" + s + "\" -> Гласных: " + v + ", Согласных: " + c);
        });
    }
}