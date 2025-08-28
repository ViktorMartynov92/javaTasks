package dopWhile;
import java.util.Scanner;
/*Посчитать, сколько чисел от N до 1 делятся на 3.
Пользователь вводит число N. Используя цикл while,
посчитайте, сколько чисел от N до 1 (включительно) делятся на 3 без остатка. */
public class EasyWhile3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int count = 0;
        while (1 <= n) {
            if (n % 3 == 0) {
                count++;
            }
            n--;
        }
        System.out.println(count);

    }
}