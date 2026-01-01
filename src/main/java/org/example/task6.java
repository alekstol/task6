package org.example;
import java.util.Scanner;
public class task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите x (-1 < x < 1): ");
        double x = input.nextDouble();
        System.out.print("Введите количество слагаемых n: ");
        int n = input.nextInt();
        System.out.print("Введите e: ");
        double e = input.nextDouble();
        double exactValue = Math.sqrt(1 + x);
        double sumN = 0;
        double sumE = 0;
        double sumE10 = 0;
        int countE = 0;
        int countE10 = 0;
        double term = 1.0;
        System.out.println("Точное значение √(1 + " + x + ") = " + exactValue);
        System.out.println();
        for (int i = 0; i < n || Math.abs(term) > e/10; i++) {
            if (i < n) {
                sumN += term;
            }
            if (Math.abs(term) > e) {
                sumE += term;
                countE++;
            }
            if (Math.abs(term) > e/10) {
                sumE10 += term;
                countE10++;
            }
            term = term * (2*(i+1) - 3) / (2.0*(i+1)) * (-x);
        }
        System.out.println("1. Сумма первых " + n + " слагаемых: " + sumN);
        System.out.println("2. Сумма слагаемых > " + e + ": " + sumE);
        System.out.println("   Количество таких слагаемых: " + countE);
        System.out.println("3. Сумма слагаемых > " + (e/10) + ": " + sumE10);
        System.out.println("   Количество таких слагаемых: " + countE10);
        System.out.println("4. Точное значение функции: " + exactValue);

        System.out.println("\n=== СРАВНЕНИЕ ===");
        System.out.println("Разница между точным значением и суммой " + n + " слагаемых: " +
                Math.abs(exactValue - sumN));
    }
    public static boolean checkInput(double x, int n, double e) {
        if (x <= -1 || x >= 1) {
            System.out.println("Ошибка: x должен быть между -1 и 1");
            return false;
        }
        if (n <= 0) {
            System.out.println("Ошибка: n должно быть больше 0");
            return false;
        }
        if (e <= 0) {
            System.out.println("Ошибка: e должно быть больше 0");
            return false;
        }
        return true;
    }
}