package HomeDraw;
/* Пользователь вводит число, число == размер (прямоугольник заполнен ' # ' , а центр заполнен символом ' - '
* с использованием двумерного массива и без */

import java.util.Scanner;

public class EmptyCenter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int hight = scanner.nextInt();

        char[][] array = new char[hight][hight];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = '#';
            }
        }
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i != 0 && j != 0 && i != array.length - 1 && j != array[i].length - 1) {
                    array[i][j] = '-';
                }
            }
        }
        for (char[] element : array) {
            for (char symbol : element) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}