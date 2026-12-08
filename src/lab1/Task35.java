package lab1;

import java.util.Scanner;

public class Task35 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество чисел в последовательности: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        System.out.println("Введите " + size + " чисел:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.println("Преобразованные числа:");
        for (int i = 0; i < numbers.length; i++) {
            int maxNumber = makeMaxNumber(numbers[i]);
            System.out.println(numbers[i] + " -> " + maxNumber);
        }

        scanner.close();
    }

    public static int makeMaxNumber(int num) {
        int[] counts = new int[10];
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            counts[digit]++;
            temp = temp / 10;
        }

        int result = 0;
        for (int digit = 9; digit >= 0; digit--) {
            for (int c = 0; c < counts[digit]; c++) {
                result = result * 10 + digit;
            }
        }
        return result;
    }
}