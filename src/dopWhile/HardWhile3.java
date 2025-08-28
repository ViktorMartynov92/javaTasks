package dopWhile;
/* Проверить, является ли число числом Армстронга.
Пользователь вводит целое положительное число. Программа должна проверить,
является ли оно числом Армстронга (сумма его цифр, возведённых в степень количества цифр, равна самому числу).
Используйте while. */

import java.util.Scanner;

public class HardWhile3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int div = number;
        int digit2 = number;
        int count = 0;
        int sum = 0;
        if (number > 0 && number < 10) {
            System.out.println(number);
        }
        while (div > 0) {
            div = div / 10;
            count++;

        }
        while (digit2 > 0) {
            int digit = digit2 % 10;
            sum += Math.pow(digit, count);
            digit2 /= 10;
        }
        if (sum == number) {
            System.out.println(number);
        } else {
            System.out.println("false");
        }
    }
}
