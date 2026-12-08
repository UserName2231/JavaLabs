package lab2;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Task11Classic {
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
                if (choice == 1) {
                    a[i][j] = random.nextInt(21) - 10;
                } else {
                    System.out.print("a[" + i + "][" + j + "] = ");
                    a[i][j] = scanner.nextInt();
                }
            }
        }

        System.out.println("Исходная матрица:");
        printMatrix(a);

        boolean anyReplaced = false;
        ArrayList<int[]> rows = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            rows.add(a[i]);
        }

        for (int i = 0; i < n; i++) {
            int pos = 0, neg = 0;
            for (int j = 0; j < m; j++) {
                if (a[i][j] > 0) pos++;
                else if (a[i][j] < 0) neg++;
            }

            if (pos > 0 && pos == neg) {
                anyReplaced = true;
                for (int j = 0; j < m; j++) {
                    a[i][j] = 0;
                }
            }
        }

        if (anyReplaced) {
            System.out.println("Матрица после замены строк с равным кол-вом + и - на нули:");
            printMatrix(a);
        } else {
            System.out.println("Строк с равным кол-вом + и - нет. Удаляем строки с одинаковыми элементами:");
            ArrayList<int[]> filteredRows = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                boolean allSame = true;
                for (int j = 1; j < m; j++) {
                    if (a[i][j] != a[i][0]) {
                        allSame = false;
                        break;
                    }
                }
                if (!allSame) {
                    filteredRows.add(a[i]);
                }
            }

            if (filteredRows.isEmpty()) {
                System.out.println("Все строки удалены (были одинаковыми).");
            } else {
                int[][] result = new int[filteredRows.size()][m];
                for (int i = 0; i < filteredRows.size(); i++) {
                    result[i] = filteredRows.get(i);
                }
                printMatrix(result);
            }
        }
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d ", val);
            }
            System.out.println();
        }
    }
}