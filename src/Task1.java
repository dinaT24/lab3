import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = 0;
        while (n <= 0) {
            System.out.print("Введите количество элементов n: ");
            String line = scanner.nextLine().trim();
            try {
                n = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число");
                continue;
            }
            if (n <= 0) {
                System.out.println("Ошибка: n должно быть больше 0");
            }
        }

        int[] numbers = createRandomArray(n);
        System.out.print("Массив: ");
        printArray(numbers);

        System.out.println("Количество чётных чисел: " + countEven(numbers));
        System.out.println("Количество нечётных чисел: " + countOdd(numbers));
    }

    // создаёт массив из n случайных чисел от 0 до 50
    public static int[] createRandomArray(int n) {
        Random random = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(51); // число от 0 до 50 включительно
        }
        return arr;
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int countEven(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static int countOdd(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                count++;
            }
        }
        return count;
    }
}