package dopWhile;
/*Проверить, является ли число степенью двойки.
Пользователь вводит целое положительное число. Определите, можно ли представить это число как 2 в какой-либо степени (например, 8 = 2³).
Используйте только while и деление. */

import java.util.Scanner;

public class MidWhile3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        int count = 0;
        if (num < 0) {
            return;
        }
        if (num == 1) {
            System.out.println(num + " = 2 в степени 0");
        }
        if(num % 2 != 0) {
            return;
        }
        if (num % 2 == 0)
            while (num > 2) {
                num = num / 2;
                count++;
                num++;
            }
        System.out.println(count);


        }
    }





