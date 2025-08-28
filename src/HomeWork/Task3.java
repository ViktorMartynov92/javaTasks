package HomeWork;

/* Задать целочисленный массив с рендомными значениями(можно с помощью цикла for  и Random), затем
- вывести все значения в консоль
- пройтись по нему циклом и числа меньше 6 умножить на 2 */

import java.util.Random;

public class Task3 {
    public static void main(String[] args) {
        int[] array = new int[10];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(9);

            System.out.print(array[i] + "\t");
        }
        System.out.println();

        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] = array[i] * 2;
            }
            System.out.print(array[i] + "\t");
        }
    }
}
