package lab2;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Task11Stream {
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

        boolean anyReplaced = Arrays.stream(a)
                .anyMatch(row -> countPos(row) == countNeg(row) && countPos(row) > 0);

        if (anyReplaced) {
            List<int[]> resultRows = Arrays.stream(a)
                    .peek(row -> {
                        if (countPos(row) == countNeg(row) && countPos(row) > 0) {
                            Arrays.fill(row, 0);
                        }
                    })
                    .collect(Collectors.toList());
            System.out.println("Матрица после замены строк на нули:");
            printMatrix(resultRows.toArray(new int[0][0]));
        } else {
            List<int[]> filteredRows = Arrays.stream(a)
                    .filter(row -> !isAllSame(row))
                    .collect(Collectors.toList());
            System.out.println("Строки с одинаковыми элементами удалены:");
            if (filteredRows.isEmpty()) {
                System.out.println("Матрица пуста.");
            } else {
                printMatrix(filteredRows.toArray(new int[0][0]));
            }
        }
    }

    public static long countPos(int[] row) {
        return Arrays.stream(row).filter(x -> x > 0).count();
    }

    public static long countNeg(int[] row) {
        return Arrays.stream(row).filter(x -> x < 0).count();
    }

    public static boolean isAllSame(int[] row) {
        return Arrays.stream(row).allMatch(x -> x == row[0]);
    }

    public static void printMatrix(int[][] matrix) {
        Arrays.stream(matrix).forEach(row -> {
            Arrays.stream(row).forEach(val -> System.out.printf("%4d ", val));
            System.out.println();
        });
    }
}