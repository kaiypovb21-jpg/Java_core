
import java.util.Random;
import java.util.Scanner;



public class Task7 {
    public static void main(String[] args) {

        //1. Минимум и максимум

        Random random = new Random();

        int[] arr = new int[10];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100) + 1;
        }

        int min = arr[0];
        int max = arr[0];

        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
                minIndex = i;
            }

            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }

        System.out.print("Массив: ");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.println("Минимум: " + min);
        System.out.println("Индекс минимума: " + minIndex);

        System.out.println("Максимум: " + max);
        System.out.println("Индекс максимума: " + maxIndex);

        System.out.println("---------------------------------------------------");


        //2. Циклический сдвиг
        Scanner scanner = new Scanner(System.in);

        int[] arr1 = {1, 2, 3, 4, 5};

        System.out.print("Введите K: ");
        int k = scanner.nextInt();

        k = k % arr1.length;

        int[] result = new int[arr1.length];

        for (int i = 0; i < arr1.length; i++) {
            int newIndex = (i + k) % arr1.length;
            result[newIndex] = arr1[i];
        }

        System.out.print("Исходный массив: ");

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        System.out.println();

        System.out.print("После сдвига: ");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
        System.out.println();
        System.out.println("---------------------------------------------------");


        //3. Матрица
        System.out.print("Введите N: ");
        int n = scanner.nextInt();

        int[][] matrix = new int[n][n];

        int mainSum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(9) + 1;
            }
        }
        System.out.println("Матрица:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }

            System.out.println();
        }
        for (int i = 0; i < n; i++) {
            mainSum += matrix[i][i];

            secondarySum += matrix[i][n - 1 - i];
        }

        System.out.println("Сумма главной диагонали: " + mainSum);
        System.out.println("Сумма побочной диагонали: " + secondarySum);

    }
}





