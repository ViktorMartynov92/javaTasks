package HomeWork;

/* Задать целочисленный массив с рендомными числами и с помощью цикла найти наименьшее и наибольшее значение */

import java.util.Random;

public class Task4 {
    public static void main(String[] args) {
        Random random = new Random();
        int[] array = new int[15];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(30);

            System.out.print(array[i] + " ");
        }
        System.out.println();
        {
            int max = array[0];
            int min = array[0];
            for (int i = 1; i < array.length ; i++) {
                if (array[i] > max) {
                    max = array[i];
                }
                if (array[i] < min) {
                    min = array[i];
                }
            }
            System.out.println("MAX = " + max);
            System.out.println("MIN = " + min);
        }
    }
}


