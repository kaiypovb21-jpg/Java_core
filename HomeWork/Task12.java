package HomeWork;

public class Task12 {
    public static int sum(int[] arr) {
        int result = 0;

        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
        }

        return result;
    }

    public static double average(int[] arr) {
        return (double) sum(arr) / arr.length;
    }

    public static int max(int[] arr) {
        int maximum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maximum) {
                maximum = arr[i];
            }
        }

        return maximum;
    }

    public static boolean contains(int[] arr, int number) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                return true;
            }
        }

        return false;
    }
    static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25};

        System.out.println("Сумма: " + sum(numbers));
        System.out.println("Среднее: " + average(numbers));
        System.out.println("Максимум: " + max(numbers));
        System.out.println("Есть число 15: " + contains(numbers, 15));
    }
}
