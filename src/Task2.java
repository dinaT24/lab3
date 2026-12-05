import java.math.BigInteger;
import java.util.Random;

public class Task2 {
    public static void main(String[] args) {
        int[] numbers = createRandomArray(20);
        System.out.print("Массив: ");
        printArray(numbers);

        System.out.println("Сумма положительных элементов: " + sumPositive(numbers));

        BigInteger product = productNegative(numbers);
        if (product == null) {
            System.out.println("Отрицательных элементов в массиве нет");
        } else {
            System.out.println("Произведение отрицательных элементов: " + product);
        }

        System.out.println("Количество нулей: " + countZeros(numbers));
    }

    // создаёт массив из n случайных чисел от -50 до 50
    public static int[] createRandomArray(int n) {
        Random random = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(101) - 50;
        }
        return arr;
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int sumPositive(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                sum += arr[i];
            }
        }
        return sum;
    }

    // произведение может быть очень большим, поэтому используется BigInteger;
    // если отрицательных чисел нет, метод возвращает null
    public static BigInteger productNegative(int[] arr) {
        BigInteger product = BigInteger.ONE;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                product = product.multiply(BigInteger.valueOf(arr[i]));
                found = true;
            }
        }
        if (!found) {
            return null;
        }
        return product;
    }

    public static int countZeros(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                count++;
            }
        }
        return count;
    }
}