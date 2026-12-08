package lab1;

import java.util.Scanner;

public class Task23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество чисел в последовательности: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        System.out.println("Введите " + size + " чисел:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        int count = 0;

        System.out.println("Подходящие числа:");
        for (int i = 0; i < numbers.length; i++) {
            int num = numbers[i];

            if (num >= 10000 && num <= 99999) {
                int firstDigit = num / 10000;
                int lastDigit = num % 10;
                int middleDigit = (num / 100) % 10;

                if (middleDigit == firstDigit + lastDigit) {
                    System.out.println(num);
                    count++;
                }
            }
        }

        System.out.println("Количество таких чисел: " + count);

        scanner.close();
    }
}