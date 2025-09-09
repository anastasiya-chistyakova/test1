package org.example;
import java.util.Scanner;

public class Main {
    // Итеративное умножение через сложение
    public static int Metod1(int a, int b) {
        int result = 0;
        int positiveB = Math.abs(b);
        for (int i = 0; i < positiveB; i++) {
            result += a;
        }
        return (b < 0) ? -result : result;
    }

    // Рекурсивное умножение через сложение
    public static int Metod2(int a, int b) {
        if (b == 0) {
            return 0;
        }
        if (b > 0) {
            return a + Metod2(a, b - 1);
        } else {
            return -Metod2(a, -b);
        }
    }

    // Умножение с помощью битовых сдвигов
    public static int Metod3(int a, int b) {
        int result = 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        while (absB > 0) {
            if ((absB & 1) == 1) {
                result += absA;
            }
            absA <<= 1; // умножение a на 2
            absB >>= 1; // деление b на 2
        }
        if ((a < 0 && b > 0) || (a > 0 && b < 0)) {
            return -result;
        } else {
            return result;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int num1 = scanner.nextInt();

        System.out.print("Введите второе число: ");
        int num2 = scanner.nextInt();

        System.out.println("Итеративное умножение: " + Metod1(num1, num2));
        System.out.println("Рекурсивное умножение: " + Metod2(num1, num2));
        System.out.println("Битовые сдвиги: " + Metod3(num1, num2));

        scanner.close();
    }
}