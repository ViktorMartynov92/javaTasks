package dopArray;

import java.util.Scanner;

//Напишите метод sumArray(int[] array), который возвращает сумму всех чисел в массиве.

public class dopBase1 {
    public static void main(String[] args) {
        int[] array = new int[10];//{10,11,12,8,5,2,69,118,55,57};
        int sumArray = 0;
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
            sumArray += array[i];


        }
        System.out.println(sumArray);
    }
}
