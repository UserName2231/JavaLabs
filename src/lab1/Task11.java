package lab1;

import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите натуральное число n: ");
        int n = scanner.nextInt();

        System.out.print("Введите цифру k (от 0 до 9): ");
        int k = scanner.nextInt();

        if (k < 0 || k > 9) {
            System.out.println("Ошибка: k должно быть цифрой от 0 до 9.");
            return;
        }

        int sum = 0;
        int count = 0;
        int tempN = n;

        while (tempN > 0) {
            int digit = tempN % 10;
            if (digit != k) {
                sum += digit;
                count++;
            }
            tempN = tempN / 10;
        }

        if (count == 0) {
            System.out.println("В числе нет цифр, отличных от " + k);
        } else {
            double average = (double) sum / count;
            System.out.println("Среднее арифметическое цифр, отличных от " + k + ": " + average);
        }

        scanner.close();
    }
}