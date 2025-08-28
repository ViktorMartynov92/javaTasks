package dopArray;

import java.util.Scanner;

// НЕ ЗАКОНЧЕНА
//Напишите метод countEven(int[] array), который возвращает количество чётных чисел в массиве.
public class dopBase4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int countEven = 0;
        int[] array = new int[5];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
            if (array[i] % 2 == 0) {
                countEven++;
            }

        }
        System.out.println(countEven);
    }
}