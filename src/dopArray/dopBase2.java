package dopArray;

import java.util.Scanner;

//Напишите метод findMax(int[] array), который возвращает максимальное значение в массиве.
public class dopBase2 {
    public static void main(String[] args) {
        int[] array = new int[10];
        int findMax = 0;
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;

            findMax = array[0];

            if (array[i] > findMax) {
                findMax = array[i];
            }
        }
        System.out.println(findMax);
    }
}
