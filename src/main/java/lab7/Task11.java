package lab7;

import java.util.Arrays;
import java.util.function.Function;

public class Task11 {
    @FunctionalInterface
    public interface CustomStringProcessor {
        String process(String str, int n, int l);
    }

    public static void main(String[] args) {
        String text = "hello world test java";
        int copies = 2;
        int limit = 3;

        CustomStringProcessor custom = (str, n, l) -> {
            String[] words = str.split(" ");
            StringBuilder sb = new StringBuilder();
            int count = 0;
            for (String word : words) {
                if (count >= l) break;
                sb.append(word).append(", ");
                count++;
            }
            return sb.toString().trim().repeat(n);
        };

        Function<String, Function<Integer, Function<Integer, String>>> builtIn = 
            str -> n -> l -> {
                String[] words = str.split(" ");
                String res = Arrays.stream(words)
                        .limit(l)
                        .map(w -> w + ",")
                        .reduce((a, b) -> a + " " + b)
                        .orElse("");
                return res.repeat(n);
            };

        System.out.println("Задание 11 (Кастомный): " + custom.process(text, copies, limit));
        System.out.println("Задание 11 (Встроенный): " + builtIn.apply(text).apply(copies).apply(limit));
    }
}