
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number;
        int count = 0;
        int sum = 0;

        System.out.println("Введите числа (0 для завершения):");

        while (true) {
            number = scanner.nextInt();

            if (number == 0) {
                break;
            }

            sum += number;
            count++;
        }

        System.out.println("Количество: " + count);
        System.out.println("Сумма: " + sum);

        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("Среднее: " + average);
        } else {
            System.out.println("Среднее: чисел не было");
        }
    }
}

