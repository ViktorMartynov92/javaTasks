package dopWhile;

import java.util.Scanner;

/* Найти наименьшее общее кратное (НОК) двух чисел.
Пользователь вводит два целых положительных числа.
Используя только цикл while, найдите их наименьшее общее кратное (НОК). */
public class HardWile1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int maxTwo = (first > second) ? first : second;
        while (true) {
            if (maxTwo % first == 0 && maxTwo % second == 0) {
                break;
            }
            maxTwo++;
        }
        System.out.println(maxTwo);
    }
}
