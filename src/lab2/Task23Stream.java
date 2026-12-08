package lab2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Task23Stream {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество строк n: ");
        int n = scanner.nextInt();
        System.out.print("Введите количество столбцов m: ");
        int m = scanner.nextInt();

        int[][] a = new int[n][m];
        System.out.print("Ввести матрицу вручную (2) или сгенерировать (1)?: ");
        int choice = scanner.nextInt();
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = (choice == 1) ? random.nextInt(21) - 10 : scanner.nextInt();
            }
        }

        System.out.println("Исходная матрица:");
        printMatrix(a);

        List<Integer> indices = IntStream.range(0, m)
                .boxed()
                .sorted(Comparator.comparingInt((Integer j) -> getColSum(a, j)).reversed())
                .collect(Collectors.toList());

        int[][] result = Arrays.stream(a)
                .map(row -> indices.stream().mapToInt(j -> row[j]).toArray())
                .toArray(int[][]::new);

        System.out.println("Матрица после сортировки столбцов по убыванию характеристик:");
        printMatrix(result);
    }

    public static int getColSum(int[][] matrix, int col) {
        return Arrays.stream(matrix).mapToInt(row -> Math.abs(row[col])).sum();
    }

    public static void printMatrix(int[][] matrix) {
        Arrays.stream(matrix).forEach(row -> {
            Arrays.stream(row).forEach(val -> System.out.printf("%4d ", val));
            System.out.println();
        });
    }
}