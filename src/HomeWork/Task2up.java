package HomeWork;

/* * попробовать выполнить №2, 3 и 4, но уже с двумерным массивом размером8*8
* Создать пустой целочисленный массив размеров 8. С помощью цикла заполнить его значениями 0 3 6 9 12 15 18 21 */

public class Task2up {
    public static void main(String[] args) {
        int[][] array = new int[8][8];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                array[i][j] = i * 3;


                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }

    }
}