package HomeWork;

public class Task21 {
    public static long factorialRec(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * factorialRec(n - 1);
    }

    // Факториал через цикл
    public static long factorialLoop(int n) {
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Фибоначчи рекурсивно
    public static long fibonacciRec(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacciRec(n - 1) + fibonacciRec(n - 2);
    }

    // Фибоначчи через цикл
    public static long fibonacciLoop(int n) {
        if (n <= 1) {
            return n;
        }

        long a = 0;
        long b = 1;

        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }

        return b;
    }

    public static void main(String[] args) {

        int n = 40;

        long start = System.nanoTime();
        long factRec = factorialRec(n);
        long end = System.nanoTime();

        System.out.println("Факториал рекурсивно: " + factRec);
        System.out.println("Время: " + (end - start) + " нс");

        start = System.nanoTime();
        long factLoop = factorialLoop(n);
        end = System.nanoTime();

        System.out.println("Факториал циклом: " + factLoop);
        System.out.println("Время: " + (end - start) + " нс");

        start = System.nanoTime();
        long fibRec = fibonacciRec(n);
        end = System.nanoTime();

        System.out.println("Фибоначчи рекурсивно: " + fibRec);
        System.out.println("Время: " + (end - start) + " нс");

        start = System.nanoTime();
        long fibLoop = fibonacciLoop(n);
        end = System.nanoTime();

        System.out.println("Фибоначчи циклом: " + fibLoop);
        System.out.println("Время: " + (end - start) + " нс");
    }

}
