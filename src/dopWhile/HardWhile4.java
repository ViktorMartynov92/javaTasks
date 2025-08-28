package dopWhile;

/* Пользователь вводит целые числа по одному. Ввод продолжается до тех пор, пока не будет введён 0.
После этого программа должна вывести максимальное из всех введённых чисел. Используйте цикл while. */

import java.util.Scanner;

public class HardWhile4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int max = number;
        if (number == 0)
            return;

        while (number != 0) {
            if (number > max) {
                max = number;
            }
            number = scanner.nextInt();
        }
        System.out.println(max);
    }
}

