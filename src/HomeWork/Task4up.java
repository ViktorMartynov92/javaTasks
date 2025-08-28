package HomeWork;

/* Задать целочисленный массив с рендомными числами и с помощью цикла найти наименьшее и наибольшее значение
попробовать выполнить №2, 3 и 4, но уже с двумерным массивом размером8*8 */

import java.util.Random;

public class Task4up {
    public static void main(String[] args) {
        int[][] array = new int[8][8];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                array[i][j] = random.nextInt(100);

                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
        int max = array[0][0];
        int min = array[0][0];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                if (array[i][j] > max) {
                    max = array[i][j];
                }
                if (array[i][j] < min) {
                    min = array[i][j];
                }
            }
        }
        System.out.println("MAX = " + max);
        System.out.println("MIN = " + min);

    }
}
