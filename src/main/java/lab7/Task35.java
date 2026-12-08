package lab7;

import java.util.Arrays;
import java.util.function.BiFunction;

public class Task35 {
    @FunctionalInterface
    public interface CustomStringFilter {
        String[] filter(String[] arr, int minLength);
    }

    public static void main(String[] args) {
        String[] words = {"apple", "cat", "elephant", "dog", "rhinoceros", "bat"};
        int minLength = 4;

        CustomStringFilter custom = (arr, len) -> Arrays.stream(arr)
                .filter(s -> s.length() > len)
                .toArray(String[]::new);

        BiFunction<String[], Integer, String[]> builtIn = (arr, len) -> Arrays.stream(arr)
                .filter(s -> s.length() > len)
                .toArray(String[]::new);

        System.out.println("Задание 35 (Кастомный): " + Arrays.toString(custom.filter(words, minLength)));
        System.out.println("Задание 35 (Встроенный): " + Arrays.toString(builtIn.apply(words, minLength)));
    }
}