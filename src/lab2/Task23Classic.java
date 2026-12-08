package lab2;

import java.util.Random;
import java.util.Scanner;

public class Task23Classic {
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

        int[] colSums = new int[m];
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                colSums[j] += Math.abs(a[i][j]);
            }
        }

        Integer[] indices = new Integer[m];
        for (int i = 0; i < m; i++) indices[i] = i;

        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < m - i - 1; j++) {
                if (colSums[indices[j]] < colSums[indices[j + 1]]) {
                    int temp = indices[j];
                    indices[j] = indices[j + 1];
                    indices[j + 1] = temp;
                }
            }
        }

        int[][] result = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = a[i][indices[j]];
            }
        }

        System.out.println("Матрица после сортировки столбцов по убыванию характеристик:");
        printMatrix(result);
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