package dopWhile;

import java.util.Scanner;

/*Посчитать сумму цифр числа, исключая цифру 5.
Пользователь вводит число. Программа должна найти сумму всех его цифр,
исключая пятёрки. Используйте цикл while и операции над цифрами.*/

public class MidWhile2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        int sum = 0;

        while (num >= 0) {
            if (num % 5 != 0)
                sum += num;
                num--;


            }
            System.out.println(sum);
        }
    }

