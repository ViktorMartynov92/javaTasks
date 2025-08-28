package HomeWork;

/* Задать целочисленный массив с рендомными значениями(можно с помощью цикла for  и Random), затем
- вывести все значения в консоль
- пройтись по нему циклом и числа меньше 6 умножить на 2
попробовать выполнить №2, 3 и 4, но уже с двумерным массивом размером8*8 */

import java.util.Random;


public class Task3up {
    public static void main(String[] args) {
        int[][] array = new int[8][8];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                array[i][j] = random.nextInt(9);

                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                if (array[i][j] < 6) {
                    array[i][j] = array[i][j] * 2;

                }
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
    }
}