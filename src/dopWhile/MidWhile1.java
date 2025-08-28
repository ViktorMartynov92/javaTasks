package dopWhile;

import java.util.Scanner;
/* Пользователь вводит положительное целое число. Используя цикл while,
определите первую (старшую) цифру этого числа и выведите её на экран. */

public class MidWhile1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int fist = number;
        while (fist >= 10) {
            fist = fist / 10;
        }
        System.out.println("Старшая цифра числа " + fist);

    }
}
